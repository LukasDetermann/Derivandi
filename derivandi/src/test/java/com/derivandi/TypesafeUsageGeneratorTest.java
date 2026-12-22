package com.derivandi;

import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.dsl.class_.ClassRenderable;
import com.derivandi.api.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static com.derivandi.api.dsl.RenderingContext.createRenderingContext;
import static com.derivandi.api.test.ProcessorTest.processorTest;
import static com.derivandi.internal.TypesafeUsageGenerator.createTypeSafeUsage;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TypesafeUsageGeneratorTest
{
   @Test
   void generatesUsage()
   {
      processorTest().withCodeToCompile("MyOtherAnnotation.java",
                                        """
                                        public @interface MyOtherAnnotation {}""")
                     .withCodeToCompile("NestedEnumContainer.java",
                                        """
                                        public class NestedEnumContainer {
                                           public enum Mode { FAST, SLOW }
                                        }""")
                     .withCodeToCompile("MyAnnotation.java",
                                        """
                                        public @interface MyAnnotation {
                                           String string();
                                           boolean boolean_();
                                           byte byte_();
                                           short short_();
                                           int int_();
                                           long long_();
                                           char char_();
                                           float float_();
                                           double double_();
                                           Class<?> type();
                                           java.lang.annotation.RetentionPolicy enum_();
                                           NestedEnumContainer.Mode nestedEnum();
                                           MyOtherAnnotation annotation();
                                           String[] strings();
                                           boolean[] booleans();
                                           byte[] bytes();
                                           short[] shorts();
                                           int[] values();
                                           long[] longs();
                                           char[] chars();
                                           float[] floats();
                                           double[] doubles();
                                           Class<?>[] types();
                                           java.lang.annotation.RetentionPolicy[] enums();
                                           NestedEnumContainer.Mode[] nestedEnums();
                                           MyOtherAnnotation[] annotations();
                                        }""")
                     .process(context ->
                              {
                                 if (!context.isFirstRound())
                                 {
                                    return;
                                 }

                                 JavaAnnotation annotation = context.getAnnotation("MyAnnotation").orElseThrow();
                                 ClassRenderable usage = createTypeSafeUsage(annotation);
                                 String source = usage.renderDeclaration(createRenderingContext());

                                 List<String> expectedApiTypes = List.of(
                                       "implements %s".formatted(JavaAnnotationUsage.class.getSimpleName()),
                                       "%s<%s, %s<%s>> getValues()".formatted(Map.class.getSimpleName(),
                                                                              JavaMethod.class.getSimpleName(),
                                                                              JavaAnnotationValue.class.getSimpleName(),
                                                                              Object.class.getSimpleName()),
                                       methodSignature(JavaAnnotation.class, "getAnnotation"),
                                       methodSignature(JavaOrigin.class, "getOrigin"),
                                       "%s renderDeclaration(%s renderingContext)".formatted(String.class.getSimpleName(),
                                                                                              RenderingContext.class.getSimpleName()),
                                       methodSignature(String.class, "string"),
                                       methodSignature(boolean.class, "boolean_"),
                                       methodSignature(byte.class, "byte_"),
                                       methodSignature(short.class, "short_"),
                                       methodSignature(int.class, "int_"),
                                       methodSignature(long.class, "long_"),
                                       methodSignature(char.class, "char_"),
                                       methodSignature(float.class, "float_"),
                                       methodSignature(double.class, "double_"),
                                       methodSignature(JavaType.class, "type"),
                                       methodSignature(java.lang.annotation.RetentionPolicy.class, "enum_"),
                                       "NestedEnumContainer.Mode nestedEnum()",
                                       methodSignature(JavaAnnotationUsage.class, "annotation"),
                                       listSignature(String.class, "strings"),
                                       listSignature(Boolean.class, "booleans"),
                                       listSignature(Byte.class, "bytes"),
                                       listSignature(Short.class, "shorts"),
                                       listSignature(Integer.class, "values"),
                                       listSignature(Long.class, "longs"),
                                       listSignature(Character.class, "chars"),
                                       listSignature(Float.class, "floats"),
                                       listSignature(Double.class, "doubles"),
                                       listSignature(JavaType.class, "types"),
                                       listSignature(java.lang.annotation.RetentionPolicy.class, "enums"),
                                       "List<NestedEnumContainer.Mode> nestedEnums()",
                                       listSignature(JavaAnnotationUsage.class, "annotations"),
                                       valueSignature(JavaAnnotationValue.StringValue.class, "string"),
                                       valueSignature(JavaAnnotationValue.BooleanValue.class, "boolean_"),
                                       valueSignature(JavaAnnotationValue.ByteValue.class, "byte_"),
                                       valueSignature(JavaAnnotationValue.ShortValue.class, "short_"),
                                       valueSignature(JavaAnnotationValue.IntegerValue.class, "int_"),
                                       valueSignature(JavaAnnotationValue.LongValue.class, "long_"),
                                       valueSignature(JavaAnnotationValue.CharacterValue.class, "char_"),
                                       valueSignature(JavaAnnotationValue.FloatValue.class, "float_"),
                                       valueSignature(JavaAnnotationValue.DoubleValue.class, "double_"),
                                       valueSignature(JavaAnnotationValue.TypeValue.class, "type"),
                                       valueSignature(JavaAnnotationValue.EnumValue.class, "enum_"),
                                       valueSignature(JavaAnnotationValue.AnnotationUsageValue.class, "annotation"),
                                       valuesSignature(JavaAnnotationValue.StringValue.class, "strings"),
                                       valuesSignature(JavaAnnotationValue.BooleanValue.class, "booleans"),
                                       valuesSignature(JavaAnnotationValue.ByteValue.class, "bytes"),
                                       valuesSignature(JavaAnnotationValue.ShortValue.class, "shorts"),
                                       valuesSignature(JavaAnnotationValue.IntegerValue.class, "values"),
                                       valuesSignature(JavaAnnotationValue.LongValue.class, "longs"),
                                       valuesSignature(JavaAnnotationValue.CharacterValue.class, "chars"),
                                       valuesSignature(JavaAnnotationValue.FloatValue.class, "floats"),
                                       valuesSignature(JavaAnnotationValue.DoubleValue.class, "doubles"),
                                       valuesSignature(JavaAnnotationValue.TypeValue.class, "types"),
                                       valuesSignature(JavaAnnotationValue.EnumValue.class, "enums"),
                                       valuesSignature(JavaAnnotationValue.AnnotationUsageValue.class, "annotations"));

                                 expectedApiTypes.forEach(type -> assertTrue(source.contains(type), type));
                              })
                     .run();
   }

   private static String methodSignature(Class<?> returnType, String methodName)
   {
      return "%s %s()".formatted(returnType.getSimpleName(), methodName);
   }

   private static String listSignature(Class<?> elementType, String methodName)
   {
      return "%s<%s> %s()".formatted(List.class.getSimpleName(), elementType.getSimpleName(), methodName);
   }

   private static String valueSignature(Class<?> valueType, String methodName)
   {
      return "%s.%s %sValue()".formatted(JavaAnnotationValue.class.getSimpleName(), valueType.getSimpleName(), methodName);
   }

   private static String valuesSignature(Class<?> elementValueType, String methodName)
   {
      return "%s.%s<%s.%s> %sValue()".formatted(JavaAnnotationValue.class.getSimpleName(),
                                                JavaAnnotationValue.Values.class.getSimpleName(),
                                                JavaAnnotationValue.class.getSimpleName(),
                                                elementValueType.getSimpleName(),
                                                methodName);
   }
}
