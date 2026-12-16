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
}
