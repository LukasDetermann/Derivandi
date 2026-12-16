package com.derivandi.type;

import com.derivandi.api.model.JavaClass;
import com.derivandi.api.model.JavaGeneric;
import org.junit.jupiter.api.Test;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.assertEquals;

class GenericTest
{
   @Test
   void getExtends()
   {
      processorTest().withCodeToCompile("GenericsExample.java",
                                        "public class GenericsExample<T extends Number>{}")
                     .process(context ->
                              {
                                 JavaClass number = context.getClassOrThrow("java.lang.Number");
                                 JavaClass genericsExample = context.getClassOrThrow("GenericsExample");
                                 JavaGeneric generic = (JavaGeneric) genericsExample.getGenericUsages().get(0);
                                 assertEquals(number, generic.getBound());
                              })
                     .run();
   }

   @Test
   void getEnclosing()
   {
      processorTest().withCodeToCompile("GenericsExample.java",
                                        "public class GenericsExample<T extends Number>{}")
                     .process(context ->
                              {
                                 JavaClass genericsExample = context.getClassOrThrow("GenericsExample");
                                 JavaGeneric generic = (JavaGeneric) genericsExample.getGenericUsages().get(0);
                                 assertEquals(genericsExample, generic.getEnclosing());
                              })
                     .run();
   }
}
