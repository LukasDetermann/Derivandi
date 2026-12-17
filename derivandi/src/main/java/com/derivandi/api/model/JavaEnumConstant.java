package com.derivandi.api.model;

import com.derivandi.api.dsl.enum_constant.EnumConstantRenderable;

public non-sealed interface JavaEnumConstant
      extends JavaVariable,
              EnumConstantRenderable
{
   /**
    * Compares this enum constant with another enum constant by name, type, and modifiers.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this enum constant's name, type, and modifiers.
    */
   @Override
   int hashCode();

   JavaEnum getSurrounding();
}
