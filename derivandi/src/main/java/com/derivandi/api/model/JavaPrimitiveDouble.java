package com.derivandi.api.model;

public non-sealed interface JavaPrimitiveDouble
      extends JavaPrimitive
{
   /**
    * Compares this primitive type with another primitive by name.
    * Use {@link #isSameType(JavaType)} for compiler-level type comparison.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this primitive's name.
    */
   @Override
   int hashCode();
}