package com.derivandi.structure;

import com.derivandi.api.model.JavaClass;
import com.derivandi.api.model.JavaConstructor;
import com.derivandi.api.model.JavaField;
import com.derivandi.api.model.JavaParameter;
import org.junit.jupiter.api.Test;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.assertTrue;

abstract class VariableTest
{
   @Test
   void isSubtypeOf()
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
                                 JavaClass string = context.getClass("java.lang.String").orElseThrow();
                                 JavaClass example = context.getClass("ParameterExample").orElseThrow();
                                 JavaConstructor constructor = example.getConstructors().get(0);
                                 JavaParameter parameter = constructor.getParameters().get(0);
                                 assertTrue(parameter.isSubtypeOf(string));
                              })
                     .run();
   }

   @Test
   void isAssignableFrom()
   {
      processorTest().withCodeToCompile("FieldExample.java", "public class FieldExample{public static final int ID = 2;}")
                     .process(context ->
                              {
                                 JavaClass integer = context.getClass("java.lang.Integer").orElseThrow();
                                 JavaClass example = context.getClass("FieldExample").orElseThrow();
                                 JavaField field = example.getFields().get(0);
                                 assertTrue(field.isAssignableFrom(integer));
                              })
                     .run();
   }
}
