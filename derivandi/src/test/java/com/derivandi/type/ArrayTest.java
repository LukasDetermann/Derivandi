package com.derivandi.type;

import com.derivandi.api.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.*;

class ArrayTest
{
   @Test
   void isSubtypeOfTest()
   {
      processorTest().process(context ->
                              {
                                 JavaClass string = context.getClassOrThrow("java.lang.String");
                                 JavaArray stringArray1 = string.asArray();
                                 JavaArray stringArray2 = string.asArray();

                                 assertTrue(stringArray1.isSubtypeOf(stringArray2));

                                 JavaInterface collection = context.getInterfaceOrThrow("java.util.Collection");
                                 JavaArray collectionArray = collection.asArray();
                                 JavaInterface iterable = context.getInterfaceOrThrow("java.lang.Iterable");
                                 JavaArray iterableArray = iterable.asArray();
                                 assertFalse(collectionArray.isSubtypeOf(iterableArray));
                              })
                     .run();
   }

   @Test
   void getComponentTypeTest()
   {
      processorTest().process(context ->
                              {
                                 JavaClass string = context.getClassOrThrow("java.lang.String");
                                 JavaArray stringArray = string.asArray();
                                 assertEquals(string, stringArray.getComponentType());
                              })
                     .run();
   }

   @Test
   void getDirectSuperTypesTest()
   {
      processorTest().process(context ->
                              {
                                 JavaClass string = context.getClassOrThrow("java.lang.String");
                                 JavaClass object = context.getClassOrThrow("java.lang.Object");
                                 JavaArray stringArray = string.asArray();
                                 JavaArray objectArray = object.asArray();

                                 List<JavaType> superTypes = stringArray.getDirectSuperTypes();
                                 assertEquals(1, superTypes.size());
                                 assertEquals(objectArray, superTypes.get(0));

                                 JavaPrimitive cint = context.getConstants().getPrimitiveInt();

                                 JavaArray intArray = cint.asArray();
                                 JavaInterface serializable = context.getInterfaceOrThrow("java.io.Serializable");
                                 JavaInterface cloneable = context.getInterfaceOrThrow("java.lang.Cloneable");

                                 List<JavaType> intArraySuperTypes = intArray.getDirectSuperTypes();
                                 assertEquals(1, intArraySuperTypes.size());
                                 List<JavaType> bounds = ((JavaGeneric) intArraySuperTypes.get(0)).getBounds();
                                 assertEquals(List.of(serializable, cloneable), bounds);
                              })
                     .run();
   }
}
