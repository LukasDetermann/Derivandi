package com.derivandi.type;

import com.derivandi.api.model.JavaArray;
import com.derivandi.api.model.JavaClass;
import com.derivandi.api.model.JavaPrimitive;
import org.junit.jupiter.api.Test;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.*;


class PrimitiveTest
{
   @Test
   void asBoxed()
   {
      processorTest().process(context ->
                              {
                                 assertEquals(context.getClass("java.lang.Boolean").orElseThrow(),
                                              context.getConstants().getPrimitiveBoolean().asBoxed());
                                 assertEquals(context.getClass("java.lang.Byte").orElseThrow(),
                                              context.getConstants().getPrimitiveByte().asBoxed());
                                 assertEquals(context.getClass("java.lang.Short").orElseThrow(),
                                              context.getConstants().getPrimitiveShort().asBoxed());
                                 assertEquals(context.getClass("java.lang.Character").orElseThrow(),
                                              context.getConstants().getPrimitiveChar().asBoxed());
                                 assertEquals(context.getClass("java.lang.Integer").orElseThrow(),
                                              context.getConstants().getPrimitiveInt().asBoxed());
                                 assertEquals(context.getClass("java.lang.Long").orElseThrow(),
                                              context.getConstants().getPrimitiveLong().asBoxed());
                                 assertEquals(context.getClass("java.lang.Float").orElseThrow(),
                                              context.getConstants().getPrimitiveFloat().asBoxed());
                                 assertEquals(context.getClass("java.lang.Double").orElseThrow(),
                                              context.getConstants().getPrimitiveDouble().asBoxed());
                              })
                     .run();
   }

   @Test
   void asBoxedJavadocSnippet()
   {
      processorTest().process(context ->
                              {
                                 //@start region="JavaPrimitive.asBoxed"
                                 JavaPrimitive primitiveInt = context.getConstants().getPrimitiveInt();

                                 assertEquals(context.getClass("java.lang.Integer").orElseThrow(), primitiveInt.asBoxed());
                                 //@end
                              })
                     .run();
   }

   @Test
   void asArrayJavadocSnippet()
   {
      processorTest().process(context ->
                              {
                                 //@start region="JavaPrimitive.asArray"
                                 JavaPrimitive primitiveInt = context.getConstants().getPrimitiveInt();
                                 JavaArray intArray = primitiveInt.asArray();

                                 assertEquals(primitiveInt, intArray.getComponentType());
                                 //@end
                              })
                     .run();
   }

   @Test
   void testIsAssignableFrom()
   {
      processorTest().process(context ->
                              {
                                 JavaPrimitive primitiveInt = context.getConstants().getPrimitiveInt();

                                 JavaClass number = context.getClass("java.lang.Number").orElseThrow();
                                 JavaClass string = context.getClass("java.lang.String").orElseThrow();

                                 assertTrue(primitiveInt.isAssignableFrom(number));
                                 assertTrue(primitiveInt.isAssignableFrom(primitiveInt));
                                 assertFalse(primitiveInt.isAssignableFrom(string));
                              })
                     .run();
   }
}
