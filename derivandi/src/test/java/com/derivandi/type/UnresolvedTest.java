package com.derivandi.type;

import com.derivandi.api.dsl.JavaDsl;
import com.derivandi.api.model.JavaClass;
import com.derivandi.api.model.JavaField;
import com.derivandi.api.model.JavaUnresolved;
import com.derivandi.api.model.JavaVariableType;
import org.junit.jupiter.api.Test;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class UnresolvedTest
{
   @Test
   void missingClass()
   {
      processorTest().withCodeToCompile("HasMissingClass.java", "public class HasMissingClass {Missing field;}")
                     .process(context ->
                              {
                                 JavaClass hasMissingClass = context.getClass("HasMissingClass").orElseThrow();
                                 JavaField field = hasMissingClass.getFields().getFirst();
                                 JavaVariableType fieldType = field.getType();

                                 if (context.isFirstRound())
                                 {
                                    assertInstanceOf(JavaUnresolved.class, fieldType);
                                    JavaUnresolved unresolved = (JavaUnresolved) fieldType;
                                    assertEquals("Missing", unresolved.getName());

                                    context.writeAndCompileSourceFile(JavaDsl.class_().noPackage().name("Missing"));
                                 }
                                 else
                                 {
                                    assertInstanceOf(JavaClass.class, fieldType);
                                 }
                              })
                     .run();
   }
}
