package com.derivandi.type;

import com.derivandi.api.model.JavaClass;
import com.derivandi.api.model.JavaDeclared;
import com.derivandi.api.model.JavaEnum;
import com.derivandi.api.model.JavaInterface;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.*;

class EnumTest
{
   @Test
   void isSubtypeOf()
   {
      processorTest().process(context ->
                              {
                                 JavaEnum retentionPolicy = context.getEnumOrThrow("java.lang.annotation.RetentionPolicy");
                                 JavaClass object = context.getClassOrThrow("java.lang.Object");
                                 JavaClass number = context.getClassOrThrow("java.lang.Number");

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
                                 JavaClass cEnum = context.getClassOrThrow("java.lang.Enum");
                                 JavaInterface consumer = context.getInterfaceOrThrow("java.util.function.Consumer");
                                 JavaInterface supplier = context.getInterfaceOrThrow("java.util.function.Supplier");

                                 JavaEnum noParent = context.getEnumOrThrow("EnumNoParent");
                                 assertEquals(List.of(cEnum), noParent.getDirectSuperTypes());

                                 JavaEnum multiParent = context.getEnumOrThrow("EnumMultiParent");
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
                                 JavaClass object = context.getClassOrThrow("java.lang.Object");
                                 JavaInterface constable = context.getInterfaceOrThrow("java.lang.constant.Constable");
                                 JavaInterface comparable = context.getInterfaceOrThrow("java.lang.Comparable");
                                 JavaInterface serializable = context.getInterfaceOrThrow("java.io.Serializable");
                                 JavaClass cEnum = context.getClassOrThrow("java.lang.Enum");
                                 JavaInterface consumer = context.getInterfaceOrThrow("java.util.function.Consumer");
                                 JavaInterface supplier = context.getInterfaceOrThrow("java.util.function.Supplier");

                                 JavaEnum noParent = context.getEnumOrThrow("EnumNoParent");
                                 assertEquals(Set.of(object, constable, comparable, serializable, cEnum), noParent.getSuperTypes());

                                 JavaEnum multiParent = context.getEnumOrThrow("EnumMultiParent");
                                 assertEquals(Set.of(object, constable, comparable, serializable, cEnum, consumer, supplier),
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
                                 JavaDeclared inner = context.getDeclaredOrThrow("Outer.Inner");
                                 JavaDeclared outer = inner.getSurrounding().orElseThrow();
                                 assertEquals(context.getDeclaredOrThrow("Outer"), outer);
                              })
                     .run();
   }
}
