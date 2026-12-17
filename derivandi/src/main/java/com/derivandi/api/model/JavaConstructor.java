package com.derivandi.api.model;

import com.derivandi.api.dsl.constructor.ConstructorRenderable;

public non-sealed interface JavaConstructor
      extends JavaExecutable,
              JavaAccessModifiable,
              ConstructorRenderable
{
   /**
    * Compares this constructor with another constructor by name, parameters, and modifiers.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this constructor's name, parameter types, parameters, and modifiers.
    */
   @Override
   int hashCode();


   boolean isCompact();

   boolean isCanonical();
}
