package com.derivandi.structure;

import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static java.util.Collections.emptyList;
import static java.util.stream.Collectors.joining;
import static org.junit.jupiter.api.Assertions.*;

class MethodTest
{
   @Test
   void isSubSignatureOf()
   {
      processorTest().withCodeToCompile("SubSignature.java", """
                                                             import java.util.List;
                                                             
                                                             public abstract class SubSignature {
                                                                public abstract void first();
                                                                public abstract void second();
                                                                public abstract void third(String name, Long id);
                                                                public abstract void four(Long id, String name);
                                                                public abstract void five(Long id, String name2);
                                                                public abstract void six(List list);
                                                                public abstract void seven(List<String> strings);
                                                             }
                                                             """)
                     .process(context ->
                              {
                                 JavaClass example = context.getClass("SubSignature").orElseThrow();
                                 List<JavaMethod> methods = example.getMethods();
                                 JavaMethod first = methods.get(0);
                                 JavaMethod second = methods.get(1);
                                 JavaMethod third = methods.get(2);
                                 JavaMethod four = methods.get(3);
                                 JavaMethod five = methods.get(4);
                                 JavaMethod six = methods.get(5);
                                 JavaMethod seven = methods.get(6);

                                 assertTrue(first.sameParameterTypes(second));
                                 assertTrue(second.sameParameterTypes(first));
                                 assertFalse(third.sameParameterTypes(four));
                                 assertFalse(four.sameParameterTypes(third));
                                 assertTrue(four.sameParameterTypes(five));
                                 assertTrue(six.sameParameterTypes(seven));
                                 assertFalse(seven.sameParameterTypes(six));
                              })
                     .run();
   }

   @Test
   void overrides()
   {
      processorTest().withCodeToCompile("MethodExample.java", """
                                                              public class MethodExample {
                                                                 @Override
                                                                 public String toString()
                                                                 {
                                                                    return "MethodExample{}";
                                                                 }
                                                              }
                                                              """)
                     .process(context ->
                              {
                                 JavaClass example = context.getClass("MethodExample").orElseThrow();
                                 JavaClass superClass = example.getSuperClass().orElseThrow();
                                 JavaMethod method = example.getMethods("toString").get(0);
                                 JavaMethod superMethod = superClass.getMethods("toString").get(0);
                                 JavaMethod otherMethod = superClass.getMethods("clone").get(0);

                                 assertTrue(method.overrides(superMethod));
                                 assertFalse(method.overrides(otherMethod));
                              })
                     .run();
   }

   @Test
   void getParameters()
   {
      processorTest().withCodeToCompile("MethodExample.java", "public class MethodExample {private void varArgsMethod(String... args) {}}")
                     .process(context ->
                              {
                                 JavaClass example = context.getClass("MethodExample").orElseThrow();
                                 JavaMethod method = example.getMethods("varArgsMethod").get(0);
                                 String parameters = method.getParameters()
                                                           .stream()
                                                           .map(JavaNameable::getName)
                                                           .collect(joining());

                                 assertEquals("args", parameters);
                              })
                     .run();
   }

   @Test
   void parameterModifiersDoNotIncludePackagePrivate()
   {
      processorTest().withCodeToCompile("MethodExample.java", "public class MethodExample {private void method(String value) {}}")
                              .process(context ->
                                       {
                                          JavaParameter parameter = context.getClass("MethodExample")
                                                                           .orElseThrow()
                                                                           .getMethods("method")
                                                                           .getFirst()
                                                                           .getParameters()
                                                                           .getFirst();

                                          assertFalse(parameter.hasModifier(JavaModifier.PACKAGE_PRIVATE));
                                       })
                              .run();
   }

   @Test
   void getParameterTypes()
   {
      processorTest().withCodeToCompile("MethodExample.java", "public class MethodExample {private void varArgsMethod(String... args) {}}")
                     .process(context ->
                              {
                                 JavaClass string = context.getClass("java.lang.String").orElseThrow();
                                 JavaArray stringArray = string.asArray();
                                 JavaClass example = context.getClass("MethodExample").orElseThrow();
                                 JavaMethod method = example.getMethods("varArgsMethod").get(0);
                                 assertEquals(List.of(stringArray), method.getParameterTypes());
                              })
                     .run();
   }

   @Test
   void getResultType()
   {
      processorTest().process(context ->
                              {
                                 JavaClass string = context.getClass("java.lang.String").orElseThrow();
                                 JavaClass aLong = context.getClass("java.lang.Long").orElseThrow();
                                 JavaMethod toString = string.getMethods("toString").get(0);
                                 JavaType returnType = toString.getResultType();
                                 assertEquals(string, returnType);
                                 assertNotEquals(aLong, returnType);
                              })
                     .run();
   }

   @Test
   void getThrows()
   {
      processorTest().process(context ->
                              {
                                 JavaClass object = context.getClass("java.lang.Object").orElseThrow();
                                 JavaClass interruptedException = context.getClass("java.lang.InterruptedException").orElseThrow();
                                 JavaMethod toString = object.getMethods("toString").get(0);
                                 JavaMethod wait = object.getMethods("wait").get(0);

                                 assertEquals(emptyList(), toString.getThrows());
                                 assertEquals(List.of(interruptedException), wait.getThrows());
                              })
                     .run();
   }

   @Test
   void genericThrows()
   {
      processorTest().withCodeToCompile("GenericThrows.java", """
                                                             class GenericThrows<E extends Exception> {
                                                                GenericThrows() throws E {}
                                                                void run() throws E {}
                                                             }
                                                             """)
                     .process(context ->
                              {
                                 JavaClass genericThrows = context.getClass("GenericThrows").orElseThrow();
                                 JavaMethod method = genericThrows.getMethods("run").get(0);

                                 assertInstanceOf(JavaThrownType.class, method.getThrows().get(0));
                                 assertInstanceOf(JavaThrownType.class,
                                                  genericThrows.getConstructors().get(0).getThrows().get(0));
                                 assertTrue(genericThrows.renderDeclaration(RenderingContext.createRenderingContext())
                                                         .contains("throws E"));
                              })
                     .run();
   }

   @Test
   void isNotVarArgs()
   {
      processorTest().process(context ->
                              {
                                 JavaClass object = context.getClass("java.lang.Object").orElseThrow();
                                 JavaMethod toString = object.getMethods("toString").get(0);
                                 assertFalse(toString.isVarArgs());
                              })
                     .run();
   }

   @Test
   void isVarArgs()
   {
      processorTest().withCodeToCompile("MethodExample.java", "public class MethodExample {private void varArgsMethod(String... args) {}}")
                     .process(context ->
                              {
                                 JavaClass object = context.getClass("MethodExample").orElseThrow();
                                 JavaMethod method = object.getMethods("varArgsMethod").get(0);
                                 assertTrue(method.isVarArgs());
                              })
                     .run();
   }

   @Test
   void getSurrounding()
   {
      processorTest().withCodeToCompile("MethodExample.java", """
                                                              public class MethodExample {
                                                                 @Override
                                                                 public String toString()
                                                                 {
                                                                    return "MethodExample{}";
                                                                 }
                                                              }
                                                              """)
                     .process(context ->
                              {
                                 JavaClass example = context.getClass("MethodExample").orElseThrow();
                                 JavaMethod toString = example.getMethods("toString").get(0);
                                 assertEquals(example, toString.getSurrounding());
                              })
                     .run();
   }

   @Test
   void getReceiverType()
   {
      processorTest().withCodeToCompile("MethodExample.java", """
                                                              public class MethodExample {
                                                                 private void varArgsMethod(String... args) {}
                                                              
                                                                 private void receiver(MethodExample MethodExample.this) {}
                                                              
                                                                 @Override
                                                                 public String toString()
                                                                 {
                                                                    return "MethodExample{}";
                                                                 }
                                                              }
                                                              """)
                     .process(context ->
                              {
                                 JavaClass example = context.getClass("MethodExample").orElseThrow();
                                 JavaMethod toString = example.getMethods("toString").get(0);
                                 assertTrue(toString.getReceiverType().isEmpty());

                                 JavaMethod method = example.getMethods("receiver").get(0);
                                 assertEquals(example, method.getReceiverType().orElseThrow());
                              })
                     .run();
   }

   @Test
   void methodTypesRespectGenericUsage()
   {
      processorTest().withCodeToCompile("GenericMethodUsage.java", """
                                                                   class GenericMethod<T> {
                                                                      T get() { return null; }
                                                                      void set(T value) {}
                                                                   }
                                                                   class GenericMethodUsage {
                                                                      GenericMethod<String> value;
                                                                   }
                                                                   """)
                     .process(context ->
                              {
                                 JavaClass string = context.getClass("java.lang.String").orElseThrow();
                                 JavaClass genericMethod = (JavaClass) context.getClass("GenericMethodUsage")
                                                                              .orElseThrow()
                                                                              .getField("value")
                                                                              .orElseThrow()
                                                                              .getType();

                                 assertEquals(string, genericMethod.getMethods("get").getFirst().getResultType());
                                 assertEquals(List.of(string),
                                              genericMethod.getMethods("set").getFirst().getParameterTypes());
                              })
                     .run();
   }
}
