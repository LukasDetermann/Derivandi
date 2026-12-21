package com.derivandi.internal.model;

import com.derivandi.api.model.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static com.derivandi.internal.model.PropertyFactory.AccessorType.GETTER;
import static com.derivandi.internal.model.PropertyFactory.AccessorType.SETTER;
import static java.lang.Character.isUpperCase;
import static java.lang.Character.toLowerCase;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.toMap;

public class PropertyFactory
{
   private record Accessor(JavaMethod method,
                           AccessorType type,
                           String prefix,
                           String name,
                           int position) {

      private JavaType getSetterParamType()
      {
         return method().getParameters().getFirst().getType();
      }
   }

   enum AccessorType
   {
      GETTER,
      SETTER,
   }

   private static final String GET_PREFIX = "get";
   private static final String SET_PREFIX = "set";
   private static final String IS_PREFIX = "is";

   private PropertyFactory() {}

   public static List<JavaBeanProperty> of(JavaDeclared declared)
   {
      Map<String, JavaField> nameField = declared.getFields().stream()
                                                 .filter(field -> !field.hasModifier(JavaModifier.STATIC))
                                                 .collect(toMap(JavaNameable::getName, Function.identity()));

      //we should keep the ordering
      AtomicInteger position = new AtomicInteger();
      Map<String, Map<AccessorType, List<Accessor>>> nameTypeAccessors =
            getMethods(declared).stream()
                                .filter(method -> !method.hasModifier(JavaModifier.STATIC))
                                .map(method1 -> toAccessor(method1, position.getAndIncrement()))
                                .filter(Optional::isPresent)
                                .map(Optional::get)
                                .collect(groupingBy(Accessor::name,
                                                    groupingBy(Accessor::type)));

      return nameTypeAccessors.entrySet().stream()
                              .filter(entry -> entry.getValue().containsKey(GETTER))
                              .map(entry ->
                                   {
                                      Accessor getter = findGetter(entry.getValue());
                                      String name = entry.getKey();
                                      JavaVariableType type = ((JavaVariableType) getter.method().getResultType());

                                      JavaMethod setter = findSetter(entry.getValue(), type).orElse(null);
                                      JavaField field = findField(nameField, type, name).orElse(null);

                                      PropertyImpl template = new PropertyImpl(name, type, field, getter.method(), setter);

                                      return new AbstractMap.SimpleEntry<>(getter.position(), template);
                                   })
                              .sorted((Map.Entry.comparingByKey()))
                              .map(Map.Entry::getValue)
                              .map(JavaBeanProperty.class::cast)
                              .toList();
   }

   private static List<? extends JavaMethod> getMethods(JavaDeclared declared)
   {
      if (!(declared instanceof JavaClass))
      {
         return declared.getMethods();
      }

      return Stream.concat(declared.getSuperTypes().stream(), Stream.of(declared))
                   .flatMap(type -> type.getMethods().stream())
                   .collect(Collector.of(ArrayList::new,
                                         PropertyFactory::addDistinctMethod,
                                         PropertyFactory::mergeDistinctMethods));
   }

   private static void addDistinctMethod(List<JavaMethod> distinctMethods, JavaMethod method)
   {
      IntStream.range(0, distinctMethods.size())
               .filter(index -> method.sameSignature(distinctMethods.get(index)))
               .findFirst()
               .ifPresentOrElse(index ->
                                {
                                   JavaMethod existing = distinctMethods.get(index);
                                   if (method.overrides(existing) || isSubtype(existing.getResultType(), method.getResultType()))
                                   {
                                      distinctMethods.set(index, method);
                                   }
                                },
                                () -> distinctMethods.add(method));
   }

   private static List<JavaMethod> mergeDistinctMethods(List<JavaMethod> first, List<JavaMethod> second)
   {
      second.forEach(method -> addDistinctMethod(first, method));
      return first;
   }

   private static boolean isSubtype(JavaType supertype, JavaType subtype)
   {
      if (subtype.isSameType(supertype))
      {
         return true;
      }
      if (subtype instanceof JavaDeclared declared && supertype instanceof JavaReferenceType referenceType)
      {
         return declared.isSubtypeOf(referenceType);
      }
      if (subtype instanceof JavaArray array)
      {
         return array.isSubtypeOf(supertype);
      }
      return subtype instanceof JavaGeneric generic && generic.getBounds().stream().anyMatch(bound -> isSubtype(supertype, bound));
   }

   private static Optional<JavaField> findField(Map<String, JavaField> nameField, JavaType type, String name)
   {
      JavaField field = nameField.get(name);
      if (field != null && (isSubtype(type, field.getType()) || implements_(field.getType(), type)))
      {
         return Optional.of(field);
      }
      return Optional.empty();
   }

   private static Optional<JavaMethod> findSetter(Map<AccessorType, List<Accessor>> typeAccessors, JavaType type)
   {
      List<Accessor> setters = typeAccessors.get(SETTER);
      if (setters == null)
      {
         return Optional.empty();
      }
      if (setters.size() == 1)
      {
         if (isSubtype(type, setters.getFirst().getSetterParamType()) || implements_(setters.getFirst().getSetterParamType(), type))
         {
            return Optional.of(setters.getFirst().method());
         }

         return Optional.empty();
      }
      Optional<Accessor> sameType = setters.stream().filter(accessor -> accessor.getSetterParamType().isSameType(type)).findFirst();
      if (sameType.isPresent())
      {
         return Optional.of(sameType.get().method());
      }

      Optional<Accessor> isSubtype = setters.stream().filter(accessor -> isSubtype(type, accessor.getSetterParamType())).findFirst();
      if (isSubtype.isPresent())
      {
         return Optional.of(isSubtype.get().method());
      }

      return Optional.empty();
   }

   private static boolean implements_(JavaType type, JavaType potentialInterface)
   {
      return type instanceof JavaInterface javaInterface &&
             potentialInterface instanceof JavaDeclared javaDeclared &&
             javaDeclared.getInterfaces().contains(javaInterface);
   }

   private static Accessor findGetter(Map<AccessorType, List<Accessor>> typeAccessors)
   {
      List<Accessor> getters = typeAccessors.get(GETTER);

      if (getters == null || getters.size() > 2)
      {
         throw new IllegalStateException();
      }
      if (getters.size() == 1)
      {
         return getters.get(0);
      }
      if (getters.size() == 2)
      {
         for (Accessor accessor : getters)
         {
            //prefer is getter over get getter
            if (accessor.prefix().equals(IS_PREFIX))
            {
               return accessor;
            }
         }
      }
      throw new IllegalStateException();
   }

   private static Optional<Accessor> toAccessor(JavaMethod method, int position)
   {
      String name = method.getName();
      List<? extends JavaParameter> parameters = method.getParameters();
      JavaType returnType = method.getResultType();

      //getter
      if (!(returnType instanceof JavaVoid))
      {
         boolean hasGetPrefix = name.startsWith(GET_PREFIX) && name.length() > 3;
         boolean hasIsPrefix = (returnType instanceof JavaPrimitiveBoolean ||
                                returnType instanceof JavaDeclared declared &&
                                "java.lang.Boolean".equals(declared.getQualifiedName())) &&
                               name.startsWith(IS_PREFIX) &&
                               name.length() > 2;

         if (parameters.isEmpty())
         {
            if (hasGetPrefix)
            {
               return Optional.of(new Accessor(method, GETTER, GET_PREFIX, toPropertyName(method, GET_PREFIX), position));
            }
            if (hasIsPrefix)
            {
               return Optional.of(new Accessor(method, GETTER, IS_PREFIX, toPropertyName(method, IS_PREFIX), position));
            }
         }
         return Optional.empty();
      }
      //setter
      boolean couldBeSetter = name.startsWith(SET_PREFIX) && name.length() > 3;

      if (couldBeSetter && parameters.size() == 1)
      {
         return Optional.of(new Accessor(method, SETTER, SET_PREFIX, toPropertyName(method, SET_PREFIX), position));
      }
      return Optional.empty();
   }

   private static String toPropertyName(JavaMethod method, String prefix)
   {
      String name = method.getName().substring(prefix.length());

      //java beans 8.8
      if (name.length() > 1 && isUpperCase(name.charAt(0)) && isUpperCase(name.charAt(1)))
      {
         return name;
      }
      return toLowerCase(name.charAt(0)) + name.substring(1);
   }
}