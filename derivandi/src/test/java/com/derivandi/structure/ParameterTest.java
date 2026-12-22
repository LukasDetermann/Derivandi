package com.derivandi.structure;

import com.derivandi.api.model.JavaClass;
import com.derivandi.api.model.JavaConstructor;
import com.derivandi.api.model.JavaMethod;
import com.derivandi.api.model.JavaParameter;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.*;

class ParameterTest
{
   @Test
   void isSubtypeOf()
   {
      processorTest().withCodeToCompile("ParameterExample.java",
                                        """
                                        public class ParameterExample
                                        {
                                           public void foo(Long number, String[] names) { }
                                        }
                                        """)
                     .process(context ->
                              {
                                 JavaClass numberType = context.getClass("java.lang.Number").orElseThrow();
                                 JavaClass objectType = context.getClass("java.lang.Object").orElseThrow();

                                 JavaClass example = context.getClass("ParameterExample").orElseThrow();
                                 JavaMethod method = example.getMethods("foo").get(0);
                                 JavaParameter number = method.getParameter("number").orElseThrow();
                                 JavaParameter names = method.getParameter("names").orElseThrow();

                                 assertTrue(number.isSubtypeOf(numberType));
                                 assertTrue(names.isSubtypeOf(objectType.asArray()));
                              })
                     .run();
   }

   @Test
   void isAssignableFrom()
   {
      processorTest().withCodeToCompile("ParameterExample.java",
                                        """
                                        public class ParameterExample
                                        {
                                           public void foo(Long narrow, Number broad, int count) { }
                                        }
                                        """)
                     .process(context ->
                              {
                                 JavaClass numberType = context.getClass("java.lang.Number").orElseThrow();
                                 JavaClass longType = context.getClass("java.lang.Long").orElseThrow();

                                 JavaClass example = context.getClass("ParameterExample").orElseThrow();
                                 JavaMethod method = example.getMethods("foo").get(0);
                                 JavaParameter narrow = method.getParameter("narrow").orElseThrow();
                                 JavaParameter broad = method.getParameter("broad").orElseThrow();
                                 JavaParameter count = method.getParameter("count").orElseThrow();

                                 assertTrue(narrow.isAssignableFrom(numberType));
                                 assertFalse(broad.isAssignableFrom(longType));
                                 assertTrue(count.isAssignableFrom(numberType));
                              })
                     .run();
   }

   @Test
   void getSurrounding()
   {
      processorTest().withCodeToCompile("ParameterExample.java", """
                                                                 public class ParameterExample
                                                                 {
                                                                    public ParameterExample(String name) {}
                                                                 
                                                                    public void foo(Long foo) { }
                                                                 }
                                                                 """)
                     .process(context ->
                              {
                                 JavaClass example = context.getClass("ParameterExample").orElseThrow();
                                 JavaMethod method = example.getMethods("foo").get(0);
                                 JavaParameter foo = method.getParameter("foo").orElseThrow();
                                 assertEquals(method, foo.getSurrounding());

                                 JavaConstructor constructor = example.getConstructors().get(0);
                                 JavaParameter name = constructor.getParameters().get(0);
                                 assertEquals(constructor, name.getSurrounding());
                              })
                     .run();
   }

   @Test
   void isVarArgs()
   {
      processorTest().withCodeToCompile("VarArgsExample.java",
                                        """
                                        class VarArgsExample{
                                            VarArgsExample(String s, String... s1) {}
                                        }
                                        """)
                     .process(context ->
                              {
                                 JavaClass example = context.getClass("VarArgsExample").orElseThrow();
                                 JavaConstructor constructor = example.getConstructors().get(0);
                                 List<JavaParameter> parameters = constructor.getParameters();
                                 assertFalse(parameters.get(0).isVarArgs());
                                 assertTrue(parameters.get(1).isVarArgs());
                              })
                     .run();
   }

   @Test
   void parameterTypeRespectsGenericUsage()
   {
      processorTest().withCodeToCompile("GenericParameterUsage.java", """
                                                                      class GenericParameter<T> {
                                                                         void set(T value) {}
                                                                      }
                                                                      class GenericParameterUsage {
                                                                         GenericParameter<String> value;
                                                                      }
                                                                      """)
                     .process(context ->
                              {
                                 JavaClass string = context.getClass("java.lang.String").orElseThrow();
                                 JavaClass genericParameter = (JavaClass) context.getClass("GenericParameterUsage")
                                                                                  .orElseThrow()
                                                                                  .getField("value")
                                                                                  .orElseThrow()
                                                                                  .getType();
                                 JavaParameter parameter = genericParameter.getMethods("set")
                                                                            .getFirst()
                                                                            .getParameters()
                                                                            .getFirst();

                                 assertEquals(string, parameter.getType());
                              })
                     .run();
   }
}
