package com.derivandi.internal;

import com.derivandi.api.dsl.JavaDsl;
import com.derivandi.api.dsl.VariableTypeRenderable;
import com.derivandi.api.dsl.annotation_usage.AnnotationUsageRenderable;
import com.derivandi.api.dsl.class_.ClassRenderable;
import com.derivandi.api.dsl.declared.DeclaredRenderable;
import com.derivandi.api.dsl.interface_.InterfaceGenericStep;
import com.derivandi.api.dsl.interface_.InterfaceRenderable;
import com.derivandi.api.dsl.method.MethodRenderable;
import com.derivandi.api.dsl.package_.PackageRenderable;
import com.derivandi.api.model.*;
import com.derivandi.api.processor.DerivandiProcessor;
import com.derivandi.api.processor.ProcessorBuilder;
import com.derivandi.api.processor.ProcessorConfiguration;
import com.derivandi.api.processor.SimpleContext;
import org.jetbrains.annotations.NotNullByDefault;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static com.derivandi.api.dsl.JavaDsl.*;
import static com.derivandi.api.dsl.RenderingContext.createRenderingContext;
import static java.lang.Character.toLowerCase;

@NotNullByDefault
public class TypesafeUsageGenerator
      extends DerivandiProcessor
{
   private static final String GENERATE_TYPESAFE_USAGE_NAME = "com.derivandi.api.generate.GenerateTypesafeUsage";

   private static final PackageRenderable MODEL_PACKAGE = packageInfo().name("com.derivandi.api.model");
   private static final PackageRenderable JAVA_LANG_PACKAGE = packageInfo().name("java.lang");
   private static final InterfaceRenderable ANNOTATION_USAGE = interface_().package_(MODEL_PACKAGE).name("JavaAnnotationUsage");
   private static final AnnotationUsageRenderable OVERRIDE_USAGE = annotationUsage().type(annotation().package_(JAVA_LANG_PACKAGE)
                                                                                                      .name("Override"));
   private static final ClassRenderable STRING = class_().package_(JAVA_LANG_PACKAGE).name("String");

   @Override
   public ProcessorConfiguration buildProcessor(ProcessorBuilder processorBuilder)
   {
      return processorBuilder.process(TypesafeUsageGenerator::process);
   }

   private static void process(SimpleContext context)
   {
      for (JavaAnnotation annotated : getAnnotated(context))
      {
         context.writeAndCompileSourceFile(createTypeSafeUsage(annotated));
      }
   }

   private static Set<JavaAnnotation> getAnnotated(SimpleContext context)
   {
      return context.getAnnotation(GENERATE_TYPESAFE_USAGE_NAME)
                    .map(annotation ->
                         {
                            //noinspection unchecked
                            return context.getAnnotatedWith(annotation)
                                          .stream()
                                          .map(annotation1 -> annotation1.getFirstUsageOf(annotation).orElseThrow())
                                          .map(annotationUsage -> annotationUsage.getValue("value").orElseThrow())
                                          .map(annotationValue -> ((JavaAnnotationValue.Values<JavaAnnotationValue.TypeValue>) annotationValue))
                                          .map(JavaAnnotationValue.Values::getValue)
                                          .flatMap(Collection::stream)
                                          .map(JavaAnnotationValue.TypeValue::getValue)
                                          .filter(JavaAnnotation.class::isInstance)
                                          .map(JavaAnnotation.class::cast)
                                          .collect(Collectors.toSet());
                         }).orElse(Collections.emptySet());
   }

   public static ClassRenderable createTypeSafeUsage(JavaAnnotation annotation)
   {
      String fieldName = getFieldName(annotation);

      return class_().package_(annotation.getPackage())
                     .import_(JavaDsl.import_("java.util.Objects"))
                     .import_(JavaDsl.import_("com.derivandi.api.dsl.RenderingContext"))
                     .import_(JavaDsl.import_("com.derivandi.api.model.JavaAnnotationValue"))
                     .import_(JavaDsl.import_("com.derivandi.api.model.JavaMethod"))
                     .import_(JavaDsl.import_("com.derivandi.api.model.JavaNestedAnnotationValue"))
                     .annotate(JavaDsl.generated(TypesafeUsageGenerator.class.getName()))
                     .public_().name(annotation.getName() + "TypesafeUsage")
                     .implements_(ANNOTATION_USAGE)
                     .field(field().private_()
                                   .static_()
                                   .final_()
                                   .type(STRING)
                                   .name("QUALIFIED_ANNOTATION_NAME")
                                   .initializer("\"" + annotation.getQualifiedName() + "\""))
                     .field(field().private_().final_().type(ANNOTATION_USAGE).name(fieldName))
                     .constructor(constructor().public_()
                                               .surroundingType()
                                               .parameter(parameter(ANNOTATION_USAGE, "usage"))
                                               .body("""
                                                     Objects.requireNonNull(usage);
                                                     
                                                     String qualifiedName = usage.getAnnotation().getQualifiedName();
                                                     
                                                     if (!QUALIFIED_ANNOTATION_NAME.equals(qualifiedName)) {
                                                     
                                                        throw new IllegalArgumentException("This Meta-Model represents a usage of \\"" +
                                                                                           QUALIFIED_ANNOTATION_NAME + "\\" not \\"" + qualifiedName + "\\"");
                                                     }
                                                     this.%s = usage;
                                                     """.formatted(fieldName)))
                     .method(createAccessors(annotation, fieldName))
                     .method(method().private_()
                                     .static_()
                                     .resultType(class_().package_(JAVA_LANG_PACKAGE).name("Class").genericUsage("?"))
                                     .name("resolveEnumName")
                                     .parameter(parameter(interface_().package_(MODEL_PACKAGE).name("JavaEnumConstant"), "enumConstant"))
                                     .body("""
                                           try {
                                              return Class.forName(enumConstant.getSurrounding().getBinaryName());
                                           }
                                           catch (ClassNotFoundException e) {
                                              throw new RuntimeException(e);
                                           }
                                           """))
                     .method(method().annotate(OVERRIDE_USAGE)
                                     .public_()
                                     .resultType(interface_().package_("java.util").name("Map").genericUsage("JavaMethod", "JavaAnnotationValue"))
                                     .name("getValues")
                                     .body("return %s.getValues();".formatted(fieldName)))
                     .method(method().annotate(OVERRIDE_USAGE)
                                     .public_().resultType(interface_().package_(MODEL_PACKAGE).name("JavaAnnotation")).name("getAnnotation")
                                     .body("return %s.getAnnotation();".formatted(fieldName)))
                     .method(method().annotate(OVERRIDE_USAGE)
                                     .public_()
                                     .resultType(interface_().package_(MODEL_PACKAGE).name("JavaOrigin"))
                                     .name("getOrigin")
                                     .body("return %s.getOrigin();".formatted(fieldName)))
                     .method(method().annotate(OVERRIDE_USAGE)
                                     .public_().resultType(STRING).name("renderDeclaration").parameter("RenderingContext renderingContext")
                                     .body("return %s.renderDeclaration(renderingContext);".formatted(fieldName)));
   }

   private static String getFieldName(JavaAnnotation annotation)
   {
      String typeName = annotation.getName();
      return toLowerCase(typeName.charAt(0)) + typeName.substring(1);
   }

   private static List<MethodRenderable> createAccessors(JavaAnnotation annotation, String fieldName)
   {
      return annotation.getMethods().stream().flatMap(method -> Stream.of(accessorMethod(fieldName, method),
                                                                          valueMethod(fieldName, method))).toList();
   }

   private static MethodRenderable accessorMethod(String fieldName, JavaMethod method)
   {
      VariableTypeRenderable accessorType = createAccessorType(method.getResultType());
      if (method.getResultType() instanceof JavaArray array)
      {
         String start = "return (List) ((JavaAnnotationValue.Values<?>) %s.getValue(\"%s\").orElseThrow()).getValue().stream()".formatted(fieldName, method.getName());
         return method().public_().resultType(accessorType)
                        .name(method.getName())
                        .body(start + listType(array.getComponentType()) + ".toList();");
      }
      if (method.getResultType() instanceof JavaEnum anEnum)
      {
         return method().public_().resultType(accessorType)
                        .name(method.getName())
                        .body("""
                              JavaEnumConstant enumConstant = (JavaEnumConstant) %s.getValue("%s").orElseThrow().getValue();
                              return Enum.valueOf((Class<%s>) resolveEnumName(enumConstant), enumConstant.getName());
                              """.formatted(fieldName,
                                            method.getName(),
                                            anEnum.renderType(createRenderingContext())));
      }
      return method().public_().resultType(accessorType)
                     .name(method.getName())
                     .body("return (%s) %s.getValue(\"%s\").orElseThrow().getValue();"
                                 .formatted(accessorType.renderType(createRenderingContext()), fieldName, method.getName()));
   }

   private static String listType(JavaType type)
   {
      return switch (type)
      {
         //@formatter:off
         case JavaClass aClass when "java.lang.String".equals(aClass.getQualifiedName()) -> ".map(JavaNestedAnnotationValue.StringValue.class::cast).map(JavaNestedAnnotationValue.StringValue::getValue)";
         case JavaClass aClass when "java.lang.Class".equals(aClass.getQualifiedName()) -> ".map(JavaNestedAnnotationValue.TypeValue.class::cast).map(JavaNestedAnnotationValue.TypeValue::getValue)";
         case JavaPrimitiveBoolean aBoolean -> ".map(JavaNestedAnnotationValue.BooleanValue.class::cast).map(JavaNestedAnnotationValue.BooleanValue::getValue)";
         case JavaPrimitiveByte aByte -> ".map(JavaNestedAnnotationValue.ByteValue.class::cast).map(JavaNestedAnnotationValue.ByteValue::getValue)";
         case JavaPrimitiveShort aShort -> ".map(JavaNestedAnnotationValue.ShortValue.class::cast).map(JavaNestedAnnotationValue.ShortValue::getValue)";
         case JavaPrimitiveInt anInt -> ".map(JavaNestedAnnotationValue.IntegerValue.class::cast).map(JavaNestedAnnotationValue.IntegerValue::getValue)";
         case JavaPrimitiveLong aLong -> ".map(JavaNestedAnnotationValue.LongValue.class::cast).map(JavaNestedAnnotationValue.LongValue::getValue)";
         case JavaPrimitiveChar aChar -> ".map(JavaNestedAnnotationValue.CharacterValue.class::cast).map(JavaNestedAnnotationValue.CharacterValue::getValue)";
         case JavaPrimitiveFloat aFloat -> ".map(JavaNestedAnnotationValue.FloatValue.class::cast).map(JavaNestedAnnotationValue.FloatValue::getValue)";
         case JavaPrimitiveDouble aDouble -> ".map(JavaNestedAnnotationValue.DoubleValue.class::cast).map(JavaNestedAnnotationValue.DoubleValue::getValue)";
         case JavaEnum anEnum ->".map(JavaNestedAnnotationValue.EnumValue.class::cast).map(JavaNestedAnnotationValue.EnumValue::getValue).map(enumConstant -> Enum.valueOf((Class<%s>) resolveEnumName(enumConstant), enumConstant.getName()))".formatted(anEnum.renderType(createRenderingContext()));
         case JavaAnnotation annotation ->".map(JavaNestedAnnotationValue.AnnotationUsageValue.class::cast).map(JavaNestedAnnotationValue.AnnotationUsageValue::getValue)";
         case JavaArray array ->".map(o -> (JavaAnnotationValue.Values<?>) o).flatMap(values -> values.getValue().stream())" + listType(array.getComponentType());
         default -> throw new IllegalStateException();
         //@formatter:on
      };
   }

   private static VariableTypeRenderable createAccessorType(JavaType returnType)
   {
      return switch (returnType)
      {
         //@formatter:off
         case JavaClass aClass when "java.lang.String".equals(aClass.getQualifiedName()) -> class_().package_(JAVA_LANG_PACKAGE).name("String");
         case JavaClass aClass when "java.lang.Class".equals(aClass.getQualifiedName()) -> interface_().package_(MODEL_PACKAGE).name("JavaType");
         case JavaPrimitiveBoolean aBoolean -> class_().noPackage().name("boolean");
         case JavaPrimitiveByte aByte -> class_().noPackage().name("byte");
         case JavaPrimitiveShort aShort -> class_().noPackage().name("short");
         case JavaPrimitiveInt anInt -> class_().noPackage().name("int");
         case JavaPrimitiveLong aLong -> class_().noPackage().name("long");
         case JavaPrimitiveChar aChar -> class_().noPackage().name("char");
         case JavaPrimitiveFloat aFloat -> class_().noPackage().name("float");
         case JavaPrimitiveDouble aDouble -> class_().noPackage().name("double");
         case JavaEnum anEnum -> anEnum;
         case JavaAnnotation annotation -> ANNOTATION_USAGE;
         case JavaArray array -> interface_().package_("java.util").name("List").genericUsage(createArrayAccessorType(array.getComponentType()));
         default -> throw new IllegalStateException();
         //@formatter:on
      };
   }

   private static VariableTypeRenderable createArrayAccessorType(JavaType componentType)
   {
      return switch (componentType)
      {
         case JavaPrimitiveBoolean aBoolean -> class_().package_(JAVA_LANG_PACKAGE).name("Boolean");
         case JavaPrimitiveByte aByte -> class_().package_(JAVA_LANG_PACKAGE).name("Byte");
         case JavaPrimitiveShort aShort -> class_().package_(JAVA_LANG_PACKAGE).name("Short");
         case JavaPrimitiveInt anInt -> class_().package_(JAVA_LANG_PACKAGE).name("Integer");
         case JavaPrimitiveLong aLong -> class_().package_(JAVA_LANG_PACKAGE).name("Long");
         case JavaPrimitiveChar aChar -> class_().package_(JAVA_LANG_PACKAGE).name("Character");
         case JavaPrimitiveFloat aFloat -> class_().package_(JAVA_LANG_PACKAGE).name("Float");
         case JavaPrimitiveDouble aDouble -> class_().package_(JAVA_LANG_PACKAGE).name("Double");
         default -> createAccessorType(componentType);
      };
   }

   private static MethodRenderable valueMethod(String fieldName, JavaMethod method)
   {
      DeclaredRenderable accessorType = createValueAccessorType(method.getResultType());

      return method().public_().resultType(accessorType)
                     .name(method.getName() + "Value")
                     .body("return (%s) %s.getValue(\"%s\").orElseThrow();"
                                 .formatted(accessorType.renderSimpleName(createRenderingContext()), fieldName, method.getName()));
   }

   private static DeclaredRenderable createValueAccessorType(JavaType returnType)
   {
      InterfaceGenericStep genericStep =
            interface_().package_(MODEL_PACKAGE)
                        .name(switch (returnType)
                              {
                                 case JavaClass aClass when "java.lang.String".equals(aClass.getQualifiedName()) ->
                                       "JavaAnnotationValue.StringValue";
                                 case JavaClass aClass when "java.lang.Class".equals(aClass.getQualifiedName()) -> "JavaAnnotationValue.TypeValue";
                                 case JavaPrimitiveBoolean aBoolean -> "JavaAnnotationValue.BooleanValue";
                                 case JavaPrimitiveByte aByte -> "JavaAnnotationValue.ByteValue";
                                 case JavaPrimitiveShort aShort -> "JavaAnnotationValue.ShortValue";
                                 case JavaPrimitiveInt anInt -> "JavaAnnotationValue.IntegerValue";
                                 case JavaPrimitiveLong aLong -> "JavaAnnotationValue.LongValue";
                                 case JavaPrimitiveChar aChar -> "JavaAnnotationValue.CharacterValue";
                                 case JavaPrimitiveFloat aFloat -> "JavaAnnotationValue.FloatValue";
                                 case JavaPrimitiveDouble aDouble -> "JavaAnnotationValue.DoubleValue";
                                 case JavaEnum anEnum -> "JavaAnnotationValue.EnumValue";
                                 case JavaAnnotation annotation -> "JavaAnnotationValue.AnnotationUsageValue";
                                 case JavaArray array -> "JavaAnnotationValue.Values";
                                 default -> throw new IllegalStateException();
                              });
      if (!(returnType instanceof JavaArray array))
      {
         return genericStep;
      }
      return genericStep.genericUsage(createValueAccessorType(array.getComponentType()));
   }
}