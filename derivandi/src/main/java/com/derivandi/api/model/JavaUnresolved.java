package com.derivandi.api.model;

/**
 * Represents a Type that can not be resolved in this processing Round
 */
public non-sealed interface JavaUnresolved
      extends JavaDeclared
{
   /**
    * Compares this unresolved type with another unresolved type by qualified name.
    * Use {@link #isSameType(JavaType)} for compiler-level type comparison.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this unresolved type's qualified name.
    */
   @Override
   int hashCode();
}
