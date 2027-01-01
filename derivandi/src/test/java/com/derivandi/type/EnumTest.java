package com.derivandi.type;

import com.derivandi.api.model.JavaClass;
import com.derivandi.api.model.JavaDeclared;
import com.derivandi.api.model.JavaEnum;
import com.derivandi.api.model.JavaInterface;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.derivandi.api.dsl.RenderingContext.createRenderingContext;
import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.*;

class EnumTest
{
   @Test
   void isSubtypeOf()
   {
      processorTest().process(context ->
                              {
                                 JavaEnum retentionPolicy = context.getEnum("java.lang.annotation.RetentionPolicy").orElseThrow();
                                 JavaClass object = context.getClass("java.lang.Object").orElseThrow();
                                 JavaClass number = context.getClass("java.lang.Number").orElseThrow();

                                 assertTrue(retentionPolicy.isSubtypeOf(object));
                                 assertTrue(retentionPolicy.isSubtypeOf(retentionPolicy));
                                 assertFalse(retentionPolicy.isSubtypeOf(number));
                              })
                     .run();
   }

   @Test
   void getDirectSuperTypes()
   {
      processorTest().withCodeToCompile("EnumNoParent.java", "enum EnumNoParent{}")
                     .withCodeToCompile("EnumMultiParent.java", """
                                                                enum EnumMultiParent implements java.util.function.Consumer<EnumMultiParent>, java.util.function.Supplier<EnumMultiParent> {
                                                                      ;
                                                                      @Override
                                                                      public void accept(EnumMultiParent enumMultiParent) {}
                                                                
                                                                      @Override
                                                                      public EnumMultiParent get() {return null;}
                                                                   }
                                                                """)
                     .process(context ->
                              {
                                 JavaClass cEnum = context.getClass("java.lang.Enum").orElseThrow();
                                 JavaInterface consumer = context.getInterface("java.util.function.Consumer").orElseThrow();
                                 JavaInterface supplier = context.getInterface("java.util.function.Supplier").orElseThrow();

                                 JavaEnum noParent = context.getEnum("EnumNoParent").orElseThrow();
                                 assertEquals(List.of(cEnum), noParent.getDirectSuperTypes());

                                 JavaEnum multiParent = context.getEnum("EnumMultiParent").orElseThrow();
                                 assertEquals(List.of(cEnum, consumer, supplier), multiParent.getDirectSuperTypes());
                              })
                     .run();
   }

   @Test
   void getSuperTypes()
   {
      processorTest().withCodeToCompile("EnumNoParent.java", "enum EnumNoParent{}")
                     .withCodeToCompile("EnumMultiParent.java", """
                                                                enum EnumMultiParent implements java.util.function.Consumer<EnumMultiParent>, java.util.function.Supplier<EnumMultiParent> {
                                                                      ;
                                                                      @Override
                                                                      public void accept(EnumMultiParent enumMultiParent) {}
                                                                
                                                                      @Override
                                                                      public EnumMultiParent get() {return null;}
                                                                   }
                                                                """)
                     .process(context ->
                              {
                                 JavaClass object = context.getClass("java.lang.Object").orElseThrow();
                                 JavaInterface constable = context.getInterface("java.lang.constant.Constable").orElseThrow();
                                 JavaInterface comparable = context.getInterface("java.lang.Comparable").orElseThrow();
                                 JavaInterface serializable = context.getInterface("java.io.Serializable").orElseThrow();
                                 JavaClass cEnum = context.getClass("java.lang.Enum").orElseThrow();
                                 JavaInterface consumer = context.getInterface("java.util.function.Consumer").orElseThrow();
                                 JavaInterface supplier = context.getInterface("java.util.function.Supplier").orElseThrow();

                                 JavaEnum noParent = context.getEnum("EnumNoParent").orElseThrow();
                                 assertEquals(List.of(cEnum, object, constable, comparable, serializable), noParent.getSuperTypes());

                                 JavaEnum multiParent = context.getEnum("EnumMultiParent").orElseThrow();
                                 assertEquals(List.of(cEnum, consumer, supplier, object, constable, comparable, serializable),
                                              multiParent.getSuperTypes());
                              })
                     .run();
   }

   @Test
   void getSurrounding()
   {
      processorTest().withCodeToCompile("Outer.java", """
                                                      public enum Outer {
                                                            UNUSED;
                                                            enum Inner {}
                                                        }
                                                      """)
                     .process(context ->
                              {
                                 JavaDeclared inner = context.getDeclared("Outer.Inner").orElseThrow();
                                 JavaDeclared outer = inner.getSurrounding().orElseThrow();
                                 assertEquals(context.getDeclared("Outer").orElseThrow(), outer);
                              })
                     .run();
   }

   @Test
   void renderMembersWithoutEnumConstants()
   {
      processorTest().withCodeToCompile("EmptyEnum.java", """
                                                          package org.example;

                                                          enum EmptyEnum {
                                                             ;
                                                             int value;
                                                          }
                                                          """)
                     .process(context ->
                              {
                                 JavaEnum emptyEnum = context.getEnum("org.example.EmptyEnum").orElseThrow();
                                 String rendered = emptyEnum.renderDeclaration(createRenderingContext());

                                 assertTrue(rendered.contains("enum EmptyEnum {\n   ;\n\n"));
                                 assertTrue(rendered.contains("int value;"));
                              })
                     .run();
   }
}
