package com.derivandi.type;

import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.model.JavaClass;
import com.derivandi.api.model.JavaGeneric;
import com.derivandi.api.model.JavaInterface;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.assertEquals;

class IntersectionTest
{
   @Test
   void testGetBounds()
   {
      processorTest().withCodeToCompile("IntersectionExample.java",
                                        "public class IntersectionExample<T extends java.util.Collection & java.io.Serializable>{}")
                     .process(context ->
                              {
                                 JavaInterface collection = context.getInterface("java.util.Collection").orElseThrow();
                                 JavaInterface serializable = context.getInterface("java.io.Serializable").orElseThrow();
                                 List<JavaInterface> expected = List.of(collection, serializable);

                                 JavaClass intersectionExample = context.getClass("IntersectionExample").orElseThrow();
                                 JavaGeneric generic = intersectionExample.getGenericDeclarations().get(0);

                                 assertEquals(expected, generic.getBounds());
                                 assertEquals("T extends java.util.Collection & java.io.Serializable",
                                              generic.renderDeclaration(RenderingContext.createRenderingContext()));
                              })
                     .run();
   }
}
