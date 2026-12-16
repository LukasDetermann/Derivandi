package com.derivandi.api.model;

import com.derivandi.api.dsl.enum_.EnumRenderable;

import java.util.List;
import java.util.Optional;

public non-sealed interface JavaEnum
      extends JavaDeclared,
              JavaStaticModifiable,
              EnumRenderable
{
   List<JavaConstructor> getConstructors();

   List<JavaEnumConstant> getEnumConstants();

   default Optional<JavaEnumConstant> getEnumConstant(String simpleName)
   {
      return getEnumConstants().stream().filter(field -> field.getName().equals(simpleName)).findFirst();
   }
}
