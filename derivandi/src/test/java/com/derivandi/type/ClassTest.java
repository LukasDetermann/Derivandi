package com.derivandi.type;

import com.derivandi.api.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static com.derivandi.api.dsl.RenderingContext.createRenderingContext;
import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.*;

class ClassTest
{
   @Test
   void erasureJavadocSnippet()
   {
      //@start region="JavaClass.erasure.source"
      String source = """
                      class MyClass<T> {}
                      """;
      //@end

      processorTest().withCodeToCompile("MyClass.java", source)
                     .process(context ->
                              {
                                 //@start region="JavaClass.erasure"
                                 JavaClass myClass = context.getClass("MyClass").orElseThrow();
                                 JavaClass string = context.getClass("java.lang.String").orElseThrow();
                                 JavaClass parameterized = myClass.withGenerics(string);
                                 JavaClass erased = parameterized.erasure();

                                 assertEquals(myClass, erased);
                                 //@end
                              })
                     .run();
   }

   @Test
   void erasure()
   {
      processorTest().withCodeToCompile("GenericClass.java",
                                        """
                                        class GenericClass<T> {}
                                        class GenericClassUsage {
                                           GenericClass<String> value;
                                        }
                                        """)
                     .process(context ->
                              {
                                 JavaClass erased = context.getClass("GenericClass").orElseThrow();
                                 JavaClass parameterized = (JavaClass) context.getClass("GenericClassUsage")
                                                                              .orElseThrow()
                                                                              .getField("value")
                                                                              .orElseThrow()
                                                                              .getType();

                                 assertEquals(erased, parameterized.erasure());
                              })
                     .run();
   }

   @Test
   void directSupertypesRespectGenericUsage()
   {
      processorTest().withCodeToCompile("GenericSupertypesExample.java", """
                                                                         interface Marker<T> {}
                                                                         class Parent<T> {}
                                                                         class Child<T> extends Parent<T> implements Marker<T> {}
                                                                         """)
                     .process(context ->
                              {
                                 JavaClass string = context.getClass("java.lang.String").orElseThrow();
                                 JavaClass child = context.getClass("Child").orElseThrow().withGenerics(string);

                                 assertEquals(List.of(string), child.getSuperClass().orElseThrow().getGenericUsages());
                                 assertEquals(List.of(string), child.getDirectInterfaces().getFirst().getGenericUsages());
                              })
                     .run();
   }

   @Test
   void renderInnerTypeWithParameterizedEnclosingType()
   {
      processorTest().withCodeToCompile("NestedGenericTypes.java", """
                                                                    class Outer<T> {
                                                                       class Inner<U> {}
                                                                       class PlainInner {}
                                                                       static class StaticInner<V> {}
                                                                    }
                                                                    class Container {
                                                                       Outer<String>.Inner<Integer> value;
                                                                       Outer<String>.PlainInner plainValue;
                                                                       Outer.StaticInner<Long> staticValue;
                                                                    }
                                                                    """)
                     .process(context ->
                              {
                                 JavaType type = context.getClass("Container")
                                                        .orElseThrow()
                                                        .getField("value")
                                                        .orElseThrow()
                                                        .getType();

                                 assertEquals("Outer<String>.Inner<Integer>", type.renderType(createRenderingContext()));

                                 JavaType plainType = context.getClass("Container")
                                                              .orElseThrow()
                                                              .getField("plainValue")
                                                              .orElseThrow()
                                                              .getType();

                                 assertEquals("Outer<String>.PlainInner", plainType.renderType(createRenderingContext()));

                                 JavaType staticType = context.getClass("Container")
                                                              .orElseThrow()
                                                              .getField("staticValue")
                                                              .orElseThrow()
                                                              .getType();

                                 assertEquals("Outer.StaticInner<Long>", staticType.renderType(createRenderingContext()));
                              })
                     .run();
   }

   @Test
   void withGenericsJavadocSnippet()
   {
      //@start region="JavaClass.withGenerics.source"
      String source = """
                      class Box<T> {}
                      """;
      //@end

      processorTest().withCodeToCompile("Box.java", source)
                     .process(context ->
                              {
                                 //@start region="JavaClass.withGenerics"
                                 JavaClass box = context.getClass("Box").orElseThrow();
                                 JavaClass string = context.getClass("java.lang.String").orElseThrow();
                                 JavaClass boxOfString = box.withGenerics(string);
                                 assertEquals(List.of(string), boxOfString.getGenericUsages());
                                 //@end
                              })
                     .run();
   }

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
                                              () -> context.getClass("InterpolateGenericsExample.DependentGeneric").orElseThrow()
                                                           .withGenerics(context.getClass("java.lang.String").orElseThrow()));

                                 assertThrows(IllegalArgumentException.class,
                                              () -> context.getClass("java.lang.String")
                                                           .orElseThrow()
                                                           .withGenerics(context.getClass("java.lang.String").orElseThrow()));

                                 assertEquals(context.getClass("java.lang.String").orElseThrow(),
                                              context.getClass("WithGenericsExample.Inner")
                                                     .orElseThrow()
                                                     .withGenerics(context.getClass("java.lang.String").orElseThrow())
                                                     .getGenericUsages()
                                                     .get(0));

                                 assertEquals(List.of(context.getClass("java.lang.String").orElseThrow()),
                                              context.getClass("InterpolateGenericsExample.IndependentGeneric").orElseThrow()
                                                     .withGenerics(context.getClass("java.lang.String").orElseThrow())
                                                     .getGenericUsages());

                                 assertEquals(List.of(context.getClass("java.lang.String").orElseThrow(),
                                                      context.getClass("java.lang.Number").orElseThrow()),
                                              context.getClass("InterpolateGenericsExample.DependentGeneric").orElseThrow()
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
                                                                           public class InterpolateGenericsExample <A extends Comparable<B>, B extends Comparable<A>> {
                                                                                static class IndependentGeneric<C> {}
                                                                                static class DependentGeneric<D extends E, E> {}
                                                                             }
                                                                           """)
                     .process(context ->
                              {
                                 JavaClass declared = context.getClass("InterpolateGenericsExample").orElseThrow()
                                                             .withGenerics(context.getClass("java.lang.String").orElseThrow(),
                                                                           context.getConstants().getUnboundWildcard());

                                 JavaClass capture = declared.capture();
                                 JavaType interpolated = Optional.of((JavaGeneric) capture.getGenericUsages().get(1))
                                                                 .map(JavaGeneric::getBound)
                                                                 .map(JavaInterface.class::cast)
                                                                 .map(JavaInterface::getGenericUsages)
                                                                 .map(types -> types.get(0))
                                                                 .orElseThrow();
                                 assertEquals(context.getClass("java.lang.String").orElseThrow(), interpolated);

                                 JavaClass independentExample = context.getClass("InterpolateGenericsExample.IndependentGeneric").orElseThrow()
                                                                       .withGenerics(context.getConstants().getUnboundWildcard());

                                 JavaClass independentCapture = independentExample.capture();
                                 JavaType interpolatedIndependent = Optional.of(((JavaGeneric) independentCapture.getGenericUsages().get(0)))
                                                                            .map(JavaGeneric::getBound)
                                                                            .orElseThrow();
                                 assertEquals(context.getClass("java.lang.Object").orElseThrow(), interpolatedIndependent);

                                 JavaClass dependentExample = context.getClass("InterpolateGenericsExample.DependentGeneric").orElseThrow()
                                                                     .withGenerics(context.getConstants().getUnboundWildcard(),
                                                                                   context.getClass("java.lang.String").orElseThrow());

                                 JavaClass dependentCapture = dependentExample.capture();
                                 JavaType interpolatedDependent = Optional.of(((JavaGeneric) dependentCapture.getGenericUsages().get(0)))
                                                                          .map(JavaGeneric::getBound)
                                                                          .orElseThrow();
                                 assertEquals(context.getClass("java.lang.String").orElseThrow(), interpolatedDependent);
                              })
                     .run();
   }

   @Test
   void getSuperClass()
   {
      processorTest().process(context ->
                              {
                                 JavaClass integer = context.getClass("java.lang.Integer").orElseThrow();
                                 JavaClass number = context.getClass("java.lang.Number").orElseThrow();
                                 assertEquals(integer.getSuperClass().orElseThrow(), number);
                              })
                     .run();
   }

   @Test
   void getSuperClassOfObject()
   {
      processorTest().process(context ->
                              {
                                 JavaClass object = context.getClass("java.lang.Object").orElseThrow();
                                 assertFalse(object.getSuperClass().isPresent());
                              })
                     .run();
   }

   @Test
   void getSuperClassJavadocSnippet()
   {
      processorTest().process(context ->
                              {
                                 //@start region="JavaClass.getSuperClass"
                                 JavaClass integer = context.getClass("java.lang.Integer").orElseThrow();
                                 JavaClass number = context.getClass("java.lang.Number").orElseThrow();
                                 JavaClass object = context.getClass("java.lang.Object").orElseThrow();

                                 assertEquals(number, integer.getSuperClass().orElseThrow());
                                 assertTrue(object.getSuperClass().isEmpty());
                                 //@end
                              })
                     .run();
   }

   @Test
   void asArrayJavadocSnippet()
   {
      processorTest().process(context ->
                              {
                                 //@start region="JavaDeclared.asArray"
                                 JavaClass string = context.getClass("java.lang.String").orElseThrow();
                                 JavaArray stringArray = string.asArray();

                                 assertEquals(string, stringArray.getComponentType());
                                 //@end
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
                                 List<JavaClass> expected = List.of(context.getClass("PermittedSubClassesExample.Child").orElseThrow());

                                 JavaClass permittedSubClassesExample = context.getClass("PermittedSubClassesExample").orElseThrow();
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
                                 JavaClass child = context.getClass("DirectInterfacesExample.Child").orElseThrow();
                                 List<JavaInterface> directInterfaces = child.getDirectInterfaces();

                                 assertEquals(1, directInterfaces.size());
                                 assertEquals(context.getDeclared("Direct").orElseThrow(), directInterfaces.get(0));
                              })
                     .run();
   }

   @Test
   void isSubtypeOf()
   {
      processorTest().process(context ->
                              {
                                 JavaClass declaredLong = context.getClass("java.lang.Long").orElseThrow();
                                 JavaClass number = context.getClass("java.lang.Number").orElseThrow();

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
                                 JavaClass declaredLong = context.getClass("java.lang.Long").orElseThrow();
                                 JavaClass integer = context.getClass("java.lang.Integer").orElseThrow();
                                 JavaClass number = context.getClass("java.lang.Number").orElseThrow();

                                 assertTrue(declaredLong.isAssignable(number));
                                 assertTrue(declaredLong.isAssignable(declaredLong));
                                 assertFalse(number.isAssignable(declaredLong));

                                 assertTrue(integer.isAssignable(context.getConstants().getPrimitiveInt()));
                              })
                     .run();
   }

   @Test
   void asUnboxed()
   {
      processorTest().process(context ->
                              {
                                 assertEquals(context.getConstants().getPrimitiveBoolean(),
                                              context.getClass("java.lang.Boolean").orElseThrow().asUnboxed());
                                 assertEquals(context.getConstants().getPrimitiveByte(),
                                              context.getClass("java.lang.Byte").orElseThrow().asUnboxed());
                                 assertEquals(context.getConstants().getPrimitiveShort(),
                                              context.getClass("java.lang.Short").orElseThrow().asUnboxed());
                                 assertEquals(context.getConstants().getPrimitiveChar(),
                                              context.getClass("java.lang.Character").orElseThrow().asUnboxed());
                                 assertEquals(context.getConstants().getPrimitiveInt(),
                                              context.getClass("java.lang.Integer").orElseThrow().asUnboxed());
                                 assertEquals(context.getConstants().getPrimitiveLong(),
                                              context.getClass("java.lang.Long").orElseThrow().asUnboxed());
                                 assertEquals(context.getConstants().getPrimitiveFloat(),
                                              context.getClass("java.lang.Float").orElseThrow().asUnboxed());
                                 assertEquals(context.getConstants().getPrimitiveDouble(),
                                              context.getClass("java.lang.Double").orElseThrow().asUnboxed());
                              })
                     .run();
   }

   @Test
   void asUnboxedJavadocSnippet()
   {
      processorTest().process(context ->
                              {
                                 //@start region="JavaClass.asUnboxed"
                                 JavaClass integer = context.getClass("java.lang.Integer").orElseThrow();

                                 assertEquals(context.getConstants().getPrimitiveInt(), integer.asUnboxed());
                                 //@end
                              })
                     .run();
   }

   @Test
   void asUnboxedThrowsForNonWrapperClass()
   {
      processorTest().process(context ->
                              {
                                 JavaClass string = context.getClass("java.lang.String").orElseThrow();

                                 assertThrows(IllegalArgumentException.class, string::asUnboxed);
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
                                 JavaClass number = context.getClass("java.lang.Number").orElseThrow();
                                 JavaClass classParent = context.getClass("ClassParent").orElseThrow();
                                 JavaInterface comparable = context.getInterface("java.lang.Comparable").orElseThrow();
                                 JavaInterface consumer = context.getInterface("java.util.function.Consumer").orElseThrow();
                                 JavaClass classMixedParent = context.getClass("ClassMixedParent").orElseThrow();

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
                                 JavaClass object = context.getClass("java.lang.Object").orElseThrow();
                                 JavaClass number = context.getClass("java.lang.Number").orElseThrow();
                                 JavaInterface serializable = context.getInterface("java.io.Serializable").orElseThrow();
                                 JavaInterface comparable = context.getInterface("java.lang.Comparable").orElseThrow();
                                 JavaInterface consumer = context.getInterface("java.util.function.Consumer").orElseThrow();

                                 assertEquals(List.of(), object.getSuperTypes());

                                 JavaClass mixedParent = context.getClass("ClassMixedParent").orElseThrow();
                                 assertEquals(List.of(number, comparable, consumer, object, serializable), mixedParent.getSuperTypes());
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
                                 JavaDeclared inner = context.getDeclared("Outer.Inner").orElseThrow();
                                 JavaDeclared outer = inner.getSurrounding().orElseThrow();
                                 assertEquals(context.getDeclared("Outer").orElseThrow(), outer);
                              })
                     .run();
   }
}
