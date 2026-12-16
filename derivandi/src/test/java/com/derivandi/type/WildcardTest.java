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
                                 JavaClass boundsExample = context.getClass("BoundsExample").orElseThrow();
                                 JavaMethod extendsExample = boundsExample.getMethods("extendsExample").get(0);
                                 JavaParameter parameter = extendsExample.getParameter("numbers").orElseThrow();
                                 JavaInterface parameterType = ((JavaInterface) parameter.getType());
                                 JavaWildcard wildcard = (JavaWildcard) parameterType.getGenericUsages().get(0);

                                 assertEquals(context.getClass("java.lang.Number").orElseThrow(), wildcard.getExtends().orElseThrow());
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
                                 JavaClass boundsExample = context.getClass("BoundsExample").orElseThrow();
                                 JavaMethod extendsExample = boundsExample.getMethods("superExample").get(0);
                                 JavaParameter parameter = extendsExample.getParameter("numbers").orElseThrow();
                                 JavaInterface parameterType = ((JavaInterface) parameter.getType());
                                 JavaWildcard wildcard = (JavaWildcard) parameterType.getGenericUsages().get(0);

                                 assertEquals(context.getClass("java.lang.Number").orElseThrow(), wildcard.getSuper().orElseThrow());
                              })
                     .run();
   }
}
