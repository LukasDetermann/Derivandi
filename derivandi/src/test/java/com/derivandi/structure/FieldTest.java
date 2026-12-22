package com.derivandi.structure;

import com.derivandi.api.model.JavaClass;
import com.derivandi.api.model.JavaField;
import org.junit.jupiter.api.Test;

import static com.derivandi.api.dsl.RenderingContext.createRenderingContext;
import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FieldTest
{
   @Test
   void getSurrounding()
   {
      processorTest().withCodeToCompile("FieldExample.java", "public class FieldExample{public static final int ID = 2;}")
                     .process(context ->
                              {
                                 JavaClass example = context.getClass("FieldExample").orElseThrow();
                                 JavaField field = example.getField("ID").orElseThrow();
                                 assertEquals(example, field.getSurrounding());
                              })
                     .run();
   }

   @Test
   void isConstant()
   {
      processorTest().withCodeToCompile("FieldExample.java", "public class FieldExample{public static final int ID = 2;}")
                     .process(context ->
                              {
                                 JavaClass example = context.getClass("FieldExample").orElseThrow();
                                 JavaField field = example.getField("ID").orElseThrow();
                                 assertTrue(field.isConstant());
                              })
                     .run();
   }

   @Test
   void getConstantValue()
   {
      processorTest().withCodeToCompile("FieldExample.java", "public class FieldExample{public static final int ID = 2;}")
                     .process(context ->
                              {
                                 JavaClass example = context.getClass("FieldExample").orElseThrow();
                                 JavaField field = example.getField("ID").orElseThrow();
                                 assertEquals(2, field.getConstantValue().orElseThrow());
                              })
                     .run();
   }

   @Test
   void renderConstantValues()
   {
      processorTest().withCodeToCompile("FieldExample.java", """
                                                                     public class FieldExample {
                                                                        public static final String TEXT = "hello";
                                                                        public static final char QUOTE = '\\'';
                                                                        public static final long LARGE = 2147483648L;
                                                                        public static final float DECIMAL = 1.5F;
                                                                     }
                                                                     """)
                              .process(context ->
                                       {
                                          JavaClass example = context.getClass("FieldExample").orElseThrow();

                                          assertTrue(example.getField("TEXT").orElseThrow()
                                                            .renderDeclaration(createRenderingContext())
                                                            .contains("= \"hello\";"));
                                          assertTrue(example.getField("QUOTE").orElseThrow()
                                                            .renderDeclaration(createRenderingContext())
                                                            .contains("= '\\'';"));
                                          assertTrue(example.getField("LARGE").orElseThrow()
                                                            .renderDeclaration(createRenderingContext())
                                                            .contains("= 2147483648L;"));
                                          assertTrue(example.getField("DECIMAL").orElseThrow()
                                                            .renderDeclaration(createRenderingContext())
                                                            .contains("= 1.5F;"));
                                       })
                              .run();
   }

   @Test
   void fieldTypeRespectsGenericUsage()
   {
      processorTest().withCodeToCompile("GenericFieldUsage.java", """
                                                                  class GenericField<T> {
                                                                     T value;
                                                                  }
                                                                  class GenericFieldUsage {
                                                                     GenericField<String> field;
                                                                  }
                                                                  """)
                     .process(context ->
                              {
                                 JavaClass string = context.getClass("java.lang.String").orElseThrow();
                                 JavaClass genericField = (JavaClass) context.getClass("GenericFieldUsage")
                                                                             .orElseThrow()
                                                                             .getField("field")
                                                                             .orElseThrow()
                                                                             .getType();

                                 assertEquals(string, genericField.getField("value").orElseThrow().getType());
                              })
                     .run();
   }
}
