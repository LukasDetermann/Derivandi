package com.derivandi.api.model;

public non-sealed interface JavaVoid
      extends JavaType
{
   /**
    * Compares this void type as equal to any other {@link JavaVoid}.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns the same hash code for every {@link JavaVoid}.
    */
   @Override
   int hashCode();
}
