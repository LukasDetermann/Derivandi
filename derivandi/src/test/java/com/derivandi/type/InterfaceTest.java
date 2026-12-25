package com.derivandi.type;

import com.derivandi.api.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

import static com.derivandi.api.dsl.RenderingContext.createRenderingContext;
import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.*;

class InterfaceTest
{
   @Test
   void withGenericsJavadocSnippet()
   {
      //@start region="JavaInterface.withGenerics.source"
      String source = """
                      interface Box<T> {}
                      """;
      //@end

      processorTest().withCodeToCompile("Box.java", source)
                     .process(context ->
                              {
                                 //@start region="JavaInterface.withGenerics"
                                 JavaInterface box = context.getInterface("Box").orElseThrow();
                                 JavaClass string = context.getClass("java.lang.String").orElseThrow();
                                 JavaInterface boxOfString = box.withGenerics(string);

                                 assertEquals(List.of(string), boxOfString.getGenericUsages());
                                 //@end
                              })
                     .run();
   }

   @Test
   void erasureJavadocSnippet()
   {
      //@start region="JavaInterface.erasure.source"
      String source = """
                      interface Box<T> {}
                      """;
      //@end

      processorTest().withCodeToCompile("Box.java", source)
                     .process(context ->
                              {
                                 //@start region="JavaInterface.erasure"
                                 JavaInterface box = context.getInterface("Box").orElseThrow();
                                 JavaClass string = context.getClass("java.lang.String").orElseThrow();
                                 JavaInterface boxOfString = box.withGenerics(string);

                                 assertEquals(box, boxOfString.erasure());
                                 //@end
                              })
                     .run();
   }

   @Test
   void erasure()
   {
      processorTest().withCodeToCompile("GenericInterface.java", """
                                                                interface GenericInterface<T> {}
                                                                class GenericInterfaceUsage {
                                                                   GenericInterface<String> value;
                                                                }
                                                                """)
                     .process(context ->
                              {
                                 JavaInterface erased = context.getInterface("GenericInterface").orElseThrow();
                                 JavaInterface parameterized = (JavaInterface) context.getClass("GenericInterfaceUsage")
                                                                                      .orElseThrow()
                                                                                      .getField("value")
                                                                                      .orElseThrow()
                                                                                      .getType();

                                 assertEquals(erased, parameterized.erasure());
                              })
                     .run();
   }

   @Test
   void withGenerics()
   {
      processorTest().withCodeToCompile("InterpolateGenericsExample.java", """
                                                                           public interface InterpolateGenericsExample<A extends Comparable<B>, B extends Comparable<A>> {
                                                                              interface IndependentGeneric<C> {}
                                                                              interface DependentGeneric<D extends E, E> {}
                                                                           }
                                                                           """)
                     .process(context ->
                              {
                                 assertThrows(IllegalArgumentException.class,
                                              () -> context.getInterface("InterpolateGenericsExample.DependentGeneric").orElseThrow()
                                                           .withGenerics(context.getClass("java.lang.String").orElseThrow()));

                                 assertThrows(IllegalArgumentException.class,
                                              () -> context.getInterface("java.io.Serializable")
                                                           .orElseThrow()
                                                           .withGenerics(context.getInterface("java.io.Serializable").orElseThrow()));

                                 assertEquals(List.of(context.getClass("java.lang.String").orElseThrow()),
                                              context.getInterface("InterpolateGenericsExample.IndependentGeneric").orElseThrow()
                                                     .withGenerics(context.getClass("java.lang.String").orElseThrow())
                                                     .getGenericUsages());

                                 assertEquals(List.of(context.getClass("java.lang.String").orElseThrow(),
                                                      context.getClass("java.lang.Number").orElseThrow()),
                                              context.getInterface("InterpolateGenericsExample.DependentGeneric").orElseThrow()
                                                     .withGenerics(context.getClass("java.lang.String").orElseThrow(),
                                                                   context.getClass("java.lang.Number").orElseThrow())
                                                     .getGenericUsages());
                              })
                     .run();
   }

   @Test
   void capture()
   {
      processorTest().withCodeToCompile("InterpolateGenericsExample.java", """
                                                                           public interface InterpolateGenericsExample<A extends Comparable<B>, B extends Comparable<A>> {
                                                                              interface IndependentGeneric<C> {}
                                                                              interface DependentGeneric<D extends E, E> {}
                                                                           }
                                                                           """)
                     .process(context ->
                              {
                                 JavaInterface declared = context.getInterface("InterpolateGenericsExample").orElseThrow()
                                                                 .withGenerics(context.getClass("java.lang.String").orElseThrow(),
                                                                               context.getConstants().getUnboundWildcard());

                                 JavaInterface capture = declared.capture();
                                 JavaType interpolated = Optional.of(((JavaGeneric) capture.getGenericUsages().get(1)))
                                                                 .map(JavaGeneric::getBound)
                                                                 .map(JavaInterface.class::cast)
                                                                 .map(JavaInterface::getGenericUsages)
                                                                 .map(types -> types.get(0))
                                                                 .orElseThrow();
                                 assertEquals(context.getClass("java.lang.String").orElseThrow(), interpolated);

                                 JavaInterface
                                       independentExample = context.getInterface("InterpolateGenericsExample.IndependentGeneric").orElseThrow()
                                                                   .withGenerics(context.getConstants().getUnboundWildcard());

                                 JavaInterface independentCapture = independentExample.capture();
                                 JavaType interpolatedIndependent = Optional.of(((JavaGeneric) independentCapture.getGenericUsages().get(0)))
                                                                            .map(JavaGeneric::getBound)
                                                                            .orElseThrow();
                                 assertEquals(context.getClass("java.lang.Object").orElseThrow(), interpolatedIndependent);

                                 JavaInterface dependentExample = context.getInterface("InterpolateGenericsExample.DependentGeneric")
                                                                         .orElseThrow()
                                                                         .withGenerics(context.getConstants().getUnboundWildcard(),
                                                                                       context.getClass("java.lang.String").orElseThrow());

                                 JavaInterface dependentCapture = dependentExample.capture();
                                 JavaType interpolatedDependent = Optional.of((JavaGeneric) dependentCapture.getGenericUsages().get(0))
                                                                          .map(JavaGeneric::getBound)
                                                                          .orElseThrow();
                                 assertEquals(context.getClass("java.lang.String").orElseThrow(), interpolatedDependent);
                              })
                     .run();
   }

   @Test
   void getDirectInterfaces()
   {
      processorTest().process(context ->
                              {
                                 JavaInterface function = context.getInterface("java.util.function.Function").orElseThrow();
                                 JavaInterface unaryOperator = context.getInterface("java.util.function.UnaryOperator").orElseThrow();

                                 assertEquals(0, function.getDirectInterfaces().size());

                                 assertEquals(List.of(function), unaryOperator.getDirectInterfaces());
                              })
                     .run();
   }

   @Test
   void isFunctional()
   {
      processorTest().process(context ->
                              {
                                 Predicate<String> isFunctional = name ->
                                 {
                                    JavaInterface cInterface = context.getInterface(name).orElseThrow();
                                    return cInterface.isFunctional();
                                 };

                                 assertTrue(isFunctional.test("java.util.function.Function"));
                                 assertTrue(isFunctional.test("java.lang.Comparable"));
                                 assertFalse(isFunctional.test("java.util.List"));
                              })
                     .run();
   }

   @Test
   void isSubtypeOf()
   {
      processorTest().process(context ->
                              {
                                 JavaInterface function = context.getInterface("java.util.function.Function").orElseThrow();
                                 JavaClass object = context.getClass("java.lang.Object").orElseThrow();
                                 JavaClass number = context.getClass("java.lang.Number").orElseThrow();

                                 assertTrue(function.isSubtypeOf(object));
                                 assertTrue(function.isSubtypeOf(function));
                                 assertFalse(function.isSubtypeOf(number));
                              })
                     .run();
   }

   @Test
   void getDirectSuperTypes()
   {
      processorTest().withCodeToCompile("DirektSuperTypeExample.java", """
                                                                       import java.util.function.Consumer;
                                                                       import java.util.function.Supplier;
                                                                       
                                                                       public class DirektSuperTypeExample {
                                                                          interface InterfaceNoParent {}
                                                                       
                                                                          interface InterfaceParent extends Comparable<InterfaceParent>,
                                                                                                            Consumer<InterfaceParent> {}
                                                                       }
                                                                       """)
                     .process(context ->
                              {
                                 JavaClass object = context.getClass("java.lang.Object").orElseThrow();
                                 JavaInterface comparable = context.getInterface("java.lang.Comparable").orElseThrow();
                                 JavaInterface consumer = context.getInterface("java.util.function.Consumer").orElseThrow();

                                 JavaInterface noParent = context.getInterface("DirektSuperTypeExample.InterfaceNoParent").orElseThrow();
                                 assertEquals(List.of(object), noParent.getDirectSuperTypes());

                                 JavaInterface parent = context.getInterface("DirektSuperTypeExample.InterfaceParent").orElseThrow();
                                 assertEquals(List.of(object, comparable, consumer), parent.getDirectSuperTypes());
                              })
                     .run();
   }

   @Test
   void getSuperTypes()
   {
      processorTest().withCodeToCompile("DirektSuperTypeExample.java", """
                                                                       import java.util.function.Consumer;
                                                                       import java.util.function.Supplier;
                                                                       
                                                                       public class DirektSuperTypeExample {
                                                                          interface InterfaceNoParent {}
                                                                       
                                                                          interface InterfaceParent extends Comparable<InterfaceParent>,
                                                                                                            Consumer<InterfaceParent> {}
                                                                       }
                                                                       """)
                     .process(context ->
                              {
                                 JavaClass object = context.getClass("java.lang.Object").orElseThrow();
                                 JavaInterface comparable = context.getInterface("java.lang.Comparable").orElseThrow();
                                 JavaInterface consumer = context.getInterface("java.util.function.Consumer").orElseThrow();

                                 JavaInterface noParent = context.getInterface("DirektSuperTypeExample.InterfaceNoParent").orElseThrow();
                                 assertEquals(List.of(object), noParent.getSuperTypes());

                                 JavaInterface parent = context.getInterface("DirektSuperTypeExample.InterfaceParent").orElseThrow();
                                 assertEquals(List.of(object, comparable, consumer), parent.getSuperTypes());
                              })
                     .run();
   }

   @Test
   void getSurrounding()
   {
      processorTest().withCodeToCompile("Outer.java", """
                                                      public interface Outer {
                                                            interface Inner {}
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
   void renderNestedInterfaceTypeWithParameterizedEnclosingType()
   {
      processorTest().withCodeToCompile("NestedInterfaceTypes.java", """
                                                                       class Outer<T> {
                                                                          interface Inner<U> {}
                                                                          interface PlainInner {}
                                                                       }
                                                                       class Container {
                                                                          Outer.Inner<String> value;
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

                                 assertEquals("Outer.Inner<String>", type.renderType(createRenderingContext()));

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
