package com.derivandi.api.model;

import com.derivandi.api.dsl.parameter.ParameterRenderable;

import java.util.List;

/// Parameter of a method or constructor
///
/// @see JavaExecutable#getParameters()
public non-sealed interface JavaParameter
      extends JavaVariable,
              JavaFinalModifiable,
              ParameterRenderable
{
   /**
    * Compares this parameter with another parameter by name, type, and modifiers.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this parameter's name, type, and modifiers.
    */
   @Override
   int hashCode();

   /**
    * {@link List#of(Object[])}
    */
   boolean isVarArgs();

   JavaExecutable getSurrounding();
}
