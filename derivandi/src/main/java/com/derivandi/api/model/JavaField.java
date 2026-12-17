package com.derivandi.api.model;

import com.derivandi.api.dsl.field.FieldRenderable;

import java.util.Optional;

public non-sealed interface JavaField
      extends JavaVariable,
              JavaAccessModifiable,
              JavaFinalModifiable,
              JavaStaticModifiable,
              FieldRenderable

{
   /**
    * Compares this field with another field by name, type, and modifiers.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this field's name, type, and modifiers.
    */
   @Override
   int hashCode();

   boolean isConstant();

   /// String or primitive value of final fields no enums
   Optional<Object> getConstantValue();

   JavaDeclared getSurrounding();
}
