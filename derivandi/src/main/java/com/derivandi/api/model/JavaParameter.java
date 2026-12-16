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
    * {@link List#of(Object[])}
    */
   boolean isVarArgs();

   @Override
   JavaExecutable getSurrounding();
}
