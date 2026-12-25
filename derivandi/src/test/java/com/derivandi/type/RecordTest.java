package com.derivandi.type;

import com.derivandi.api.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static com.derivandi.api.dsl.RenderingContext.createRenderingContext;
import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.*;

class RecordTest
{
   @Test
   void withGenericsJavadocSnippet()
   {
      //@start region="JavaRecord.withGenerics.source"
      String source = """
                      record Box<T>(T value) {}
                      """;
      //@end

      processorTest().withCodeToCompile("Box.java", source)
                     .process(context ->
                              {
                                 //@start region="JavaRecord.withGenerics"
                                 JavaRecord box = context.getRecord("Box").orElseThrow();
                                 JavaClass string = context.getClass("java.lang.String").orElseThrow();
                                 JavaRecord boxOfString = box.withGenerics(string);

                                 assertEquals(List.of(string), boxOfString.getGenericUsages());
                                 //@end
                              })
                     .run();
   }

   @Test
   void erasureJavadocSnippet()
   {
      //@start region="JavaRecord.erasure.source"
      String source = """
                      record Box<T>(T value) {}
                      """;
      //@end

      processorTest().withCodeToCompile("Box.java", source)
                     .process(context ->
                              {
                                 //@start region="JavaRecord.erasure"
                                 JavaRecord box = context.getRecord("Box").orElseThrow();
                                 JavaClass string = context.getClass("java.lang.String").orElseThrow();
                                 JavaRecord boxOfString = box.withGenerics(string);

                                 assertEquals(box, boxOfString.erasure());
                                 //@end
                              })
                     .run();
   }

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
                                              () -> context.getRecord("InterpolateGenericsExample.DependentGeneric").orElseThrow()
                                                           .withGenerics(context.getClass("java.lang.String").orElseThrow()));

                                 assertThrows(IllegalArgumentException.class,
                                              () -> context.getRecord("SimpleRecord").orElseThrow()
                                                           .withGenerics(context.getInterface("java.io.Serializable").orElseThrow()));

                                 assertEquals(List.of(context.getClass("java.lang.String").orElseThrow()),
                                              context.getRecord("InterpolateGenericsExample.IndependentGeneric").orElseThrow()
                                                     .withGenerics(context.getClass("java.lang.String").orElseThrow())
                                                     .getGenericUsages());

                                 assertEquals(List.of(context.getClass("java.lang.String").orElseThrow(),
                                                      context.getClass("java.lang.Number").orElseThrow()),
                                              context.getRecord("InterpolateGenericsExample.DependentGeneric").orElseThrow()
                                                     .withGenerics(context.getClass("java.lang.String").orElseThrow(),
                                                                   context.getClass("java.lang.Number").orElseThrow())
                                                     .getGenericUsages());
                              })
                     .run();
   }

   @Test
   void erasure()
   {
      processorTest().withCodeToCompile("GenericRecord.java", """
                                                              record GenericRecord<T>(T value) {}
                                                              class GenericRecordUsage {
                                                                 GenericRecord<String> value;
                                                              }
                                                              """)
                     .process(context ->
                              {
                                 JavaRecord erased = context.getRecord("GenericRecord").orElseThrow();
                                 JavaRecord genericRecord = (JavaRecord) context.getClass("GenericRecordUsage")
                                                                                .orElseThrow()
                                                                                .getField("value")
                                                                                .orElseThrow()
                                                                                .getType();

                                 assertEquals(erased, genericRecord.erasure());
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
                                 JavaRecord declared = context.getRecord("InterpolateGenericsExample").orElseThrow()
                                                              .withGenerics(context.getClass("java.lang.String").orElseThrow(),
                                                                           context.getConstants().getUnboundWildcard());

                                 JavaRecord capture = declared.capture();
                                 JavaType interpolated = Optional.of(((JavaGeneric) capture.getGenericUsages().get(1)))
                                                                 .map(JavaGeneric::getBound)
                                                                 .map(JavaInterface.class::cast)
                                                                 .map(JavaInterface::getGenericUsages)
                                                                 .map(types -> types.get(0))
                                                                 .orElseThrow();
                                 assertEquals(context.getClass("java.lang.String").orElseThrow(), interpolated);

                                 JavaRecord independentExample = context.getRecord("InterpolateGenericsExample.IndependentGeneric").orElseThrow()
                                                                        .withGenerics(context.getConstants().getUnboundWildcard());

                                 JavaRecord independentCapture = independentExample.capture();
                                 JavaType interpolatedIndependent = Optional.of(((JavaGeneric) independentCapture.getGenericUsages().get(0)))
                                                                            .map(JavaGeneric::getBound)
                                                                            .orElseThrow();
                                 assertEquals(context.getClass("java.lang.Object").orElseThrow(), interpolatedIndependent);

                                 JavaRecord dependentExample = context.getRecord("InterpolateGenericsExample.DependentGeneric").orElseThrow()
                                                                      .withGenerics(context.getConstants().getUnboundWildcard(),
                                                                                   context.getClass("java.lang.String").orElseThrow());

                                 JavaRecord dependentCapture = dependentExample.capture();
                                 JavaType interpolatedDependent = Optional.of(((JavaGeneric) dependentCapture.getGenericUsages().get(0)))
                                                                          .map(JavaGeneric::getBound)
                                                                          .orElseThrow();
                                 assertEquals(context.getClass("java.lang.String").orElseThrow(), interpolatedDependent);
                              })
                     .run();
   }

   @Test
   void getRecordComponent()
   {
      processorTest().withCodeToCompile("RecordExample.java", "public record RecordExample(Long id) implements java.io.Serializable{}")
                     .process(context ->
                              {
                                 JavaRecord example = context.getRecord("RecordExample").orElseThrow();
                                 JavaClass cLong = context.getClass("java.lang.Long").orElseThrow();

                                 JavaRecordComponent id = example.getRecordComponent("id").orElseThrow();
                                 assertEquals("id", id.getName());
                                 assertEquals(cLong, id.getType());

                                 assertTrue(example.getRecordComponent("asdf").isEmpty());
                              })
                     .run();
   }

   @Test
   void getDirectInterfaces()
   {
      processorTest().withCodeToCompile("RecordExample.java", "public record RecordExample(Long id) implements java.io.Serializable{}")
                     .process(context ->
                              {
                                 JavaRecord example = context.getRecord("RecordExample").orElseThrow();
                                 JavaInterface serializable = context.getInterface("java.io.Serializable").orElseThrow();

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
                                 JavaRecord example = context.getRecord("RecordExample").orElseThrow();
                                 JavaClass cRecord = context.getClass("java.lang.Record").orElseThrow();
                                 JavaClass number = context.getClass("java.lang.Number").orElseThrow();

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
                                 JavaClass cRecord = context.getClass("java.lang.Record").orElseThrow();
                                 JavaInterface consumer = context.getInterface("java.util.function.Consumer").orElseThrow();
                                 JavaInterface supplier = context.getInterface("java.util.function.Supplier").orElseThrow();

                                 JavaRecord noParent = context.getRecord("RecordNoParent").orElseThrow();
                                 assertEquals(List.of(cRecord), noParent.getDirectSuperTypes());

                                 JavaRecord multiParent = context.getRecord("RecordMultiParent").orElseThrow();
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
                                 JavaClass object = context.getClass("java.lang.Object").orElseThrow();
                                 JavaClass cRecord = context.getClass("java.lang.Record").orElseThrow();
                                 JavaInterface consumer = context.getInterface("java.util.function.Consumer").orElseThrow();
                                 JavaInterface supplier = context.getInterface("java.util.function.Supplier").orElseThrow();

                                 JavaRecord noParent = context.getRecord("RecordNoParent").orElseThrow();

                                 assertEquals(List.of(cRecord, object), noParent.getSuperTypes());

                                 JavaRecord multiParent = context.getRecord("RecordMultiParent").orElseThrow();
                                 assertEquals(List.of(cRecord, consumer, supplier, object), multiParent.getSuperTypes());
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
                                 JavaDeclared inner = context.getDeclared("Outer.Inner").orElseThrow();
                                 JavaDeclared outer = inner.getSurrounding().orElseThrow();
                                 assertEquals(context.getDeclared("Outer").orElseThrow(), outer);
                              })
                     .run();
   }

   @Test
   void renderNestedRecordTypeWithParameterizedEnclosingType()
   {
      processorTest().withCodeToCompile("NestedRecordTypes.java", """
                                                                   class Outer<T> {
                                                                      record Inner<U>(U value) {}
                                                                      record PlainInner() {}
                                                                   }
                                                                   class Container {
                                                                      Outer.Inner<Integer> value;
                                                                      Outer.PlainInner plainValue;
                                                                   }
                                                                   """)
                     .process(context ->
                              {
                                 JavaType type = context.getClass("Container")
                                                        .orElseThrow()
                                                        .getField("value")
                                                        .orElseThrow()
                                                        .getType();

                                 assertEquals("Outer.Inner<Integer>", type.renderType(createRenderingContext()));

                                 JavaType plainType = context.getClass("Container")
                                                              .orElseThrow()
                                                              .getField("plainValue")
                                                              .orElseThrow()
                                                              .getType();

                                 assertEquals("Outer.PlainInner", plainType.renderType(createRenderingContext()));
                              })
                     .run();
   }
}
