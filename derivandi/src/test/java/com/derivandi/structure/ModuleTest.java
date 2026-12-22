package com.derivandi.structure;

import com.derivandi.api.model.JavaModule;
import com.derivandi.api.model.JavaRequires;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Objects;

import static com.derivandi.api.dsl.RenderingContext.createRenderingContext;
import static com.derivandi.api.test.ProcessorTest.processorTest;
import static java.util.stream.Collectors.joining;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class ModuleTest
{
   @Test
   void getPackages()
   {
      processorTest().process(context ->
                              {
                                 JavaModule module = context.getModule("java.logging").orElseThrow();
                                 Assertions.assertEquals(context.getPackage("java.util.logging"), module.getPackages());
                              })
                     .run();
   }

   @Test
   void isOpen()
   {
      processorTest().process(context ->
                              {
                                 JavaModule module = context.getModule("java.logging").orElseThrow();
                                 assertFalse(module.isOpen());
                              })
                     .run();
   }

   @Test
   void isUnnamed()
   {
      processorTest().process(context ->
                              {
                                 JavaModule module = context.getModule("java.logging").orElseThrow();
                                 assertFalse(module.isUnnamed());
                              })
                     .run();
   }

   @Test
   void isAutomatic()
   {
      processorTest().process(context ->
                              {
                                 JavaModule module = context.getModule("java.logging").orElseThrow();
                                 assertFalse(module.isAutomatic());
                              })
                     .run();
   }

   @Test
   void getDirectives()
   {
      processorTest().process(context ->
                              {
                                 JavaModule module = context.getModule("java.logging").orElseThrow();
                                 assertEquals("Requires{static=false, transitive=false, dependency=java.base}, " +
                                              "Exports{package=java.util.logging, targetModules=[]}, " +
                                              "Provides{service=Class{qualifiedName='jdk.internal.logger.DefaultLoggerFinder'}, " +
                                              "implementations=[Class{qualifiedName='sun.util.logging.internal.LoggingProviderImpl'}]}",
                                              module.getDirectives()
                                                    .stream()
                                                    .map(Objects::toString)
                                                    .collect(joining(", ")));
                              })
                     .run();
   }

   @Test
   void renderRequiresStaticTransitive()
   {
      processorTest().withCodeToCompile("module-info.java",
                                        "module test.module { requires transitive static java.compiler; }")
                     .process(context ->
                              {
                                 JavaModule module = context.getModule("test.module").orElseThrow();
                                 String rendered = module.getDirectives()
                                                          .stream()
                                                          .filter(JavaRequires.class::isInstance)
                                                          .map(JavaRequires.class::cast)
                                                          .filter(requires -> requires.getDependency().getQualifiedName().equals("java.compiler"))
                                                          .findFirst()
                                                          .orElseThrow(() -> new AssertionError(module.getDirectives().toString()))
                                                          .renderDeclaration(createRenderingContext());

                                 assertEquals("requires transitive static java.compiler;", rendered);
                              })
                     .run();
   }
}
