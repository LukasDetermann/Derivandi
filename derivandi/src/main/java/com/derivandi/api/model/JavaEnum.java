package com.derivandi.api.model;

import com.derivandi.api.dsl.enum_.EnumRenderable;

import java.util.List;
import java.util.Optional;

public non-sealed interface JavaEnum
      extends JavaDeclared,
              JavaStaticModifiable,
              EnumRenderable
{
   /**
    * Compares this enum type with another enum by qualified name. Other declaration metadata is not compared.
    * Use {@link #isSameType(JavaType)} for compiler-level type comparison.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this enum's qualified name.
    */
   @Override
   int hashCode();

   List<JavaConstructor> getConstructors();

   List<JavaEnumConstant> getEnumConstants();

   default Optional<JavaEnumConstant> getEnumConstant(String simpleName)
   {
      return getEnumConstants().stream().filter(field -> field.getName().equals(simpleName)).findFirst();
   }
}
