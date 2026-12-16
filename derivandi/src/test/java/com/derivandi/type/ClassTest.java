package com.derivandi.type;

import com.derivandi.api.model.*;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.*;

class ClassTest
{
   @Test
   void withGenerics()
   {
      processorTest().withCodeToCompile("InterpolateGenericsExample.java", """
                                                                           public class InterpolateGenericsExample <A extends java.lang.Comparable<B>, B extends java.lang.Comparable<A>> {
                                                                                static class IndependentGeneric<C> {}
                                                                                static class DependentGeneric<D extends E, E> {}
                                                                             }
                                                                           """)
                     .withCodeToCompile("WithGenericsExample.java", """
                                                                    public class WithGenericsExample {
                                                                       class Inner<T> {}
                                                                    }
                                                                    """)
                     .process(context ->
                              {
                                 assertThrows(IllegalArgumentException.class,
                                              () -> context.getClassOrThrow("InterpolateGenericsExample.DependentGeneric")
                                                           .withGenerics("java.lang.String"));

                                 assertThrows(IllegalArgumentException.class,
                                              () -> context.getClassOrThrow("java.lang.String").withGenerics("java.lang.String"));

                                 assertEquals(context.getClassOrThrow("java.lang.String"),
                                              context.getClassOrThrow("WithGenericsExample.Inner").withGenerics("java.lang.String")
                                                     .getGenericUsages()
                                                     .get(0));

                                 assertEquals(List.of(context.getClassOrThrow("java.lang.String")),
                                              context.getClassOrThrow("InterpolateGenericsExample.IndependentGeneric")
                                                     .withGenerics("java.lang.String")
                                                     .getGenericUsages());

                                 assertEquals(List.of(context.getClassOrThrow("java.lang.String"),
                                                      context.getClassOrThrow("java.lang.Number")),
                                              context.getClassOrThrow("InterpolateGenericsExample.DependentGeneric")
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
                                                                           public class InterpolateGenericsExample <A extends Comparable<B>, B extends Comparable<A>> {
                                                                                static class IndependentGeneric<C> {}
                                                                                static class DependentGeneric<D extends E, E> {}
                                                                             }
                                                                           """)
                     .process(context ->
                              {
                                 JavaClass declared = context.getClassOrThrow("InterpolateGenericsExample")
                                                             .withGenerics(context.getClassOrThrow("java.lang.String"),
                                                                          context.getConstants().getUnboundWildcard());

                                 JavaClass capture = declared.capture();
                                 JavaType interpolated = Optional.of((JavaGeneric) capture.getGenericUsages().get(1))
                                                                 .map(JavaGeneric::getBound)
                                                                 .map(JavaInterface.class::cast)
                                                                 .map(JavaInterface::getGenericUsages)
                                                                 .map(types -> types.get(0))
                                                                 .orElseThrow();
                                 assertEquals(context.getClassOrThrow("java.lang.String"), interpolated);

                                 JavaClass independentExample = context.getClassOrThrow("InterpolateGenericsExample.IndependentGeneric")
                                                                       .withGenerics(context.getConstants().getUnboundWildcard());

                                 JavaClass independentCapture = independentExample.capture();
                                 JavaType interpolatedIndependent = Optional.of(((JavaGeneric) independentCapture.getGenericUsages().get(0)))
                                                                            .map(JavaGeneric::getBound)
                                                                            .orElseThrow();
                                 assertEquals(context.getClassOrThrow("java.lang.Object"), interpolatedIndependent);

                                 JavaClass dependentExample = context.getClassOrThrow("InterpolateGenericsExample.DependentGeneric")
                                                                     .withGenerics(context.getConstants().getUnboundWildcard(),
                                                                                  context.getClassOrThrow("java.lang.String"));

                                 JavaClass dependentCapture = dependentExample.capture();
                                 JavaType interpolatedDependent = Optional.of(((JavaGeneric) dependentCapture.getGenericUsages().get(0)))
                                                                          .map(JavaGeneric::getBound)
                                                                          .orElseThrow();
                                 assertEquals(context.getClassOrThrow("java.lang.String"), interpolatedDependent);
                              })
                     .run();
   }

   @Test
   void getSuperClass()
   {
      processorTest().process(context ->
                              {
                                 JavaClass integer = context.getClassOrThrow("java.lang.Integer");
                                 JavaClass number = context.getClassOrThrow("java.lang.Number");
                                 assertEquals(integer.getSuperClassOrThrow(), number);
                              })
                     .run();
   }

   @Test
   void getSuperClassOfObject()
   {
      processorTest().process(context ->
                              {
                                 JavaClass object = context.getClassOrThrow("java.lang.Object");
                                 assertFalse(object.getSuperClass().isPresent());
                              })
                     .run();
   }

   @Test
   void getPermittedSubclasses()
   {
      processorTest().withCodeToCompile("PermittedSubClassesExample.java", """
                                                                           public sealed class PermittedSubClassesExample permits PermittedSubClassesExample.Child
                                                                           {
                                                                              public static final class Child extends PermittedSubClassesExample {}
                                                                           }
                                                                           """)
                     .process(context ->
                              {
                                 List<JavaClass> expected = List.of(context.getClassOrThrow("PermittedSubClassesExample.Child"));

                                 JavaClass permittedSubClassesExample = context.getClassOrThrow("PermittedSubClassesExample");
                                 assertEquals(expected, permittedSubClassesExample.getPermittedSubclasses());
                              })
                     .run();
   }

   @Test
   void getDirectInterfaces()
   {
      processorTest().withCodeToCompile("Direct.java", "public interface Direct{}")
                     .withCodeToCompile("InDirect.java", "public interface InDirect{}")
                     .withCodeToCompile("DirectInterfacesExample.java", """
                                                                        public class DirectInterfacesExample implements InDirect {
                                                                           public static class Child extends DirectInterfacesExample implements Direct {}
                                                                        }
                                                                        """)
                     .process(context ->
                              {
                                 JavaClass child = context.getClassOrThrow("DirectInterfacesExample.Child");
                                 List<JavaInterface> directInterfaces = child.getDirectInterfaces();

                                 assertEquals(1, directInterfaces.size());
                                 assertEquals(context.getDeclaredOrThrow("Direct"), directInterfaces.get(0));
                              })
                     .run();
   }

   @Test
   void isSubtypeOf()
   {
      processorTest().process(context ->
                              {
                                 JavaClass declaredLong = context.getClassOrThrow("java.lang.Long");
                                 JavaClass number = context.getClassOrThrow("java.lang.Number");

                                 assertTrue(declaredLong.isSubtypeOf(number));
                                 assertTrue(declaredLong.isSubtypeOf(declaredLong));
                                 assertFalse(number.isSubtypeOf(declaredLong));
                              })
                     .run();
   }

   @Test
   void isAssignableFrom()
   {
      processorTest().process(context ->
                              {
                                 JavaClass declaredLong = context.getClassOrThrow("java.lang.Long");
                                 JavaClass integer = context.getClassOrThrow("java.lang.Integer");
                                 JavaClass number = context.getClassOrThrow("java.lang.Number");

                                 assertTrue(declaredLong.isAssignableFrom(number));
                                 assertTrue(declaredLong.isAssignableFrom(declaredLong));
                                 assertFalse(number.isAssignableFrom(declaredLong));

                                 assertTrue(integer.isAssignableFrom(context.getConstants().getPrimitiveInt()));
                              })
                     .run();
   }

   @Test
   void iGetDirectSuperTypes()
   {
      processorTest().withCodeToCompile("ClassParent.java", "abstract class ClassParent extends Number {}")
                     .withCodeToCompile("ClassMixedParent.java",
                                        "abstract class ClassMixedParent extends Number implements java.lang.Comparable<ClassMixedParent>, java.util.function.Consumer<ClassMixedParent> {}")
                     .process(context ->
                              {
                                 JavaClass number = context.getClassOrThrow("java.lang.Number");
                                 JavaClass classParent = context.getClassOrThrow("ClassParent");
                                 JavaInterface comparable = context.getInterfaceOrThrow("java.lang.Comparable");
                                 JavaInterface consumer = context.getInterfaceOrThrow("java.util.function.Consumer");
                                 JavaClass classMixedParent = context.getClassOrThrow("ClassMixedParent");

                                 assertEquals(List.of(number), classParent.getDirectSuperTypes());

                                 assertEquals(List.of(number, comparable, consumer), classMixedParent.getDirectSuperTypes());
                              })
                     .run();
   }

   @Test
   void getSuperTypes()
   {
      processorTest().withCodeToCompile("ClassNoParent.java", "class ClassNoParent {}")
                     .withCodeToCompile("ClassParent.java", "abstract class ClassParent extends Number {}")
                     .withCodeToCompile("ClassMixedParent.java",
                                        "abstract class ClassMixedParent extends Number implements java.lang.Comparable<ClassMixedParent>, java.util.function.Consumer<ClassMixedParent> {}")
                     .process(context ->
                              {
                                 JavaClass object = context.getClassOrThrow("java.lang.Object");
                                 JavaClass number = context.getClassOrThrow("java.lang.Number");
                                 JavaInterface serializable = context.getInterfaceOrThrow("java.io.Serializable");
                                 JavaInterface comparable = context.getInterfaceOrThrow("java.lang.Comparable");
                                 JavaInterface consumer = context.getInterfaceOrThrow("java.util.function.Consumer");

                                 assertEquals(Collections.emptySet(), object.getSuperTypes());

                                 JavaClass mixedParent = context.getClassOrThrow("ClassMixedParent");
                                 assertEquals(Set.of(object, number, serializable, comparable, consumer), mixedParent.getSuperTypes());
                              })
                     .run();
   }

   @Test
   void getSurounding()
   {
      processorTest().withCodeToCompile("Outer.java", """
                                                      public class Outer {
                                                           static class Inner {}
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
