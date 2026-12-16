package com.derivandi.structure;

import com.derivandi.api.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ResultTest
{
   @Test
   void getType()
   {
      processorTest().withCodeToCompile("ReturnExample.java", """
                                                              abstract class ReturnExample {
                                                                 public abstract Integer method();
                                                              }
                                                              """)
                     .process(context ->
                              {
                                 JavaClass integer = context.getClassOrThrow("java.lang.Integer");
                                 JavaClass returnExample = context.getClassOrThrow("ReturnExample");
                                 JavaMethod method = returnExample.getMethods().get(0);
                                 JavaResult cReturn = method.getResult();

                                 assertEquals(integer, cReturn.getType());
                              })
                     .run();
   }

   @Test
   void getAnnotationUsages()
   {
      processorTest().withCodeToCompile("MyAnnotation.java",
                                        "@java.lang.annotation.Target(java.lang.annotation.ElementType.TYPE_USE) @interface MyAnnotation{int value();}")
                     .withCodeToCompile("ReturnExample.java", """
                                                              abstract class ReturnExample {
                                                                 public abstract @MyAnnotation(2) Integer method();
                                                              }
                                                              """)
                     .process(context ->
                              {
                                 JavaClass returnExample = context.getClassOrThrow("ReturnExample");
                                 JavaMethod method = returnExample.getMethods().get(0);
                                 JavaResult cReturn = method.getResult();

                                 List<JavaAnnotationUsage> usages = cReturn.getAnnotationUsages();
                                 assertEquals(1, usages.size());
                                 JavaAnnotationValue annotationValue = usages.get(0).getValueOrThrow("value");
                                 assertEquals(2, annotationValue.getValue());
                              })
                     .run();
   }
}