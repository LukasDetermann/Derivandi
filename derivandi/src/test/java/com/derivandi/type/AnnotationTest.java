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
                                 JavaAnnotation overwrite = context.getAnnotation("java.lang.Override").orElseThrow();
                                 JavaInterface annotation = context.getInterface("java.lang.annotation.Annotation").orElseThrow();
                                 JavaClass number = context.getClass("java.lang.Number").orElseThrow();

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
                                 List<JavaDeclared> expected = List.of(context.getClass("java.lang.Object").orElseThrow(),
                                                                       context.getInterface("java.lang.annotation.Annotation").orElseThrow());

                                 JavaAnnotation annotation = context.getAnnotation("DirektSuperTypeExample.AnnotationNoParent").orElseThrow();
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
                                 Set<JavaDeclared> expected = Set.of(context.getClass("java.lang.Object").orElseThrow(),
                                                                     context.getInterface("java.lang.annotation.Annotation").orElseThrow());

                                 JavaAnnotation annotation = context.getAnnotation("DirektSuperTypeExample.AnnotationNoParent").orElseThrow();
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
                                 JavaDeclared inner = context.getDeclared("Outer.Inner").orElseThrow();
                                 JavaDeclared outer = inner.getSurrounding().orElseThrow();
                                 assertEquals(context.getDeclared("Outer").orElseThrow(), outer);
                              })
                     .run();
   }
}
