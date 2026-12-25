package com.derivandi.structure;

import com.derivandi.api.model.JavaClass;
import com.derivandi.api.model.JavaInterface;
import com.derivandi.api.model.JavaParameter;
import org.junit.jupiter.api.Test;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.assertTrue;

class VariableJavadocTest
{
   @Test
   void isSubtypeOfJavadocSnippet()
   {
      //@start region="JavaVariable.isSubtypeOf.source"
      String source = """
                      class VariableExample {
                         void accept(String value) {}
                      }
                      """;
      //@end

      processorTest().withCodeToCompile("VariableExample.java", source)
                     .process(context ->
                              {
                                 //@start region="JavaVariable.isSubtypeOf"
                                 JavaClass example = context.getClass("VariableExample").orElseThrow();
                                 JavaParameter value = example.getMethods("accept").getFirst().getParameters().getFirst();
                                 JavaInterface charSequence = context.getInterface("java.lang.CharSequence").orElseThrow();

                                 assertTrue(value.isSubtypeOf(charSequence));
                                 //@end
                              })
                     .run();
   }
}