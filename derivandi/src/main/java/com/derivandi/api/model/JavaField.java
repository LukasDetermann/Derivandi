package com.derivandi.api.model;

import com.derivandi.api.dsl.field.FieldRenderable;

import java.util.Optional;

non-sealed public interface JavaField
      extends JavaVariable,
              JavaAccessModifiable,
              JavaFinalModifiable,
              JavaStaticModifiable,
              FieldRenderable

{
   boolean isConstant();

   /// String or primitive value of final fields no enums
   Optional<Object> getConstantValue();

   /// String or primitive value of final fields no enums
   default Object getConstantValueOrThrow()
   {
      return getConstantValue().orElseThrow();
   }

   @Override
   JavaDeclared getSurrounding();
}
