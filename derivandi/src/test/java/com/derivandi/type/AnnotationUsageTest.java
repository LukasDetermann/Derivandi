package com.derivandi.type;

import com.derivandi.api.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.*;

class AnnotationUsageTest
{
   @Test
   void annotationUsageJavadocSnippet()
   {
      //@start region="JavaAnnotationUsage.source"
      String source = """
                      @interface ExampleAnnotation {
                         String value();
                      }

                      @ExampleAnnotation("testValue")
                      class AnnotatedClass {}
                      """;
      //@end

      processorTest().withCodeToCompile("Example.java", source)
                     .process(context ->
                              {
                                 //@start region="JavaAnnotationUsage.example"
                                 JavaAnnotationUsage usage = context.getClass("AnnotatedClass")
                                                                    .orElseThrow()
                                                                    .getAnnotationUsages()
                                                                    .getFirst();
                                 assertEquals("testValue", usage.getStringValue("value").orElseThrow());
                                 //@end
                              })
                     .run();
   }

   @Test
   void annotationValueConversions()
   {
      processorTest().withCodeToCompile("AnnotationValueConversions.java", """
                                                                          import java.lang.annotation.ElementType;
                                                                          import java.lang.annotation.Retention;
                                                                          import java.lang.annotation.RetentionPolicy;

                                                                          @Retention(RetentionPolicy.RUNTIME)
                                                                          @interface InnerAnnotation {
                                                                             String value();
                                                                          }

                                                                          @Retention(RetentionPolicy.RUNTIME)
                                                                          @interface ValueAnnotation {
                                                                             String stringValue() default "text";
                                                                             boolean booleanValue() default true;
                                                                             byte byteValue() default 1;
                                                                             short shortValue() default 2;
                                                                             int intValue() default 3;
                                                                             long longValue() default 4L;
                                                                             char charValue() default 'a';
                                                                             float floatValue() default 5F;
                                                                             double doubleValue() default 6D;
                                                                             Class<?> typeValue() default String.class;
                                                                             ElementType enumValue() default ElementType.ANNOTATION_TYPE;
                                                                             InnerAnnotation annotationValue() default @InnerAnnotation("nested");
                                                                             String[] values() default {"first", "second"};
                                                                          }

                                                                          @ValueAnnotation
                                                                          public class AnnotationValueConversions {}
                                                                          """)
                     .process(context ->
                              {
                                 JavaClass valueClass = context.getClass("AnnotationValueConversions").orElseThrow();
                                 JavaAnnotationUsage usage = valueClass.getAnnotationUsages().get(0);

                                 assertEquals("text", usage.getValue("stringValue").orElseThrow().asString());
                                 assertTrue(usage.getValue("booleanValue").orElseThrow().asBoolean());
                                 assertEquals((byte) 1, usage.getValue("byteValue").orElseThrow().asByte());
                                 assertEquals((short) 2, usage.getValue("shortValue").orElseThrow().asShort());
                                 assertEquals(3, usage.getValue("intValue").orElseThrow().asInt());
                                 assertEquals(4L, usage.getValue("longValue").orElseThrow().asLong());
                                 assertEquals('a', usage.getValue("charValue").orElseThrow().asChar());
                                 assertEquals(5F, usage.getValue("floatValue").orElseThrow().asFloat());
                                 assertEquals(6D, usage.getValue("doubleValue").orElseThrow().asDouble());
                                 assertEquals(context.getClass("java.lang.String").orElseThrow(),
                                              usage.getValue("typeValue").orElseThrow().asType());
                                 assertEquals(context.getEnum("java.lang.annotation.ElementType")
                                                     .orElseThrow()
                                                     .getEnumConstant("ANNOTATION_TYPE")
                                                     .orElseThrow(),
                                              usage.getValue("enumValue").orElseThrow().asEnumConstant());
                                 assertEquals("nested",
                                              usage.getValue("annotationValue")
                                                   .orElseThrow()
                                                   .asAnnotationUsage()
                                                   .getValue("value")
                                                   .orElseThrow()
                                                   .asString());
                                 assertEquals(List.of("first", "second"),
                                              usage.getValue("values")
                                                   .orElseThrow()
                                                   .asValues()
                                                   .stream()
                                                   .map(JavaAnnotationValue::asString)
                                                   .toList());

                                 assertThrows(IllegalStateException.class,
                                              () -> usage.getValue("stringValue").orElseThrow().asValues());
                              })
                     .run();
   }

   @Test
   void stingValue()
   {
      processorTest().withCodeToCompile("AnnotationUsageAnnotation.java", """
                                                                          @java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
                                                                          public @interface AnnotationUsageAnnotation {
                                                                             String stingValue() default "string Value";
                                                                          }
                                                                          """)
                     .withCodeToCompile("AnnotationUsageExample.java", """
                                                                       @AnnotationUsageAnnotation
                                                                       public class AnnotationUsageExample {}
                                                                       """)
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("AnnotationUsageExample").orElseThrow();
                                 JavaAnnotationUsage defaultValues = cClass.getAnnotationUsages().get(0);

                                 assertEquals("string Value", defaultValues.getValue("stingValue").orElseThrow().getValue());
                              })
                     .run();
   }

   @Test
   void booleanValue()
   {
      processorTest().withCodeToCompile("AnnotationUsageAnnotation.java", """
                                                                          @java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
                                                                          public @interface AnnotationUsageAnnotation {
                                                                             boolean booleanValue() default false;
                                                                          }
                                                                          """)
                     .withCodeToCompile("AnnotationUsageExample.java", """
                                                                       @AnnotationUsageAnnotation
                                                                       public class AnnotationUsageExample {}
                                                                       """)
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("AnnotationUsageExample").orElseThrow();
                                 JavaAnnotationUsage defaultValues = cClass.getAnnotationUsages().get(0);

                                 assertEquals(false, defaultValues.getValue("booleanValue").orElseThrow().getValue());
                              })
                     .run();
   }

   @Test
   void byteValue()
   {
      processorTest().withCodeToCompile("AnnotationUsageAnnotation.java", """
                                                                          @java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
                                                                          public @interface AnnotationUsageAnnotation {
                                                                             byte byteValue() default 1;;
                                                                          }
                                                                          """)
                     .withCodeToCompile("AnnotationUsageExample.java", """
                                                                       @AnnotationUsageAnnotation
                                                                       public class AnnotationUsageExample {}
                                                                       """)
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("AnnotationUsageExample").orElseThrow();
                                 JavaAnnotationUsage defaultValues = cClass.getAnnotationUsages().get(0);

                                 assertEquals((byte) 1, defaultValues.getValue("byteValue").orElseThrow().getValue());
                              })
                     .run();
   }

   @Test
   void shortValue()
   {
      processorTest().withCodeToCompile("AnnotationUsageAnnotation.java", """
                                                                          @java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
                                                                          public @interface AnnotationUsageAnnotation {
                                                                             short shortValue() default 2;
                                                                          }
                                                                          """)
                     .withCodeToCompile("AnnotationUsageExample.java", """
                                                                       @AnnotationUsageAnnotation
                                                                       public class AnnotationUsageExample {}
                                                                       """)
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("AnnotationUsageExample").orElseThrow();
                                 JavaAnnotationUsage defaultValues = cClass.getAnnotationUsages().get(0);

                                 assertEquals((short) 2, defaultValues.getValue("shortValue").orElseThrow().getValue());
                              })
                     .run();
   }

   @Test
   void intValue()
   {
      processorTest().withCodeToCompile("AnnotationUsageAnnotation.java", """
                                                                          @java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
                                                                          public @interface AnnotationUsageAnnotation {
                                                                             int intValue() default 3;
                                                                          }
                                                                          """)
                     .withCodeToCompile("AnnotationUsageExample.java", """
                                                                       @AnnotationUsageAnnotation
                                                                       public class AnnotationUsageExample {}
                                                                       """)
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("AnnotationUsageExample").orElseThrow();
                                 JavaAnnotationUsage defaultValues = cClass.getAnnotationUsages().get(0);

                                 assertEquals(3, defaultValues.getValue("intValue").orElseThrow().getValue());
                              })
                     .run();
   }

   @Test
   void longValue()
   {
      processorTest().withCodeToCompile("AnnotationUsageAnnotation.java", """
                                                                          @java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
                                                                          public @interface AnnotationUsageAnnotation {
                                                                             long longValue() default 4L;
                                                                          }
                                                                          """)
                     .withCodeToCompile("AnnotationUsageExample.java", """
                                                                       @AnnotationUsageAnnotation
                                                                       public class AnnotationUsageExample {}
                                                                       """)
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("AnnotationUsageExample").orElseThrow();
                                 JavaAnnotationUsage defaultValues = cClass.getAnnotationUsages().get(0);

                                 assertEquals(4L, defaultValues.getValue("longValue").orElseThrow().getValue());
                              })
                     .run();
   }

   @Test
   void charValue()
   {
      processorTest().withCodeToCompile("AnnotationUsageAnnotation.java", """
                                                                          @java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
                                                                          public @interface AnnotationUsageAnnotation {
                                                                             char charValue() default 'a';
                                                                          }
                                                                          """)
                     .withCodeToCompile("AnnotationUsageExample.java", """
                                                                       @AnnotationUsageAnnotation
                                                                       public class AnnotationUsageExample {}
                                                                       """)
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("AnnotationUsageExample").orElseThrow();
                                 JavaAnnotationUsage defaultValues = cClass.getAnnotationUsages().get(0);

                                 assertEquals('a', defaultValues.getValue("charValue").orElseThrow().getValue());
                              })
                     .run();
   }

   @Test
   void floatValue()
   {
      processorTest().withCodeToCompile("AnnotationUsageAnnotation.java", """
                                                                          @java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
                                                                          public @interface AnnotationUsageAnnotation {
                                                                             float floatValue() default 5f;
                                                                          }
                                                                          """)
                     .withCodeToCompile("AnnotationUsageExample.java", """
                                                                       @AnnotationUsageAnnotation
                                                                       public class AnnotationUsageExample {}
                                                                       """)
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("AnnotationUsageExample").orElseThrow();
                                 JavaAnnotationUsage defaultValues = cClass.getAnnotationUsages().get(0);

                                 assertEquals(5f, defaultValues.getValue("floatValue").orElseThrow().getValue());
                              })
                     .run();
   }

   @Test
   void doubleValue()
   {
      processorTest().withCodeToCompile("AnnotationUsageAnnotation.java", """
                                                                          @java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
                                                                          public @interface AnnotationUsageAnnotation {
                                                                             double doubleValue() default 6D;
                                                                          }
                                                                          """)
                     .withCodeToCompile("AnnotationUsageExample.java", """
                                                                       @AnnotationUsageAnnotation
                                                                       public class AnnotationUsageExample {}
                                                                       """)
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("AnnotationUsageExample").orElseThrow();
                                 JavaAnnotationUsage defaultValues = cClass.getAnnotationUsages().get(0);

                                 assertEquals(6D, defaultValues.getValue("doubleValue").orElseThrow().getValue());
                              })
                     .run();
   }

   @Test
   void typeValue()
   {
      processorTest().withCodeToCompile("AnnotationUsageAnnotation.java", """
                                                                          @java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
                                                                          public @interface AnnotationUsageAnnotation {
                                                                             Class<String> typeValue() default String.class;
                                                                          }
                                                                          """)
                     .withCodeToCompile("AnnotationUsageExample.java", """
                                                                       @AnnotationUsageAnnotation
                                                                       public class AnnotationUsageExample {}
                                                                       """)
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("AnnotationUsageExample").orElseThrow();
                                 JavaAnnotationUsage defaultValues = cClass.getAnnotationUsages().get(0);

                                 assertEquals(context.getClass("java.lang.String").orElseThrow(),
                                              defaultValues.getValue("typeValue").orElseThrow().getValue());
                              })
                     .run();
   }

   @Test
   void enumValue()
   {
      processorTest().withCodeToCompile("AnnotationUsageAnnotation.java", """
                                                                          import java.lang.annotation.ElementType;
                                                                          
                                                                          @java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
                                                                          public @interface AnnotationUsageAnnotation {
                                                                             ElementType enumValue() default ElementType.ANNOTATION_TYPE;
                                                                          }
                                                                          """)
                     .withCodeToCompile("AnnotationUsageExample.java", """
                                                                       @AnnotationUsageAnnotation
                                                                       public class AnnotationUsageExample {}
                                                                       """)
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("AnnotationUsageExample").orElseThrow();
                                 JavaAnnotationUsage defaultValues = cClass.getAnnotationUsages().get(0);

                                 JavaEnum elementType = context.getEnum("java.lang.annotation.ElementType").orElseThrow();
                                 JavaEnumConstant annotationType = elementType.getEnumConstant("ANNOTATION_TYPE").orElseThrow();
                                 assertEquals(annotationType, defaultValues.getValue("enumValue").orElseThrow().getValue());
                              })
                     .run();
   }

   @Test
   void annotationUsageValue()
   {
      processorTest().withCodeToCompile("AnnotationUsageAnnotation.java", """
                                                                          import java.lang.annotation.Retention;
                                                                          import java.lang.annotation.RetentionPolicy;
                                                                          
                                                                          @java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
                                                                          public @interface AnnotationUsageAnnotation {
                                                                             Retention annotationUsageValue() default @Retention(RetentionPolicy.CLASS);
                                                                          }
                                                                          """)
                     .withCodeToCompile("AnnotationUsageExample.java", """
                                                                       @AnnotationUsageAnnotation
                                                                       public class AnnotationUsageExample {}
                                                                       """)
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("AnnotationUsageExample").orElseThrow();
                                 JavaAnnotationUsage defaultValues = cClass.getAnnotationUsages().get(0);

                                 JavaEnum retentionPolicy = context.getEnum("java.lang.annotation.RetentionPolicy").orElseThrow();
                                 JavaEnumConstant classPolicy = retentionPolicy.getEnumConstant("CLASS").orElseThrow();

                                 JavaAnnotationUsage
                                       defaultUsage = (JavaAnnotationUsage) defaultValues.getValue("annotationUsageValue").orElseThrow()
                                                                                         .getValue();
                                 JavaAnnotationValue<Object> defaultRetentionValue = defaultUsage.getValue("value").orElseThrow();
                                 assertEquals(classPolicy, defaultRetentionValue.getValue());
                              })
                     .run();
   }

   @Test
   void listOfValues()
   {
      processorTest().withCodeToCompile("AnnotationUsageAnnotation.java", """
                                                                          @java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
                                                                          public @interface AnnotationUsageAnnotation {
                                                                             char[] asListOfValues() default {'b', 'c'};
                                                                          }
                                                                          """)
                     .withCodeToCompile("AnnotationUsageExample.java", """
                                                                       @AnnotationUsageAnnotation
                                                                       public class AnnotationUsageExample {}
                                                                       """)
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("AnnotationUsageExample").orElseThrow();
                                 JavaAnnotationUsage defaultValues = cClass.getAnnotationUsages().get(0);

                                 //noinspection unchecked
                                 List<JavaAnnotationValue<Object>> values = (List<JavaAnnotationValue<Object>>) defaultValues.getValue("asListOfValues").orElseThrow()
                                                                                                             .getValue();
                                 List<Object> list = values.stream().map(JavaAnnotationValue::getValue).toList();
                              })
                     .run();
   }

   @Test
   void explicitArrayElementsAreNotDefaults()
   {
      processorTest().withCodeToCompile("AnnotationUsageAnnotation.java", """
                                                                                   @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
                                                                                   public @interface AnnotationUsageAnnotation {
                                                                                      String[] values() default {"default"};
                                                                                   }
                                                                                   """)
                              .withCodeToCompile("AnnotationUsageExample.java", """
                                                                                @AnnotationUsageAnnotation(values = {"explicit"})
                                                                                public class AnnotationUsageExample {}
                                                                                """)
                              .process(context ->
                                       {
                                          JavaAnnotationValue<Object> values = context.getClass("AnnotationUsageExample")
                                                                              .orElseThrow()
                                                                              .getAnnotationUsages()
                                                                              .getFirst()
                                                                              .getValue("values")
                                                                              .orElseThrow();

                                          assertTrue(values.isExplicit());
                                          JavaAnnotationValue<Object> explicitValue = values.asValues().getFirst();
                                          assertTrue(explicitValue.isExplicit());
                                          assertEquals("explicit", explicitValue.getExplicitValue().orElseThrow());
                                       })
                              .run();
   }

   @Test
   void isDefault()
   {
      processorTest().withCodeToCompile("AnnotationUsageAnnotation.java", """
                                                                          import java.lang.annotation.ElementType;
                                                                          import java.lang.annotation.Retention;
                                                                          import java.lang.annotation.RetentionPolicy;
                                                                          
                                                                          @java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
                                                                          public @interface AnnotationUsageAnnotation {
                                                                             String stingValue() default "string Value";
                                                                             boolean booleanValue() default false;
                                                                             byte byteValue() default 1;
                                                                             short shortValue() default 2;
                                                                             int intValue() default 3;
                                                                             long longValue() default 4L;
                                                                             char charValue() default 'a';
                                                                             float floatValue() default 5f;
                                                                             double doubleValue() default 6D;
                                                                             Class<String> typeValue() default String.class;
                                                                             ElementType enumValue() default ElementType.ANNOTATION_TYPE;
                                                                             Retention annotationUsageValue() default @Retention(RetentionPolicy.CLASS);
                                                                             char[] asListOfValues() default {'b', 'c'};
                                                                          }
                                                                          """)
                     .withCodeToCompile("AnnotationUsageExample.java", """
                                                                       @AnnotationUsageAnnotation
                                                                       public class AnnotationUsageExample {}
                                                                       """)
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("AnnotationUsageExample").orElseThrow();
                                 JavaAnnotationUsage defaultValues = cClass.getAnnotationUsages().get(0);

                                 assertTrue(defaultValues.getValues().values()
                                                         .stream()
                                                         .noneMatch(JavaAnnotationValue::isExplicit));
                              })
                     .run();
   }

   @Test
   void overwriteValue()
   {
      processorTest().withCodeToCompile("AnnotationUsageAnnotation.java", """
                                                                          @java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
                                                                          public @interface AnnotationUsageAnnotation {
                                                                             String stingValue() default "string Value";
                                                                          }
                                                                          """)
                     .withCodeToCompile("AnnotationUsageExample.java", """
                                                                       public class AnnotationUsageExample {
                                                                          @AnnotationUsageAnnotation(stingValue = "custom Value")
                                                                          private String testField;
                                                                       }
                                                                       """)
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("AnnotationUsageExample").orElseThrow();
                                 JavaField field = cClass.getField("testField").orElseThrow();
                                 JavaAnnotationUsage overwrittenStringValue = field.getAnnotationUsages().get(0);
                                 JavaAnnotationValue<Object> annotationValue = overwrittenStringValue.getValue("stingValue").orElseThrow();
                                 assertTrue(annotationValue.isExplicit());
                                 assertEquals("custom Value", annotationValue.getValue());
                              })
                     .run();
   }
}