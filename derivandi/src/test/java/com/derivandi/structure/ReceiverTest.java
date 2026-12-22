package com.derivandi.structure;

import com.derivandi.api.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ReceiverTest
{
   @Test
   void getType()
   {
      processorTest().withCodeToCompile("ReceiverExample.java", """
                                                                public class ReceiverExample {
                                                                   public class Inner {
                                                                      public Inner(ReceiverExample ReceiverExample.this) {}
                                                                   }
                                                                }
                                                                """)
                     .process(context ->
                              {
                                 JavaClass outer = context.getClass("ReceiverExample").orElseThrow();
                                 JavaClass inner = context.getClass("ReceiverExample.Inner").orElseThrow();
                                 JavaConstructor cConstructor = inner.getConstructors().get(0);
                                 JavaReceiver cReceiver = cConstructor.getReceiver().orElseThrow();

                                 assertEquals(outer, cReceiver.getType());
                              })
                     .run();
   }

   @Test
   void getAnnotationUsages()
   {
      processorTest().withCodeToCompile("MyAnnotation.java",
                                        "@java.lang.annotation.Target(java.lang.annotation.ElementType.TYPE_USE) @interface MyAnnotation{int value();}")
                     .withCodeToCompile("ReceiverExample.java", """
                                                                public class ReceiverExample {
                                                                   public class Inner {
                                                                      public Inner(@MyAnnotation(2) ReceiverExample ReceiverExample.this) {}
                                                                   }
                                                                }
                                                                """)
                     .process(context ->
                              {
                                 JavaClass outer = context.getClass("ReceiverExample").orElseThrow();
                                 JavaClass inner = context.getClass("ReceiverExample.Inner").orElseThrow();
                                 JavaConstructor cConstructor = inner.getConstructors().get(0);
                                 JavaReceiver cReceiver = cConstructor.getReceiver().orElseThrow();

                                 assertEquals(outer, cReceiver.getType());

                                 List<JavaAnnotationUsage> usages = cReceiver.getAnnotationUsages();
                                 assertEquals(1, usages.size());
                                 JavaAnnotationValue<Object> annotationValue = usages.get(0).getValue("value").orElseThrow();
                                 assertEquals(2, annotationValue.getValue());
                              })
                     .run();
   }
}