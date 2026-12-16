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
                                 JavaInterface comparable = context.getInterface("java.lang.Comparable").orElseThrow();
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
                                 JavaClass outer = context.getClass("NestingExample").orElseThrow();
                                 assertEquals(OUTER, outer.getNesting());

                                 JavaClass inner = context.getClass("NestingExample.Inner").orElseThrow();
                                 assertEquals(INNER, inner.getNesting());
                              })
                     .run();
   }

   @Test
   void getFieldOrThrow()
   {
      processorTest().process(context ->
                              {
                                 JavaClass math = context.getClass("java.lang.Math").orElseThrow();
                                 JavaField e = math.getField("E").orElseThrow();
                                 assertEquals(2.7182818284590452354D, e.getConstantValue().orElseThrow());
                              })
                     .run();
   }

   @Test
   void getFields()
   {
      processorTest().withCodeToCompile("MyClass.java", "class MyClass{int a,b; private static final long C = 5;}")
                     .process(context ->
                              {
                                 JavaClass myClass = context.getClass("MyClass").orElseThrow();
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
                                 JavaClass myClass = context.getClass("MyClass").orElseThrow();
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
                                 JavaClass cClass = context.getClass("Test").orElseThrow();
                                 assertEquals(1, cClass.getConstructors().size());
                              })
                     .run();
   }

   @Test
   void getPackage()
   {
      processorTest().process(context ->
                              {
                                 JavaClass object = context.getClass("java.lang.Object").orElseThrow();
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
                                 JavaClass object = context.getClass("java.lang.Object").orElseThrow();
                                 assertEquals("java.lang.Object", object.getBinaryName());

                                 JavaClass randomNumberGeneratorHolder = context.getClass("java.lang.Math.RandomNumberGeneratorHolder").orElseThrow();
                                 assertEquals("java.lang.Math$RandomNumberGeneratorHolder", randomNumberGeneratorHolder.getBinaryName());
                              })
                     .run();
   }
}
