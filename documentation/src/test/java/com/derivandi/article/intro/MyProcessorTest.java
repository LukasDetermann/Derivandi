package com.derivandi.article.intro;

import com.derivandi.api.model.JavaClass;
import org.junit.jupiter.api.Test;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MyProcessorTest
{
   @Test
   void logsDeprecatedTypes()
   {
      processorTest().withCodeToCompile("DeprecatedType.java", """
                                                               package org.example;

                                                               @Deprecated
                                                               class DeprecatedType {}
                                                               """)
                     .process(new MyProcessor())
                     .process(context ->
                              {
                                 if (context.isFirstRound())
                                 {
                                    String qualifiedName = context.getClassesAnnotatedWith(Deprecated.class.getName())
                                                                   .stream()
                                                                   .map(JavaClass::getQualifiedName)
                                                                   .findFirst()
                                                                   .orElseThrow();
                                    assertEquals("org.example.DeprecatedType", qualifiedName);
                                 }
                              })
                     .run();
   }
}