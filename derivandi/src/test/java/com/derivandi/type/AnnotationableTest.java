package com.derivandi.type;

import com.derivandi.api.model.JavaAnnotation;
import com.derivandi.api.model.JavaAnnotationUsage;
import com.derivandi.api.model.JavaDeclared;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.*;

class AnnotationableTest
{
   @Test
   void emptyAnnotations()
   {
      processorTest().withCodeToCompile("NotAnnotated.java", "class NotAnnotated{}")
                     .process(context ->
                              {
                                 JavaDeclared cDeclared = context.getDeclared("NotAnnotated").orElseThrow();
                                 assertTrue(cDeclared.getAnnotationUsages().isEmpty());
                                 assertTrue(cDeclared.getDirectAnnotationUsages().isEmpty());
                              })
                     .run();
   }

   @Test
   void inheritance()
   {
      processorTest().withCodeToCompile("InheritedAnnotation.java", "@java.lang.annotation.Inherited @interface InheritedAnnotation{}")
                     .withCodeToCompile("StandaloneAnnotation.java", "@interface StandaloneAnnotation{}")
                     .withCodeToCompile("Parent.java", "@InheritedAnnotation @StandaloneAnnotation class Parent{}")
                     .withCodeToCompile("Child.java", "class Child extends Parent{}")
                     .process(context ->
                              {
                                 JavaDeclared cDeclared = context.getDeclared("Child").orElseThrow();
                                 JavaAnnotation standaloneAnnotation = context.getAnnotation("StandaloneAnnotation").orElseThrow();
                                 JavaAnnotation inheritedAnnotation = context.getAnnotation("InheritedAnnotation").orElseThrow();

                                 //direct
                                 assertTrue(cDeclared.getDirectAnnotationUsages().isEmpty());
                                 assertFalse(cDeclared.isDirectlyAnnotatedWith(standaloneAnnotation));
                                 assertFalse(cDeclared.isDirectlyAnnotatedWith(inheritedAnnotation));

                                 assertTrue(cDeclared.getFirstDirectUsageOf(standaloneAnnotation).isEmpty());
                                 assertTrue(cDeclared.getDirectUsagesOf(inheritedAnnotation).isEmpty());

                                 //inherited
                                 List<JavaAnnotationUsage> usages = cDeclared.getAnnotationUsages();
                                 assertEquals(1, usages.size());
                                 JavaAnnotation cAnnotation = usages.get(0).getAnnotation();
                                 assertEquals("InheritedAnnotation", cAnnotation.getQualifiedName());
                                 assertFalse(cDeclared.isAnnotatedWith(standaloneAnnotation));
                                 assertTrue(cDeclared.isAnnotatedWith(inheritedAnnotation));

                                 assertTrue(cDeclared.getFirstUsageOf(standaloneAnnotation).isEmpty());
                                 assertTrue(cDeclared.getFirstUsageOf(inheritedAnnotation).isPresent());
                              })
                     .run();
   }
}
