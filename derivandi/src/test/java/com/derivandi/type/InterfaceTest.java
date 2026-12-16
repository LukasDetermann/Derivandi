package com.derivandi.type;

import com.derivandi.api.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.*;

class InterfaceTest
{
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
                                              () -> context.getInterfaceOrThrow("InterpolateGenericsExample.DependentGeneric")
                                                           .withGenerics("java.lang.String"));

                                 assertThrows(IllegalArgumentException.class,
                                              () -> context.getInterfaceOrThrow("java.io.Serializable").withGenerics("java.io.Serializable"));

                                 assertEquals(List.of(context.getClassOrThrow("java.lang.String")),
                                              context.getInterfaceOrThrow("InterpolateGenericsExample.IndependentGeneric")
                                                     .withGenerics("java.lang.String")
                                                     .getGenericUsages());

                                 assertEquals(List.of(context.getClassOrThrow("java.lang.String"),
                                                      context.getClassOrThrow("java.lang.Number")),
                                              context.getInterfaceOrThrow("InterpolateGenericsExample.DependentGeneric")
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
                                                                           public interface InterpolateGenericsExample<A extends Comparable<B>, B extends Comparable<A>> {
                                                                              interface IndependentGeneric<C> {}
                                                                              interface DependentGeneric<D extends E, E> {}
                                                                           }
                                                                           """)
                     .process(context ->
                              {
                                 JavaInterface declared = context.getInterfaceOrThrow("InterpolateGenericsExample")
                                                                 .withGenerics(context.getClassOrThrow("java.lang.String"),
                                                                              context.getConstants().getUnboundWildcard());

                                 JavaInterface capture = declared.capture();
                                 JavaType interpolated = Optional.of(((JavaGeneric) capture.getGenericUsages().get(1)))
                                                                 .map(JavaGeneric::getBound)
                                                                 .map(JavaInterface.class::cast)
                                                                 .map(JavaInterface::getGenericUsages)
                                                                 .map(types -> types.get(0))
                                                                 .orElseThrow();
                                 assertEquals(context.getClassOrThrow("java.lang.String"), interpolated);

                                 JavaInterface
                                       independentExample = context.getInterfaceOrThrow("InterpolateGenericsExample.IndependentGeneric")
                                                                   .withGenerics(context.getConstants().getUnboundWildcard());

                                 JavaInterface independentCapture = independentExample.capture();
                                 JavaType interpolatedIndependent = Optional.of(((JavaGeneric) independentCapture.getGenericUsages().get(0)))
                                                                            .map(JavaGeneric::getBound)
                                                                            .orElseThrow();
                                 assertEquals(context.getClassOrThrow("java.lang.Object"), interpolatedIndependent);

                                 JavaInterface dependentExample = context.getInterfaceOrThrow("InterpolateGenericsExample.DependentGeneric")
                                                                         .withGenerics(context.getConstants().getUnboundWildcard(),
                                                                                      context.getClassOrThrow("java.lang.String"));

                                 JavaInterface dependentCapture = dependentExample.capture();
                                 JavaType interpolatedDependent = Optional.of((JavaGeneric) dependentCapture.getGenericUsages().get(0))
                                                                          .map(JavaGeneric::getBound)
                                                                          .orElseThrow();
                                 assertEquals(context.getClassOrThrow("java.lang.String"), interpolatedDependent);
                              })
                     .run();
   }

   @Test
   void getDirectInterfaces()
   {
      processorTest().process(context ->
                              {
                                 JavaInterface function = context.getInterfaceOrThrow("java.util.function.Function");
                                 JavaInterface unaryOperator = context.getInterfaceOrThrow("java.util.function.UnaryOperator");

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
                                    JavaInterface cInterface = context.getInterfaceOrThrow(name);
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
                                 JavaInterface function = context.getInterfaceOrThrow("java.util.function.Function");
                                 JavaClass object = context.getClassOrThrow("java.lang.Object");
                                 JavaClass number = context.getClassOrThrow("java.lang.Number");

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
                                 JavaClass object = context.getClassOrThrow("java.lang.Object");
                                 JavaInterface comparable = context.getInterfaceOrThrow("java.lang.Comparable");
                                 JavaInterface consumer = context.getInterfaceOrThrow("java.util.function.Consumer");

                                 JavaInterface noParent = context.getInterfaceOrThrow("DirektSuperTypeExample.InterfaceNoParent");
                                 assertEquals(List.of(object), noParent.getDirectSuperTypes());

                                 JavaInterface parent = context.getInterfaceOrThrow("DirektSuperTypeExample.InterfaceParent");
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
                                 JavaClass object = context.getClassOrThrow("java.lang.Object");
                                 JavaInterface comparable = context.getInterfaceOrThrow("java.lang.Comparable");
                                 JavaInterface consumer = context.getInterfaceOrThrow("java.util.function.Consumer");

                                 JavaInterface noParent = context.getInterfaceOrThrow("DirektSuperTypeExample.InterfaceNoParent");
                                 assertEquals(Set.of(object), noParent.getSuperTypes());

                                 JavaInterface parent = context.getInterfaceOrThrow("DirektSuperTypeExample.InterfaceParent");
                                 assertEquals(Set.of(object, comparable, consumer), parent.getSuperTypes());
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
                                 JavaDeclared inner = context.getDeclaredOrThrow("Outer.Inner");
                                 JavaDeclared outer = inner.getSurrounding().orElseThrow();
                                 assertEquals(context.getDeclaredOrThrow("Outer"), outer);
                              })
                     .run();
   }
}
