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
                                 JavaClass integer = context.getClass("java.lang.Integer").orElseThrow();
                                 JavaClass returnExample = context.getClass("ReturnExample").orElseThrow();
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
                                 JavaClass returnExample = context.getClass("ReturnExample").orElseThrow();
                                 JavaMethod method = returnExample.getMethods().get(0);
                                 JavaResult cReturn = method.getResult();

                                 List<JavaAnnotationUsage> usages = cReturn.getAnnotationUsages();
                                 assertEquals(1, usages.size());
                                 JavaAnnotationValue<Object> annotationValue = usages.get(0).getValue("value").orElseThrow();
                                 assertEquals(2, annotationValue.getValue());
                              })
                     .run();
   }
}