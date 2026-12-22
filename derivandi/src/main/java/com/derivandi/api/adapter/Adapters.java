package com.derivandi.api.adapter;

import com.derivandi.api.model.*;
import com.derivandi.api.processor.SimpleContext;
import com.derivandi.internal.annotationvalue.AnnotationUsageImpl;
import com.derivandi.internal.annotationvalue.AnnotationValueImpl;
import com.derivandi.internal.directive.*;
import com.derivandi.internal.model.*;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.lang.model.AnnotatedConstruct;
import javax.lang.model.element.*;
import javax.lang.model.type.*;
import javax.lang.model.util.AbstractAnnotationValueVisitor14;
import javax.lang.model.util.Elements;
import java.util.List;

import static java.util.Optional.ofNullable;


/**
 * If supporting new features in the underlying JDK API requires additional information, this API might break.
 */
public interface Adapters
{
   //derivandi -> jdk

   static AnnotationUsageAdapter adapt(JavaAnnotationUsage annotationUsage)
   {
      return new AnnotationUsageAdapter(annotationUsage);
   }

   static AnnotationValueAdapter adapt(JavaAnnotationValue<Object> annotationValue)
   {
      return new AnnotationValueAdapter(annotationValue);
   }

   static DeclaredAdapter adapt(JavaDeclared declared)
   {
      return new DeclaredAdapter(declared);
   }

   static ArrayAdapter adapt(JavaArray array)
   {
      return new ArrayAdapter(array);
   }

   static ExecutableAdapter adapt(JavaExecutable executable)
   {
      return new ExecutableAdapter(executable);
   }

   static TypeAdapter adapt(JavaType type)
   {
      return new TypeAdapter(type);
   }

   static GenericAdapter adapt(JavaGeneric generic)
   {
      return new GenericAdapter(generic);
   }

   static ModuleAdapter adapt(JavaModule module)
   {
      return new ModuleAdapter(module);
   }

   static NullAdapter adapt(JavaNull aNull)
   {
      return new NullAdapter(aNull);
   }

   static PackageAdapter adapt(JavaPackage aPackage)
   {
      return new PackageAdapter(aPackage);
   }

   static PrimitiveAdapter adapt(JavaPrimitive primitive)
   {
      return new PrimitiveAdapter(primitive);
   }

   static VoidAdapter adapt(JavaVoid aVoid)
   {
      return new VoidAdapter(aVoid);
   }

   static WildcardAdapter adapt(JavaWildcard wildcard)
   {
      return new WildcardAdapter(wildcard);
   }

   static AnnotationableAdapter adapt(JavaAnnotationable annotationable)
   {
      return new AnnotationableAdapter(annotationable);
   }

   static RecordComponentAdapter adapt(JavaRecordComponent recordComponent)
   {
      return new RecordComponentAdapter(recordComponent);
   }

   static VariableAdapter adapt(JavaVariable variable)
   {
      return new VariableAdapter(variable);
   }

   static ExportsAdapter adapt(JavaExports exports)
   {
      return new ExportsAdapter(exports);
   }

   static OpensAdapter adapt(JavaOpens opens)
   {
      return new OpensAdapter(opens);
   }

   static ProvidesAdapter adapt(JavaProvides provides)
   {
      return new ProvidesAdapter(provides);
   }

   static RequiresAdapter adapt(JavaRequires requires)
   {
      return new RequiresAdapter(requires);
   }

   static UsesAdapter adapt(JavaUses uses)
   {
      return new UsesAdapter(uses);
   }

   //jdk -> derivandi

   /**
    * Adapts a method or constructor with its executable type. To preserve generic substitutions
    * when viewing a member through a declared type, supply the type returned by
    * {@link javax.lang.model.util.Types#asMemberOf(DeclaredType, Element)}.
    *
    * @param context        the API context
    * @param element        the method or constructor declaration
    * @param executableType the executable type to expose, including any use-site substitutions
    * @return the adapted executable
    */
   static JavaExecutable adapt(SimpleContext context, ExecutableElement element, ExecutableType executableType)
   {
      return switch (element.getKind())
      {
         case METHOD -> new MethodImpl(context, element, executableType);
         case CONSTRUCTOR -> new ConstructorImpl(context, element, executableType);
         default -> throw new IllegalStateException(
               "javax.lang.model.element.ExecutableElement that is nether a METHOD, FIELD or CONSTRUCTOR\n" + element);
      };
   }

   /**
    * Adapts a variable using the supplied type mirror. This preserves generic substitutions when
    * the mirror comes from {@link javax.lang.model.util.Types#asMemberOf(DeclaredType, Element)} for fields and enum
    * constants, or from an {@link ExecutableType}'s parameter types for parameters.
    *
    * @param context    the API context
    * @param element    the variable declaration
    * @param typeMirror the variable type to expose, including any use-site substitutions
    * @return the adapted variable
    */
   static JavaVariable adapt(SimpleContext context, VariableElement element, TypeMirror typeMirror)
   {
      return switch (element.getKind())
      {
         case ENUM_CONSTANT -> new EnumConstantImpl(context, element, typeMirror);
         case FIELD -> new FieldImpl(context, element, typeMirror);
         case PARAMETER -> new ParameterImpl(context, element, typeMirror);
         default -> throw new IllegalStateException(
               "javax.lang.model.element.VariableElement that is nether a ENUM_CONSTANT, FIELD or PARAMETER\n" + element);
      };
   }

   static JavaRecordComponent adapt(SimpleContext context, RecordComponentElement recordComponentElement)
   {
      return adapt(context,
                   recordComponentElement,
                   recordComponentElement.asType(),
                   (ExecutableType) recordComponentElement.getAccessor().asType());
   }

   /**
    * Adapts a record component using its type and accessor type in the record's usage context.
    *
    * @param context        the API context
    * @param element        the record component declaration
    * @param typeMirror     the component type to expose, including use-site substitutions
    * @param accessorType the accessor type to expose, including use-site substitutions
    * @return the adapted record component
    */
   static JavaRecordComponent adapt(SimpleContext context,
                                   RecordComponentElement element,
                                   TypeMirror typeMirror,
                                   ExecutableType accessorType)
   {
      return new RecordComponentImpl(context, element, typeMirror, accessorType);
   }

   static JavaModule adapt(SimpleContext context, ModuleElement moduleElement)
   {
      return new ModuleImpl(context, moduleElement);
   }

   static JavaWildcard adapt(SimpleContext context, WildcardType wildcardType)
   {
      return new WildcardImpl(context, wildcardType);
   }

   static JavaDeclared adapt(SimpleContext context, TypeElement typeElement)
   {
      return switch (typeElement.getKind())
      {
         case ENUM -> new EnumImpl(context, typeElement);
         case CLASS -> new ClassImpl(context, typeElement);
         case ANNOTATION_TYPE -> new AnnotationImpl(context, typeElement);
         case INTERFACE -> new InterfaceImpl(context, typeElement);
         case RECORD -> new RecordImpl(context, typeElement);
         default -> throw new IllegalStateException(
               "javax.lang.model.element.TypeElement that is nether a ENUM, CLASS, ANNOTATION_TYPE, INTERFACE or RECORD\n" + typeElement);
      };
   }

   static JavaGeneric adapt(SimpleContext context, TypeParameterElement typeParameterElement)
   {
      return new GenericImpl(context, typeParameterElement);
   }

   /// This Method constructs [Object]s based on [Element]s. They represent a specific usage. `List<String>` for example.
   /// If you want to represent the abstract code like `List<T>` then use [TypeMirror]s.
   static Object adapt(SimpleContext context, Element element)
   {
      return switch (element.getKind())
      {
         case PACKAGE -> adapt(context, (PackageElement) element);
         case ENUM, RECORD, ANNOTATION_TYPE, CLASS, INTERFACE -> adapt(context, (TypeElement) element);
         case TYPE_PARAMETER -> adapt(context, (TypeParameterElement) element);
         case MODULE -> adapt(context, (ModuleElement) element);
         case RECORD_COMPONENT -> adapt(context, (RecordComponentElement) element);
         case METHOD, CONSTRUCTOR -> adapt(context, ((ExecutableElement) element), (ExecutableType) element.asType());
         case PARAMETER, FIELD, ENUM_CONSTANT -> adapt(context, ((VariableElement) element), element.asType());
         case OTHER, STATIC_INIT, INSTANCE_INIT, EXCEPTION_PARAMETER, RESOURCE_VARIABLE,
              BINDING_VARIABLE, LOCAL_VARIABLE ->
               throw new IllegalArgumentException(element.getKind() + " is not exposed through annotation processing and not supported");
      };
   }

   /// This Method constructs [JavaType]s based on [TypeMirror]s. They represent the abstract code. `List<T>` for example.
   /// If you want a specific usage like `List<String>` then you should use the specific [Element].
   ///
   /// [TypeKind#EXECUTABLE], [TypeKind#NONE], [TypeKind#PACKAGE], [TypeKind#MODULE] can not be used with this method as information would be
   /// missing, that is needed for there creation. Use [Element]s to create them.
   static JavaType adapt(SimpleContext context, TypeMirror typeMirror)
   {
      return switch (typeMirror.getKind())
      {
         case BOOLEAN, DOUBLE, BYTE, SHORT, INT, LONG, CHAR, FLOAT -> adapt(context, (PrimitiveType) typeMirror);
         case ARRAY -> adapt(context, (ArrayType) typeMirror);
         case DECLARED -> adapt(context, ((DeclaredType) typeMirror));
         case WILDCARD -> adapt(context, (WildcardType) typeMirror);
         case VOID -> adapt(context, ((NoType) typeMirror));
         case NULL -> adapt(context, (NullType) typeMirror);
         case TYPEVAR -> adapt(context, ((TypeVariable) typeMirror));
         case INTERSECTION -> adapt(context, ((IntersectionType) typeMirror));
         case ERROR -> adapt(context, ((ErrorType) typeMirror));
         case EXECUTABLE, NONE, PACKAGE, MODULE -> throw new IllegalArgumentException(
               "for " +
               typeMirror.getKind() +
               " use Ap.Adapters.adapt(LM_Context, javax.lang.model.element.Element) as they don't extend " + JavaType.class.getSimpleName());
         case OTHER, UNION ->
               throw new IllegalArgumentException(typeMirror.getKind() + " is not exposed through annotation processing and not supported");
      };
   }

   static JavaDeclared adapt(SimpleContext context, DeclaredType declaredType)
   {
      if (TypeKind.ERROR.equals(declaredType.getKind()))
      {
         return adapt(context, ((ErrorType) declaredType));
      }

      return switch (adapt(context).toTypes().asElement(declaredType).getKind())
      {
         case ENUM -> new EnumImpl(context, declaredType);
         case CLASS -> new ClassImpl(context, declaredType);
         case ANNOTATION_TYPE -> new AnnotationImpl(context, declaredType);
         case INTERFACE -> new InterfaceImpl(context, declaredType);
         case RECORD -> new RecordImpl(context, declaredType);
         default -> throw new IllegalStateException(
               "javax.lang.model.type.DeclaredType that is nether a ENUM, CLASS, ANNOTATION_TYPE, INTERFACE or RECORD\n" + declaredType);
      };
   }

   static JavaUnresolved adapt(SimpleContext context, ErrorType errorType)
   {
      return new UnresolvedImpl(context, errorType);
   }

   /// used to create [JavaVoid].
   /// For [TypeKind#PACKAGE] use [#adapt(SimpleContext , PackageElement)] and for [TypeKind#MODULE] use [#adapt(SimpleContext , ModuleElement)].
   /// javax.lang.model has no specific type that represents [Void], this api can therefore not be more specific.
   static JavaVoid adapt(SimpleContext context, NoType noType)
   {
      if (!TypeKind.VOID.equals(noType.getKind()))
      {
         throw new IllegalArgumentException(
               "For javax.lang.model.type.NoType other then Void use LM_Adapters.adapt(LM_Context, Element/ModuleElement/PackageElement)");
      }
      return new VoidImpl(context, noType);
   }

   static JavaGeneric adapt(SimpleContext context, IntersectionType intersectionType)
   {
      return new IntersectionImpl(context, intersectionType);
   }

   static JavaGeneric adapt(SimpleContext context, TypeVariable typeVariable)
   {
      return new GenericImpl(context, typeVariable);
   }

   static JavaNull adapt(SimpleContext context, NullType nullType)
   {
      return new NullImpl(context, nullType);
   }

   static JavaArray adapt(SimpleContext context, ArrayType arrayType)
   {
      return new ArrayImpl(context, arrayType);
   }

   static JavaPrimitive adapt(SimpleContext context, PrimitiveType primitiveType)
   {
      return switch (primitiveType.getKind())
      {
         case BOOLEAN -> new PrimitiveImpl.LM_booleanImpl(context, primitiveType);
         case BYTE -> new PrimitiveImpl.LM_byteImpl(context, primitiveType);
         case SHORT -> new PrimitiveImpl.LM_shortImpl(context, primitiveType);
         case INT -> new PrimitiveImpl.LM_intImpl(context, primitiveType);
         case LONG -> new PrimitiveImpl.LM_longImpl(context, primitiveType);
         case CHAR -> new PrimitiveImpl.LM_charImpl(context, primitiveType);
         case FLOAT -> new PrimitiveImpl.LM_floatImpl(context, primitiveType);
         case DOUBLE -> new PrimitiveImpl.LM_doubleImpl(context, primitiveType);
         default -> throw new IllegalArgumentException(primitiveType.getClass().getName() +
                                                       " that is nether a BOOLEAN, BYTE, SHORT, INT, LONG, CHAR, FLOAT or DOUBLE\n" +
                                                       primitiveType);
      };
   }

   static JavaPackage adapt(SimpleContext context, PackageElement packageElement)
   {
      return new PackageImpl(context, packageElement);
   }

   static JavaAnnotationUsage adapt(SimpleContext context, @Nullable AnnotatedConstruct annotated, AnnotationMirror annotationMirror)
   {
      return new AnnotationUsageImpl(context, annotated, annotationMirror);
   }

   static List<JavaAnnotationUsage> adapt(SimpleContext context,
                                          @Nullable AnnotatedConstruct annotated,
                                          List<? extends AnnotationMirror> annotationMirrors)
   {
      return annotationMirrors.stream()
                              .map(annotationMirror -> new AnnotationUsageImpl(context, annotated, annotationMirror))
                              .map(JavaAnnotationUsage.class::cast)
                              .toList();
   }

   static JavaDirective adapt(SimpleContext context, ModuleElement declaringModule, ModuleElement.Directive directive)
   {
      return switch (directive.getKind())
      {
         case REQUIRES -> adapt(context, declaringModule, ((ModuleElement.RequiresDirective) directive));
         case EXPORTS -> adapt(context, declaringModule, ((ModuleElement.ExportsDirective) directive));
         case OPENS -> adapt(context, declaringModule, ((ModuleElement.OpensDirective) directive));
         case USES -> adapt(context, declaringModule, ((ModuleElement.UsesDirective) directive));
         case PROVIDES -> adapt(context, declaringModule, ((ModuleElement.ProvidesDirective) directive));
      };
   }

   static JavaExports adapt(SimpleContext context, ModuleElement declaringModule, ModuleElement.ExportsDirective exportsDirective)
   {
      return new ExportsImpl(context, declaringModule, exportsDirective);
   }

   static JavaOpens adapt(SimpleContext context, ModuleElement declaringModule, ModuleElement.OpensDirective opensDirective)
   {
      return new OpensImpl(context, declaringModule, opensDirective);
   }

   static JavaProvides adapt(SimpleContext context, ModuleElement declaringModule, ModuleElement.ProvidesDirective providesDirective)
   {
      return new ProvidesImpl(context, declaringModule, providesDirective);
   }

   static JavaRequires adapt(SimpleContext context, ModuleElement declaringModule, ModuleElement.RequiresDirective requiresDirective)
   {
      return new RequiresImpl(context, declaringModule, requiresDirective);
   }

   static JavaUses adapt(SimpleContext context, ModuleElement declaringModule, ModuleElement.UsesDirective usesDirective)
   {
      return new UsesImpl(context, declaringModule, usesDirective);
   }

   ///
   /// @param explicitValue usualy from [javax.lang.model.element.AnnotationMirror#getElementValues]
   /// @param value usualy from [javax.lang.model.util.Elements#getElementValuesWithDefaults]
   static JavaAnnotationValue<Object> adapt(SimpleContext context,
                                            @Nullable AnnotationValue explicitValue,
                                            @NotNull AnnotationValue value)
   {
      //noinspection DataFlowIssue,unchecked
      return (JavaAnnotationValue<Object>) value.accept(new AbstractAnnotationValueVisitor14<JavaAnnotationValue<? extends Object>, Void>()
      {
         @Override
         public JavaAnnotationValue<Boolean> visitBoolean(boolean b, Void unused)
         {
            return new AnnotationValueImpl.BooleanValueImpl(context,
                                                            explicitValue,
                                                            ofNullable(explicitValue).map(AnnotationValue::getValue)
                                                                                     .map(Boolean.class::cast)
                                                                                     .orElse(null),
                                                            value,
                                                            b);
         }

         @Override
         public JavaAnnotationValue<Byte> visitByte(byte b, Void unused)
         {
            return new AnnotationValueImpl.ByteValueImpl(context,
                                                         explicitValue,
                                                         ofNullable(explicitValue).map(AnnotationValue::getValue)
                                                                                  .map(Byte.class::cast)
                                                                                  .orElse(null),
                                                         value,
                                                         b);
         }

         @Override
         public JavaAnnotationValue<Character> visitChar(char c, Void unused)
         {
            return new AnnotationValueImpl.CharacterValueImpl(context,
                                                              explicitValue,
                                                              ofNullable(explicitValue).map(AnnotationValue::getValue)
                                                                                       .map(Character.class::cast)
                                                                                       .orElse(null),
                                                              value,
                                                              c);
         }

         @Override
         public JavaAnnotationValue<Double> visitDouble(double d, Void unused)
         {
            return new AnnotationValueImpl.DoubleValueImpl(context,
                                                           explicitValue,
                                                           ofNullable(explicitValue).map(AnnotationValue::getValue)
                                                                                    .map(Double.class::cast)
                                                                                    .orElse(null),
                                                           value,
                                                           d);
         }

         @Override
         public JavaAnnotationValue<Float> visitFloat(float f, Void unused)
         {
            return new AnnotationValueImpl.FloatValueImpl(context,
                                                          explicitValue,
                                                          ofNullable(explicitValue).map(AnnotationValue::getValue)
                                                                                   .map(Float.class::cast)
                                                                                   .orElse(null),
                                                          value,
                                                          f);
         }

         @Override
         public JavaAnnotationValue<Integer> visitInt(int i, Void unused)
         {
            return new AnnotationValueImpl.IntegerValueImpl(context,
                                                            explicitValue,
                                                            ofNullable(explicitValue).map(AnnotationValue::getValue)
                                                                                     .map(Integer.class::cast)
                                                                                     .orElse(null),
                                                            value,
                                                            i);
         }

         @Override
         public JavaAnnotationValue<Long> visitLong(long i, Void unused)
         {
            return new AnnotationValueImpl.LongValueImpl(context,
                                                         explicitValue,
                                                         ofNullable(explicitValue).map(AnnotationValue::getValue)
                                                                                  .map(Long.class::cast)
                                                                                  .orElse(null),
                                                         value,
                                                         i);
         }

         @Override
         public JavaAnnotationValue<Short> visitShort(short s, Void unused)
         {
            return new AnnotationValueImpl.ShortValueImpl(context,
                                                          explicitValue,
                                                          ofNullable(explicitValue).map(AnnotationValue::getValue)
                                                                                   .map(Short.class::cast)
                                                                                   .orElse(null),
                                                          value,
                                                          s);
         }

         @Override
         public JavaAnnotationValue<String> visitString(String s, Void unused)
         {
            return new AnnotationValueImpl.StringValueImpl(context,
                                                           explicitValue,
                                                           ofNullable(explicitValue).map(AnnotationValue::getValue)
                                                                                    .map(String.class::cast)
                                                                                    .orElse(null),
                                                           value,
                                                           s);
         }

         @Override
         public JavaAnnotationValue<JavaType> visitType(TypeMirror t, Void unused)
         {
            return new AnnotationValueImpl.TypeValueImpl(context,
                                                         explicitValue,
                                                         ofNullable(explicitValue).map(AnnotationValue::getValue)
                                                                                  .map(TypeMirror.class::cast)
                                                                                  .map(typeMirror -> adapt(context, typeMirror))
                                                                                  .orElse(null),
                                                         value,
                                                         adapt(context, t));
         }

         @Override
         public JavaAnnotationValue<JavaEnumConstant> visitEnumConstant(VariableElement c, Void unused)
         {
            return new AnnotationValueImpl.EnumValueImpl(context,
                                                         explicitValue,
                                                         ofNullable(explicitValue).map(AnnotationValue::getValue)
                                                                                  .map(VariableElement.class::cast)
                                                                                  .map(variableElement -> adapt(context, variableElement, variableElement.asType()))
                                                                                  .map(JavaEnumConstant.class::cast)
                                                                                  .orElse(null),
                                                         value,
                                                         ((JavaEnumConstant) adapt(context, c, c.asType())));
         }

         @Override
         public JavaAnnotationValue<JavaAnnotationUsage> visitAnnotation(AnnotationMirror a, Void unused)
         {
            return new AnnotationValueImpl.AnnotationUsageValueImpl(context,
                                                                    explicitValue,
                                                                    ofNullable(explicitValue).map(AnnotationValue::getValue)
                                                                                             .map(AnnotationMirror.class::cast)
                                                                                             .map(annotationMirror -> adapt(context,
                                                                                                                            null,
                                                                                                                            annotationMirror))
                                                                                             .orElse(null),
                                                                    value,
                                                                    adapt(context, null, a));
         }

         @Override
         public JavaAnnotationValue<JavaAnnotationValue<Object>> visitArray(List<? extends AnnotationValue> vals, Void unused)
         {
            //noinspection unchecked,rawtypes
            return new AnnotationValueImpl.ValuesImpl(context,
                                                      explicitValue,
                                                      ofNullable(explicitValue).map(AnnotationValue::getValue)
                                                                               .map(obj ->
                                                                                    {
                                                                                       //noinspection unchecked
                                                                                       return ((List<AnnotationValue>) obj);
                                                                                    })
                                                                               .map(annotationValues ->
                                                                                          annotationValues.stream()
                                                                                                          .map(annotationValue ->
                                                                                                                     adapt(context,
                                                                                                                           annotationValue,
                                                                                                                           annotationValue))
                                                                                                          .toList())
                                                                               .orElse(null),
                                                      value,
                                                      vals.stream()
                                                          .map(annotationValue ->
                                                                     adapt(context,
                                                                           explicitValue == null ? null : annotationValue,
                                                                           annotationValue))
                                                          .toList());
         }
      }, null);
   }

   static JavaOrigin adapt(Elements.Origin origin)
   {
      return switch (origin)
      {
         case EXPLICIT -> JavaOrigin.SOURCE_DECLARED;
         case MANDATED -> JavaOrigin.LANGUAGE_REQUIRED;
         case SYNTHETIC -> JavaOrigin.COMPILER_GENERATED;
      };
   }

   static ContextAdapter adapt(SimpleContext context)
   {
      return new ContextAdapter(context);
   }
}
