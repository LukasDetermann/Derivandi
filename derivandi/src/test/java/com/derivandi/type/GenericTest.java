package com.derivandi.type;

import com.derivandi.api.model.JavaClass;
import com.derivandi.api.model.JavaErasable;
import com.derivandi.api.model.JavaGeneric;
import org.junit.jupiter.api.Test;

import static com.derivandi.api.dsl.RenderingContext.createRenderingContext;
import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GenericTest
{
   @Test
   void erasureJavadocSnippet()
   {
      //@start region="JavaErasable.erasure.source"
      String source = """
                      class Box<T> {}
                      """;
      //@end

      processorTest().withCodeToCompile("Box.java", source)
                     .process(context ->
                              {
                                 //@start region="JavaErasable.erasure"
                                 JavaClass box = context.getClass("Box").orElseThrow();
                                 JavaClass string = context.getClass("java.lang.String").orElseThrow();
                                 JavaErasable parameterizedBox = box.withGenerics(string);

                                 assertEquals(box, parameterizedBox.erasure());
                                 //@end
                              })
                     .run();
   }

   @Test
   void genericErasureJavadocSnippet()
   {
      //@start region="JavaGeneric.erasure.source"
      String source = """
                      class Bounded<T extends Number> {}
                      """;
      //@end

      processorTest().withCodeToCompile("Bounded.java", source)
                     .process(context ->
                              {
                                 //@start region="JavaGeneric.erasure"
                                 JavaClass number = context.getClass("java.lang.Number").orElseThrow();
                                 JavaGeneric generic = context.getClass("Bounded").orElseThrow().getGenericDeclarations().getFirst();

                                 assertEquals(number, generic.erasure());
                                 //@end
                              })
                     .run();
   }

   @Test
   void getExtends()
   {
      processorTest().withCodeToCompile("GenericsExample.java",
                                        "public class GenericsExample<T extends Number>{}")
                     .process(context ->
                              {
                                 JavaClass number = context.getClass("java.lang.Number").orElseThrow();
                                 JavaClass genericsExample = context.getClass("GenericsExample").orElseThrow();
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
                                 JavaClass genericsExample = context.getClass("GenericsExample").orElseThrow();
                                 JavaGeneric generic = (JavaGeneric) genericsExample.getGenericUsages().get(0);
                                 assertEquals(genericsExample, generic.getEnclosing());
                              })
                     .run();
   }

   @Test
   void declaredGenericHasNoSuperType()
   {
      processorTest().withCodeToCompile("GenericsExample.java", "public class GenericsExample<T>{}")
                              .process(context ->
                                       {
                                          JavaClass genericsExample = context.getClass("GenericsExample").orElseThrow();
                                          JavaGeneric generic = genericsExample.getGenericDeclarations().getFirst();

                                          assertTrue(generic.getSuper().isEmpty());
                                       })
                              .run();
   }

   @Test
   void erasureReturnsBoundType()
   {
      processorTest().withCodeToCompile("GenericsExample.java",
                                                 "public class GenericsExample<T extends Number>{}")
                              .process(context ->
                                       {
                                          JavaClass number = context.getClass("java.lang.Number").orElseThrow();
                                          JavaGeneric generic = context.getClass("GenericsExample")
                                                                       .orElseThrow()
                                                                       .getGenericDeclarations()
                                                                       .getFirst();

                                          assertEquals(number, generic.erasure());
                                       })
                              .run();
   }

   @Test
   void implicitObjectBoundIsNotRendered()
   {
      processorTest().withCodeToCompile("GenericsExample.java", "public class GenericsExample<T>{}")
                              .process(context ->
                                       {
                                          JavaGeneric generic = context.getClass("GenericsExample")
                                                                       .orElseThrow()
                                                                       .getGenericDeclarations()
                                                                       .getFirst();

                                          assertEquals("T", generic.renderDeclaration(createRenderingContext()));
                                       })
                              .run();
   }
}
