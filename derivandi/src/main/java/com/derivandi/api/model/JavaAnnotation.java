package com.derivandi.api.model;

import com.derivandi.api.dsl.annotation.AnnotationRenderable;

public non-sealed interface JavaAnnotation
      extends JavaDeclared,
              JavaStaticModifiable,
              AnnotationRenderable
{
   /**
    * Compares this annotation type with another annotation by qualified name. Other declaration metadata is not
    * compared. Use {@link #isSameType(JavaType)} for compiler-level type comparison.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this annotation type's qualified name.
    */
   @Override
   int hashCode();
}
