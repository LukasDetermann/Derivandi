package com.derivandi.type;

import com.derivandi.api.model.*;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static com.derivandi.api.model.JavaNestingKind.INNER;
import static com.derivandi.api.model.JavaNestingKind.OUTER;
import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DeclaredTest
{
   @Test
   void getFormalGenerics()
   {
      processorTest().process(context ->
                              {
                                 JavaInterface comparable = context.getInterfaceOrThrow("java.lang.Comparable");
                                 JavaGeneric generics = comparable.getGenericDeclarations().get(0);
                                 assertEquals("T", generics.getName());
                              })
                     .run();
   }

   @Test
   void getNesting()
   {
      processorTest().withCodeToCompile("NestingExample.java", "public class NestingExample {private class Inner{}}")
                     .process(context ->
                              {
                                 JavaClass outer = context.getClassOrThrow("NestingExample");
                                 assertEquals(OUTER, outer.getNesting());

                                 JavaClass inner = context.getClassOrThrow("NestingExample.Inner");
                                 assertEquals(INNER, inner.getNesting());
                              })
                     .run();
   }

   @Test
   void getFieldOrThrow()
   {
      processorTest().process(context ->
                              {
                                 JavaClass math = context.getClassOrThrow("java.lang.Math");
                                 JavaField e = math.getFieldOrThrow("E");
                                 assertEquals(2.7182818284590452354D, e.getConstantValueOrThrow());
                              })
                     .run();
   }

   @Test
   void getFields()
   {
      processorTest().withCodeToCompile("MyClass.java", "class MyClass{int a,b; private static final long C = 5;}")
                     .process(context ->
                              {
                                 JavaClass myClass = context.getClassOrThrow("MyClass");
                                 List<String> fields = myClass.getFields()
                                                              .stream()
                                                              .map(JavaNameable::getName)
                                                              .toList();
                                 assertEquals(Arrays.asList("a", "b", "C"), fields);
                              })
                     .run();
   }

   @Test
   void getMethods()
   {
      processorTest().withCodeToCompile("MyClass.java",
                                        "class MyClass{int fooMethod(){return 0;}@Override public String toString() {return \"\";}}")
                     .process(context ->
                              {
                                 JavaClass myClass = context.getClassOrThrow("MyClass");
                                 String methods = myClass.getMethods()
                                                         .stream()
                                                         .map(JavaNameable::getName)
                                                         .collect(Collectors.joining(", "));
                                 assertEquals("fooMethod, toString", methods);
                              })
                     .run();
   }

   @Test
   void getConstructors()
   {
      processorTest().withCodeToCompile("Test.java", "class Test{}")
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClassOrThrow("Test");
                                 assertEquals(1, cClass.getConstructors().size());
                              })
                     .run();
   }

   @Test
   void getPackage()
   {
      processorTest().process(context ->
                              {
                                 JavaClass object = context.getClassOrThrow("java.lang.Object");
                                 JavaPackage cPackage = object.getPackage();
                                 assertEquals("java.lang", cPackage.getQualifiedName());
                              })
                     .run();
   }

   @Test
   void getBinaryName()
   {
      processorTest().process(context ->
                              {
                                 JavaClass object = context.getClassOrThrow("java.lang.Object");
                                 assertEquals("java.lang.Object", object.getBinaryName());

                                 JavaClass randomNumberGeneratorHolder = context.getClassOrThrow("java.lang.Math.RandomNumberGeneratorHolder");
                                 assertEquals("java.lang.Math$RandomNumberGeneratorHolder", randomNumberGeneratorHolder.getBinaryName());
                              })
                     .run();
   }
}
