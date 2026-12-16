package com.derivandi.type;

import com.derivandi.api.model.*;
import org.junit.jupiter.api.Test;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.assertEquals;

class WildcardTest
{
   @Test
   void testGetExtends()
   {
      processorTest().withCodeToCompile("BoundsExample.java", """
                                                              public class BoundsExample {
                                                                 public static void extendsExample(java.util.List<? extends Number> numbers) {}
                                                              }
                                                              """)
                     .process(context ->
                              {
                                 JavaClass boundsExample = context.getClassOrThrow("BoundsExample");
                                 JavaMethod extendsExample = boundsExample.getMethods("extendsExample").get(0);
                                 JavaParameter parameter = extendsExample.getParameterOrThrow("numbers");
                                 JavaInterface parameterType = ((JavaInterface) parameter.getType());
                                 JavaWildcard wildcard = (JavaWildcard) parameterType.getGenericUsages().get(0);

                                 assertEquals(context.getClassOrThrow("java.lang.Number"), wildcard.getExtends().orElseThrow());
                              })
                     .run();
   }

   @Test
   void testGetSupper()
   {
      processorTest().withCodeToCompile("BoundsExample.java", """
                                                              public class BoundsExample {
                                                                 public static void superExample(java.util.List<? super Number> numbers) {}
                                                              }
                                                              """)
                     .process(context ->
                              {
                                 JavaClass boundsExample = context.getClassOrThrow("BoundsExample");
                                 JavaMethod extendsExample = boundsExample.getMethods("superExample").get(0);
                                 JavaParameter parameter = extendsExample.getParameterOrThrow("numbers");
                                 JavaInterface parameterType = ((JavaInterface) parameter.getType());
                                 JavaWildcard wildcard = (JavaWildcard) parameterType.getGenericUsages().get(0);

                                 assertEquals(context.getClassOrThrow("java.lang.Number"), wildcard.getSuper().orElseThrow());
                              })
                     .run();
   }
}
