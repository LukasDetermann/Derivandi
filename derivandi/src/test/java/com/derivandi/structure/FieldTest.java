package com.derivandi.structure;

import com.derivandi.api.model.JavaClass;
import com.derivandi.api.model.JavaField;
import org.junit.jupiter.api.Test;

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
}
