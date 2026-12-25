package com.derivandi.article.intro;

import com.derivandi.api.dsl.JavaDsl;
import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.model.JavaBeanProperty;
import com.derivandi.api.model.JavaClass;
import com.derivandi.api.model.JavaMethod;
import com.derivandi.api.model.JavaParameter;
import com.derivandi.api.test.JavaSourceFile;
import org.junit.jupiter.api.Test;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ApiExamplesTest
{
   @Test
   void codeModelLookup()
   {
      processorTest().withCodeToCompile("Person.java", """
                                                         class Person {
                                                            public String getName() { return \"\"; }
                                                            public void setName(final String name) {}
                                                         }
                                                         """)
                     .process(context ->
                              {
                                 //tag::model-lookup[]
                                 JavaClass person = context.getClass("Person").orElseThrow();
                                 JavaBeanProperty property = person.getProperty("name").orElseThrow();
                                 JavaMethod setter = property.getSetter().orElseThrow();
                                 JavaParameter parameter = setter.getParameters().getFirst();
                                 System.out.println(parameter.isFinal());
                                 //end::model-lookup[]
                                 assertTrue(parameter.isFinal());
                              })
                     .run();
   }

   @Test
   void javaDslRendering()
   {
      //tag::java-dsl[]
      String source = JavaDsl.class_().package_("org.example")
                            .public_().name("MyClass")
                            .field(JavaDsl.field().private_().type("String").name("foo"))
                            .method(JavaDsl.method().public_().resultType("void").name("bar"))
                            .renderDeclaration(RenderingContext.createRenderingContext());
      //end::java-dsl[]

      assertTrue(source.contains("package org.example;"));
      assertTrue(source.contains("private String foo;"));
      assertTrue(source.contains("public void bar()"));
   }

   @Test
   void sourceGeneration()
   {
      processorTest().withCodeToCompile("Example.java", "class Example {}")
                     .process(context ->
                              {
                                 //tag::source-generation[]
                                 if (context.isFirstRound())
                                 {
                                    context.writeAndCompileSourceFile(JavaDsl.class_().package_("org.example")
                                                                              .public_().name("MyClass")
                                                                              .constructor(JavaDsl.constructor()
                                                                                                       .surroundingType()));
                                 }
                                 //end::source-generation[]
                              })
                     .withJavaSourceFileCallback(files ->
                                                {
                                                   JavaSourceFile generated = files.stream()
                                                                                   .filter(file -> file.getName()
                                                                                                       .equals("org.example.MyClass"))
                                                                                   .findFirst()
                                                                                   .orElseThrow();
                                                   assertTrue(generated.getContent().contains("package org.example;"));
                                                   assertTrue(generated.getContent().contains("public class MyClass"));
                                                })
                     .run();
   }

   @Test
   void logging()
   {
      assertThrows(RuntimeException.class, () -> processorTest().withCodeToCompile("Example.java", "class Example {}")
                                                                .process(context ->
                                                                         {
                                                                            //tag::logging[]
                                                                            JavaClass example = context.getClass("Example")
                                                                                                       .orElseThrow();
                                                                            context.logAndRaiseError("broken");
                                                                            context.logWarningAt(example,
                                                                                                 "let me warn you about Examples!");
                                                                            context.logInfo("i was here");
                                                                            //end::logging[]
                                                                         })
                                                                .run());
   }
}