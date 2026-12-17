package com.derivandi.api.model;

public non-sealed interface JavaNull
      extends JavaType
{
   /**
    * Compares this null type as equal to any other {@link JavaNull}.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns the same hash code for every {@link JavaNull}.
    */
   @Override
   int hashCode();
}
