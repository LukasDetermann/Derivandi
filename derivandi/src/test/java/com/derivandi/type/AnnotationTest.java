package com.derivandi.type;

import com.derivandi.api.model.JavaAnnotation;
import com.derivandi.api.model.JavaClass;
import com.derivandi.api.model.JavaDeclared;
import com.derivandi.api.model.JavaInterface;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.*;

class AnnotationTest
{
   @Test
   void isSubtypeOf()
   {
      processorTest().process(context ->
                              {
                                 JavaAnnotation overwrite = context.getAnnotationOrThrow("java.lang.Override");
                                 JavaInterface annotation = context.getInterfaceOrThrow("java.lang.annotation.Annotation");
                                 JavaClass number = context.getClassOrThrow("java.lang.Number");

                                 assertTrue(overwrite.isSubtypeOf(annotation));
                                 assertTrue(overwrite.isSubtypeOf(overwrite));
                                 assertFalse(overwrite.isSubtypeOf(number));
                              })
                     .run();
   }

   @Test
   void getDirectSuperTypes()
   {
      processorTest().withCodeToCompile("DirektSuperTypeExample.java", """
                                                                       public class DirektSuperTypeExample {
                                                                          @interface AnnotationNoParent {}
                                                                       }
                                                                       """)
                     .process(context ->
                              {
                                 List<JavaDeclared> expected = List.of(context.getClassOrThrow("java.lang.Object"),
                                                                       context.getInterfaceOrThrow("java.lang.annotation.Annotation"));

                                 JavaAnnotation annotation = context.getAnnotationOrThrow("DirektSuperTypeExample.AnnotationNoParent");
                                 assertEquals(expected, annotation.getDirectSuperTypes());
                              })
                     .run();
   }

   @Test
   void getSuperTypes()
   {
      processorTest().withCodeToCompile("DirektSuperTypeExample.java", """
                                                                       public class DirektSuperTypeExample {
                                                                          @interface AnnotationNoParent {}
                                                                       }
                                                                       """)
                     .process(context ->
                              {
                                 Set<JavaDeclared> expected = Set.of(context.getClassOrThrow("java.lang.Object"),
                                                                     context.getInterfaceOrThrow("java.lang.annotation.Annotation"));

                                 JavaAnnotation annotation = context.getAnnotationOrThrow("DirektSuperTypeExample.AnnotationNoParent");
                                 assertEquals(expected, annotation.getSuperTypes());
                              })
                     .run();
   }

   @Test
   void getSurrounding()
   {
      processorTest().withCodeToCompile("Outer.java", """
                                                      public @interface Outer {
                                                            @interface Inner {}
                                                        }
                                                      """)
                     .process(context ->
                              {
                                 JavaDeclared inner = context.getDeclaredOrThrow("Outer.Inner");
                                 JavaDeclared outer = inner.getSurrounding().orElseThrow();
                                 assertEquals(context.getDeclaredOrThrow("Outer"), outer);
                              })
                     .run();
   }
}
