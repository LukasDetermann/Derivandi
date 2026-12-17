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

   private static final PackageRenderable DERIVANDI_PACKAGE = packageInfo().name("com.derivandi.api");
   private static final PackageRenderable JAVA_LANG_PACKAGE = packageInfo().name("java.lang");
   private static final InterfaceRenderable ANNOTATION_USAGE = interface_().package_(DERIVANDI_PACKAGE).name("D.AnnotationUsage");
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
                                     .parameter(parameter(interface_().package_(DERIVANDI_PACKAGE).name("D.EnumConstant"), "enumConstant"))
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
                                     .resultType(interface_().package_("java.util").name("Map").genericUsage("D.Method", "D.AnnotationValue"))
                                     .name("getValues")
                                     .body("return %s.getValues();".formatted(fieldName)))
                     .method(method().annotate(OVERRIDE_USAGE)
                                     .public_().resultType(interface_().package_(DERIVANDI_PACKAGE).name("D.Annotation")).name("getAnnotation")
                                     .body("return %s.getAnnotation();".formatted(fieldName)))
                     .method(method().annotate(OVERRIDE_USAGE)
                                     .public_()
                                     .resultType(interface_().package_(DERIVANDI_PACKAGE).name("Origin"))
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
         String start = "return (List) ((D.AnnotationValue.Values<?>) %s.getValue(\"%s\").orElseThrow()).getValue().stream()".formatted(fieldName, method.getName());
         return method().public_().resultType(accessorType)
                        .name(method.getName())
                        .body(start + listType(array.getComponentType()) + ".toList();");
      }
      if (method.getResultType() instanceof JavaEnumConstant enumConstant)
      {
         return method().public_().resultType(accessorType)
                        .name(method.getName())
                        .body("""
                              D.EnumConstant enumConstant = (D.EnumConstant) %s.getValue("%s").orElseThrow().getValue();
                              return Enum.valueOf((Class<%s>) resolveEnumName(enumConstant), enumConstant.getName());
                              """.formatted(fieldName, method.getName(), enumConstant.getSurrounding().getName()));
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
         case JavaClass aClass when "java.lang.String".equals(aClass.getQualifiedName()) -> ".map(D.NestedAnnotationValue.StringValue.class::cast).map(D.NestedAnnotationValue.StringValue::getValue)";
         case JavaClass aClass when "java.lang.Class".equals(aClass.getQualifiedName()) -> ".map(D.NestedAnnotationValue.TypeValue.class::cast).map(D.NestedAnnotationValue.TypeValue::getValue)";
         case JavaPrimitiveBoolean aBoolean -> ".map(D.NestedAnnotationValue.BooleanValue.class::cast).map(D.NestedAnnotationValue.BooleanValue::getValue)";
         case JavaPrimitiveByte aByte -> ".map(D.NestedAnnotationValue.ByteValue.class::cast).map(D.NestedAnnotationValue.ByteValue::getValue)";
         case JavaPrimitiveShort aShort -> ".map(D.NestedAnnotationValue.ShortValue.class::cast).map(D.NestedAnnotationValue.ShortValue::getValue)";
         case JavaPrimitiveInt anInt -> ".map(D.NestedAnnotationValue.IntegerValue.class::cast).map(D.NestedAnnotationValue.IntegerValue::getValue)";
         case JavaPrimitiveLong aLong -> ".map(D.NestedAnnotationValue.LongValue.class::cast).map(D.NestedAnnotationValue.LongValue::getValue)";
         case JavaPrimitiveChar aChar -> ".map(D.NestedAnnotationValue.CharacterValue.class::cast).map(D.NestedAnnotationValue.CharacterValue::getValue)";
         case JavaPrimitiveFloat aFloat -> ".map(D.NestedAnnotationValue.FloatValue.class::cast).map(D.NestedAnnotationValue.FloatValue::getValue)";
         case JavaPrimitiveDouble aDouble -> ".map(D.NestedAnnotationValue.DoubleValue.class::cast).map(D.NestedAnnotationValue.DoubleValue::getValue)";
         case JavaEnum anEnum ->".map(D.NestedAnnotationValue.EnumValue.class::cast).map(D.NestedAnnotationValue.EnumValue::getValue).map(enumConstant -> Enum.valueOf((Class<%s>) resolveEnumName(enumConstant), enumConstant.getName()))".formatted(anEnum.getName());
         case JavaAnnotation annotation ->".map(D.NestedAnnotationValue.AnnotationUsageValue.class::cast).map(D.NestedAnnotationValue.AnnotationUsageValue::getValue)";
         case JavaArray array ->".map(o -> (D.AnnotationValue.Values<?>) o).flatMap(values -> values.getValue().stream())" + listType(array.getComponentType());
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
         case JavaClass aClass when "java.lang.Class".equals(aClass.getQualifiedName()) -> interface_().package_(DERIVANDI_PACKAGE).name("D.AnnotationValue.TypeValue");
         case JavaPrimitiveBoolean aBoolean -> class_().noPackage().name("boolean");
         case JavaPrimitiveByte aByte -> class_().noPackage().name("byte");
         case JavaPrimitiveShort aShort -> class_().noPackage().name("short");
         case JavaPrimitiveInt anInt -> class_().noPackage().name("int");
         case JavaPrimitiveLong aLong -> class_().noPackage().name("long");
         case JavaPrimitiveChar aChar -> class_().noPackage().name("char");
         case JavaPrimitiveFloat aFloat -> class_().noPackage().name("float");
         case JavaPrimitiveDouble aDouble -> class_().noPackage().name("double");
         case JavaEnum anEnum -> anEnum;
         case JavaAnnotation annotation -> annotation;
         case JavaArray array -> interface_().package_("java.util").name("List").genericUsage(createAccessorType(array.getComponentType()));
         default -> throw new IllegalStateException();
         //@formatter:on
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
            interface_().package_(DERIVANDI_PACKAGE)
                        .name(switch (returnType)
                              {
                                 case JavaClass aClass when "java.lang.String".equals(aClass.getQualifiedName()) ->
                                       "D.AnnotationValue.StringValue";
                                 case JavaClass aClass when "java.lang.Class".equals(aClass.getQualifiedName()) -> "D.AnnotationValue.TypeValue";
                                 case JavaPrimitiveBoolean aBoolean -> "D.AnnotationValue.BooleanValue";
                                 case JavaPrimitiveByte aByte -> "D.AnnotationValue.ByteValue";
                                 case JavaPrimitiveShort aShort -> "D.AnnotationValue.ShortValue";
                                 case JavaPrimitiveInt anInt -> "D.AnnotationValue.IntegerValue";
                                 case JavaPrimitiveLong aLong -> "D.AnnotationValue.LongValue";
                                 case JavaPrimitiveChar aChar -> "D.AnnotationValue.CharacterValue";
                                 case JavaPrimitiveFloat aFloat -> "D.AnnotationValue.FloatValue";
                                 case JavaPrimitiveDouble aDouble -> "D.AnnotationValue.DoubleValue";
                                 case JavaEnum anEnum -> "D.AnnotationValue.EnumValue";
                                 case JavaAnnotation annotation -> "D.AnnotationValue.AnnotationUsageValue";
                                 case JavaArray array -> "D.AnnotationValue.Values";
                                 default -> throw new IllegalStateException();
                              });
      if (!(returnType instanceof JavaArray array))
      {
         return genericStep;
      }
      return genericStep.genericUsage(createValueAccessorType(array.getComponentType()));
   }
}