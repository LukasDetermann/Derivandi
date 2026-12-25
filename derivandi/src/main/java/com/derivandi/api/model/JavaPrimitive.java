package com.derivandi.api.model;

import java.util.Collection;

/**
 * represents primitive types, but not there wrapper classes. for example int, long, short
 */
public sealed interface JavaPrimitive
      extends JavaNameable,
              JavaVariableType
      permits JavaPrimitiveBoolean,
              JavaPrimitiveByte,
              JavaPrimitiveChar,
              JavaPrimitiveDouble,
              JavaPrimitiveFloat,
              JavaPrimitiveInt,
              JavaPrimitiveLong,
              JavaPrimitiveShort
{
   /**
    * Compares this primitive with another primitive by name.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this primitive's name.
    */
   @Override
   int hashCode();

   /**
    * returns true if this can be cast to that.
    * This can be useful if you want to check if a type implements for example a
    * {@link Collection} {@snippet class = "com.derivandi.javadoc.GenericUsageTest" region = "GenericUsage.isSubtypeOf"}
    */
   boolean isSubtypeOf(JavaType type);

   /**
    * Equivalent to {@link #isSubtypeOf(JavaType)} except for primitives.
    * if one is a primitive and the other is not it tries to convert them
    */
   boolean isAssignableFrom(JavaType type);

   /**
    * Returns the wrapper class corresponding to this primitive. For example, {@code int} boxes to {@link Integer}:
    * {@snippet class = "com.derivandi.type.PrimitiveTest" region = "JavaPrimitive.asBoxed"}
    */
   JavaClass asBoxed();

   /**
    * Returns an array type with this primitive as its component. For example, {@code int} becomes {@code int[]}:
    * {@snippet class = "com.derivandi.type.PrimitiveTest" region = "JavaPrimitive.asArray"}
    */
   JavaArray asArray();
}
