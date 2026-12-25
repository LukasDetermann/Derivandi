package com.derivandi.type;

import com.derivandi.api.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.derivandi.api.dsl.RenderingContext.createRenderingContext;
import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.*;

class ArrayTest
{
   @Test
   void isSubtypeOfTest()
   {
      processorTest().process(context ->
                              {
                                 JavaClass string = context.getClass("java.lang.String").orElseThrow();
                                 JavaClass object = context.getClass("java.lang.Object").orElseThrow();
                                 JavaArray stringArray = string.asArray();
                                 JavaArray objectArray = object.asArray();

                                 assertTrue(stringArray.isSubtypeOf(objectArray));
                                 assertFalse(objectArray.isSubtypeOf(stringArray));

                                 JavaInterface collection = context.getInterface("java.util.Collection").orElseThrow();
                                 JavaArray collectionArray = collection.asArray();
                                 JavaInterface iterable = context.getInterface("java.lang.Iterable").orElseThrow();
                                 JavaArray iterableArray = iterable.asArray();
                                 assertFalse(collectionArray.isSubtypeOf(iterableArray));
                                 assertTrue(collectionArray.erasure().isSubtypeOf(iterableArray.erasure()));
                                 assertFalse(iterableArray.erasure().isSubtypeOf(collectionArray.erasure()));
                              })
                     .run();
   }

   @Test
   void getComponentTypeTest()
   {
      processorTest().process(context ->
                              {
                                 JavaClass string = context.getClass("java.lang.String").orElseThrow();
                                 JavaArray stringArray = string.asArray();
                                 assertEquals(string, stringArray.getComponentType());
                              })
                     .run();
   }

   @Test
   void renderParameterizedComponentType()
   {
      processorTest().withCodeToCompile("Pojo", "class Pojo { java.util.List<String>[] values; }")
                     .process(context ->
                              {
                                 JavaArray array = (JavaArray) context.getClass("Pojo")
                                                                      .orElseThrow()
                                                                      .getField("values")
                                                                      .orElseThrow()
                                                                      .getType();

                                 String rendered = array.renderType(createRenderingContext());
                                 assertTrue(rendered.contains("String"));
                                 assertTrue(rendered.endsWith("[]"));
                              })
                     .run();
   }

   @Test
   void erasure()
   {
      processorTest().withCodeToCompile("Pojo", "class Pojo { java.util.List<String>[] values; }")
                     .process(context ->
                              {
                                 JavaArray array = (JavaArray) context.getClass("Pojo")
                                                                      .orElseThrow()
                                                                      .getField("values")
                                                                      .orElseThrow()
                                                                      .getType();
                                 JavaArray erasedListArray = context.getInterface("java.util.List")
                                                                    .orElseThrow()
                                                                    .asArray();

                                 assertEquals(erasedListArray, array.erasure());
                              })
                     .run();
   }

   @Test
   void asArrayJavadocSnippet()
   {
      processorTest().process(context ->
                              {
                                 //@start region="JavaArray.asArray"
                                 JavaClass string = context.getClass("java.lang.String").orElseThrow();
                                 JavaArray stringArray = string.asArray();
                                 JavaArray twoDimensionalArray = stringArray.asArray();

                                 assertEquals(stringArray, twoDimensionalArray.getComponentType());
                                 //@end
                              })
                     .run();
   }

   @Test
   void erasureJavadocSnippet()
   {
      //@start region="JavaArray.erasure.source"
      String source = """
                      class GenericArray<T> {
                         T[] values;
                      }
                      """;
      //@end

      processorTest().withCodeToCompile("GenericArray.java", source)
                     .process(context ->
                              {
                                 //@start region="JavaArray.erasure"
                                 JavaArray values = (JavaArray) context.getClass("GenericArray")
                                                                        .orElseThrow()
                                                                        .getField("values")
                                                                        .orElseThrow()
                                                                        .getType();
                                 JavaArray objectArray = context.getClass("java.lang.Object").orElseThrow().asArray();

                                 assertEquals(objectArray, values.erasure());
                                 //@end
                              })
                     .run();
   }

   @Test
   void intersectionErasure()
   {
      processorTest().process(context ->
                              {
                                 JavaArray intArray = context.getConstants().getPrimitiveInt().asArray();
                                 JavaGeneric intersection = (JavaGeneric) intArray.getDirectSuperTypes().getFirst();
                                 JavaInterface serializable = context.getInterface("java.io.Serializable").orElseThrow();

                                 assertEquals(serializable, intersection.erasure());
                              })
                     .run();
   }

   @Test
   void renderIntersectionSuperType()
   {
      processorTest().process(context ->
                              {
                                 JavaArray intArray = context.getConstants().getPrimitiveInt().asArray();
                                 JavaGeneric intersection = (JavaGeneric) intArray.getDirectSuperTypes().getFirst();

                                 String rendered = intersection.renderDeclaration(createRenderingContext());

                                 assertTrue(rendered.contains("Serializable"));
                                 assertTrue(rendered.contains("Cloneable"));
                              })
                     .run();
   }

   @Test
   void isSameTypeUsesCompilerSemantics()
   {
      processorTest().withCodeToCompile("Pojo", """
                                                class Pojo {
                                                   <T> void first(T[] values) {}
                                                   <T> void second(T[] values) {}
                                                }""")
                     .process(context ->
                              {
                                 JavaClass pojo = context.getClass("Pojo").orElseThrow();
                                 JavaType firstParameter = pojo.getMethods("first").getFirst().getParameterTypes().getFirst();
                                 JavaType secondParameter = pojo.getMethods("second").getFirst().getParameterTypes().getFirst();

                                 assertFalse(firstParameter.isSameType(secondParameter));
                              })
                     .run();
   }

   @Test
   void getDirectSuperTypesTest()
   {
      processorTest().process(context ->
                              {
                                 JavaClass string = context.getClass("java.lang.String").orElseThrow();
                                 JavaClass object = context.getClass("java.lang.Object").orElseThrow();
                                 JavaArray stringArray = string.asArray();
                                 JavaArray objectArray = object.asArray();

                                 List<JavaType> superTypes = stringArray.getDirectSuperTypes();
                                 assertEquals(1, superTypes.size());
                                 assertEquals(objectArray, superTypes.get(0));

                                 JavaPrimitive cint = context.getConstants().getPrimitiveInt();

                                 JavaArray intArray = cint.asArray();
                                 JavaInterface serializable = context.getInterface("java.io.Serializable").orElseThrow();
                                 JavaInterface cloneable = context.getInterface("java.lang.Cloneable").orElseThrow();

                                 List<JavaType> intArraySuperTypes = intArray.getDirectSuperTypes();
                                 assertEquals(1, intArraySuperTypes.size());
                                 List<JavaType> bounds = ((JavaGeneric) intArraySuperTypes.get(0)).getBounds();
                                 assertEquals(List.of(serializable, cloneable), bounds);
                              })
                     .run();
   }
}
