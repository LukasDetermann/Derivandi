package com.derivandi.type;

import com.derivandi.api.model.*;
import org.junit.jupiter.api.Test;

import static com.derivandi.api.dsl.RenderingContext.createRenderingContext;
import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WildcardTest
{
   @Test
   void erasureJavadocSnippet()
   {
      //@start region="JavaWildcard.erasure.source"
      String source = """
                      class WildcardErasureExample {
                         java.util.List<? extends Number> values;
                      }
                      """;
      //@end

      processorTest().withCodeToCompile("WildcardErasureExample.java", source)
                     .process(context ->
                              {
                                 //@start region="JavaWildcard.erasure"
                                 JavaClass example = context.getClass("WildcardErasureExample").orElseThrow();
                                 JavaInterface list = (JavaInterface) example.getField("values").orElseThrow().getType();
                                 JavaWildcard wildcard = (JavaWildcard) list.getGenericUsages().getFirst();

                                 assertEquals(context.getClass("java.lang.Number").orElseThrow(), wildcard.erasure());
                                 //@end
                              })
                     .run();
   }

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

   @Test
   void renderParameterizedSuperBound()
   {
      processorTest().withCodeToCompile("BoundsExample.java", """
                                                                       public class BoundsExample {
                                                                          public java.util.List<? super java.util.List<String>> values;
                                                                       }
                                                                       """)
                              .process(context ->
                                       {
                                          JavaClass boundsExample = context.getClass("BoundsExample").orElseThrow();
                                          JavaInterface listType = (JavaInterface) boundsExample.getField("values").orElseThrow().getType();
                                          JavaWildcard wildcard = (JavaWildcard) listType.getGenericUsages().get(0);

                                          assertTrue(wildcard.renderType(createRenderingContext()).contains("String"));
                                       })
                              .run();
   }

   @Test
   void erasure()
   {
      processorTest().withCodeToCompile("BoundsExample.java", """
                                                                       public class BoundsExample {
                                                                          public java.util.List<? extends java.util.List<String>> values;
                                                                       }
                                                                       """)
                              .process(context ->
                                       {
                                          JavaClass boundsExample = context.getClass("BoundsExample").orElseThrow();
                                          JavaInterface listType = (JavaInterface) boundsExample.getField("values").orElseThrow().getType();
                                          JavaWildcard wildcard = (JavaWildcard) listType.getGenericUsages().get(0);
                                          JavaInterface erasedBound = context.getInterface("java.util.List").orElseThrow();

                                          assertEquals(erasedBound, wildcard.erasure());
                                       })
                              .run();
   }
}
