package com.derivandi.type;

import com.derivandi.api.model.JavaClass;
import com.derivandi.api.model.JavaPrimitive;
import org.junit.jupiter.api.Test;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;


class PrimitiveTest
{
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
