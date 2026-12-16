package com.derivandi.type;

import com.derivandi.api.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Set;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.*;

class RecordTest
{
   @Test
   void withGenerics()
   {
      processorTest().withCodeToCompile("InterpolateGenericsExample.java", """
                                                                           public record InterpolateGenericsExample<A extends Comparable<B>, B extends Comparable<A>> () {
                                                                              record IndependentGeneric<C> () {}
                                                                              record DependentGeneric<D extends E, E> () {}
                                                                           }
                                                                           """)
                     .withCodeToCompile("SimpleRecord.java", """
                                                             public record SimpleRecord () {}
                                                             """)
                     .process(context ->
                              {
                                 assertThrows(IllegalArgumentException.class,
                                              () -> context.getRecordOrThrow("InterpolateGenericsExample.DependentGeneric")
                                                           .withGenerics("java.lang.String"));

                                 assertThrows(IllegalArgumentException.class,
                                              () -> context.getRecordOrThrow("SimpleRecord")
                                                           .withGenerics("java.io.Serializable"));

                                 assertEquals(List.of(context.getClassOrThrow("java.lang.String")),
                                              context.getRecordOrThrow("InterpolateGenericsExample.IndependentGeneric")
                                                     .withGenerics("java.lang.String")
                                                     .getGenericUsages());

                                 assertEquals(List.of(context.getClassOrThrow("java.lang.String"),
                                                      context.getClassOrThrow("java.lang.Number")),
                                              context.getRecordOrThrow("InterpolateGenericsExample.DependentGeneric")
                                                     .withGenerics("java.lang.String",
                                                                   "java.lang.Number")
                                                     .getGenericUsages());
                              })
                     .run();
   }

   @Test
   void capture()
   {
      processorTest().withCodeToCompile("InterpolateGenericsExample.java", """
                                                                           public record InterpolateGenericsExample<A extends Comparable<B>, B extends Comparable<A>> () {
                                                                              record IndependentGeneric<C> () {}
                                                                              record DependentGeneric<D extends E, E> () {}
                                                                           }
                                                                           """)
                     .process(context ->
                              {
                                 JavaRecord declared = context.getRecordOrThrow("InterpolateGenericsExample")
                                                              .withGenerics(context.getClassOrThrow("java.lang.String"),
                                                                           context.getConstants().getUnboundWildcard());

                                 JavaRecord capture = declared.capture();
                                 JavaType interpolated = Optional.of(((JavaGeneric) capture.getGenericUsages().get(1)))
                                                                 .map(JavaGeneric::getBound)
                                                                 .map(JavaInterface.class::cast)
                                                                 .map(JavaInterface::getGenericUsages)
                                                                 .map(types -> types.get(0))
                                                                 .orElseThrow();
                                 assertEquals(context.getClassOrThrow("java.lang.String"), interpolated);

                                 JavaRecord independentExample = context.getRecordOrThrow("InterpolateGenericsExample.IndependentGeneric")
                                                                        .withGenerics(context.getConstants().getUnboundWildcard());

                                 JavaRecord independentCapture = independentExample.capture();
                                 JavaType interpolatedIndependent = Optional.of(((JavaGeneric) independentCapture.getGenericUsages().get(0)))
                                                                            .map(JavaGeneric::getBound)
                                                                            .orElseThrow();
                                 assertEquals(context.getClassOrThrow("java.lang.Object"), interpolatedIndependent);

                                 JavaRecord dependentExample = context.getRecordOrThrow("InterpolateGenericsExample.DependentGeneric")
                                                                      .withGenerics(context.getConstants().getUnboundWildcard(),
                                                                                   context.getClassOrThrow("java.lang.String"));

                                 JavaRecord dependentCapture = dependentExample.capture();
                                 JavaType interpolatedDependent = Optional.of(((JavaGeneric) dependentCapture.getGenericUsages().get(0)))
                                                                          .map(JavaGeneric::getBound)
                                                                          .orElseThrow();
                                 assertEquals(context.getClassOrThrow("java.lang.String"), interpolatedDependent);
                              })
                     .run();
   }

   @Test
   void getRecordComponent()
   {
      processorTest().withCodeToCompile("RecordExample.java", "public record RecordExample(Long id) implements java.io.Serializable{}")
                     .process(context ->
                              {
                                 JavaRecord example = context.getRecordOrThrow("RecordExample");
                                 JavaClass cLong = context.getClassOrThrow("java.lang.Long");

                                 JavaRecordComponent id = example.getRecordComponentOrThrow("id");
                                 assertEquals("id", id.getName());
                                 assertEquals(cLong, id.getType());

                                 assertThrows(NoSuchElementException.class, () -> example.getRecordComponentOrThrow("asdf"));
                              })
                     .run();
   }

   @Test
   void getDirectInterfaces()
   {
      processorTest().withCodeToCompile("RecordExample.java", "public record RecordExample(Long id) implements java.io.Serializable{}")
                     .process(context ->
                              {
                                 JavaRecord example = context.getRecordOrThrow("RecordExample");
                                 JavaInterface serializable = context.getInterfaceOrThrow("java.io.Serializable");

                                 assertEquals(List.of(serializable), example.getDirectInterfaces());
                              })
                     .run();
   }

   @Test
   void isSubtypeOf()
   {
      processorTest().withCodeToCompile("RecordExample.java", "public record RecordExample(Long id) implements java.io.Serializable{}")
                     .process(context ->
                              {
                                 JavaRecord example = context.getRecordOrThrow("RecordExample");
                                 JavaClass cRecord = context.getClassOrThrow("java.lang.Record");
                                 JavaClass number = context.getClassOrThrow("java.lang.Number");

                                 assertTrue(example.isSubtypeOf(cRecord));
                                 assertTrue(example.isSubtypeOf(example));
                                 assertFalse(example.isSubtypeOf(number));
                              })
                     .run();
   }

   @Test
   void getDirectSuperTypes()
   {
      processorTest().withCodeToCompile("RecordNoParent.java", "record RecordNoParent() {}")
                     .withCodeToCompile("RecordMultiParent.java", """
                                                                  record RecordMultiParent() implements java.util.function.Consumer<RecordMultiParent>, java.util.function.Supplier<RecordMultiParent> {
                                                                        @Override
                                                                        public void accept(RecordMultiParent recordMultiParent) {}
                                                                  
                                                                        @Override
                                                                        public RecordMultiParent get() {return null;}
                                                                     }""")
                     .process(context ->
                              {
                                 JavaClass cRecord = context.getClassOrThrow("java.lang.Record");
                                 JavaInterface consumer = context.getInterfaceOrThrow("java.util.function.Consumer");
                                 JavaInterface supplier = context.getInterfaceOrThrow("java.util.function.Supplier");

                                 JavaRecord noParent = context.getRecordOrThrow("RecordNoParent");
                                 assertEquals(List.of(cRecord), noParent.getDirectSuperTypes());

                                 JavaRecord multiParent = context.getRecordOrThrow("RecordMultiParent");
                                 assertEquals(List.of(cRecord, consumer, supplier), multiParent.getDirectSuperTypes());
                              })
                     .run();
   }

   @Test
   void getSuperTypes()
   {
      processorTest().withCodeToCompile("RecordNoParent.java", "record RecordNoParent() {}")
                     .withCodeToCompile("RecordMultiParent.java", """
                                                                  record RecordMultiParent() implements java.util.function.Consumer<RecordMultiParent>, java.util.function.Supplier<RecordMultiParent> {
                                                                        @Override
                                                                        public void accept(RecordMultiParent recordMultiParent) {}
                                                                  
                                                                        @Override
                                                                        public RecordMultiParent get() {return null;}
                                                                     }""")
                     .process(context ->
                              {
                                 JavaClass object = context.getClassOrThrow("java.lang.Object");
                                 JavaClass cRecord = context.getClassOrThrow("java.lang.Record");
                                 JavaInterface consumer = context.getInterfaceOrThrow("java.util.function.Consumer");
                                 JavaInterface supplier = context.getInterfaceOrThrow("java.util.function.Supplier");

                                 JavaRecord noParent = context.getRecordOrThrow("RecordNoParent");

                                 assertEquals(Set.of(object, cRecord), noParent.getSuperTypes());

                                 JavaRecord multiParent = context.getRecordOrThrow("RecordMultiParent");
                                 assertEquals(Set.of(object, cRecord, consumer, supplier), multiParent.getSuperTypes());
                              })
                     .run();
   }

   @Test
   void getSurrounding()
   {
      processorTest().withCodeToCompile("Outer.java", """
                                                      public record Outer() {
                                                            record Inner() {}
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
