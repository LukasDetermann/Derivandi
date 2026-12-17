package com.derivandi.api.model;

import com.derivandi.api.dsl.result.ResultRenderable;

public interface JavaResult
      extends JavaAnnotationable,
              ResultRenderable
{
   /**
    * Compares this result with another result by type.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this result's type.
    */
   @Override
   int hashCode();

   JavaType getType();
}
