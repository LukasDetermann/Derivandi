package com.derivandi.api.model;

import com.derivandi.api.dsl.enum_.EnumRenderable;

import java.util.List;

non-sealed public interface JavaEnum
      extends JavaDeclared,
              JavaStaticModifiable,
              EnumRenderable
{
   List<JavaConstructor> getConstructors();

   List<JavaEnumConstant> getEnumConstants();

   default JavaEnumConstant getEnumConstantOrThrow(String simpleName)
   {
      return getEnumConstants().stream().filter(field -> field.getName().equals(simpleName)).findAny().orElseThrow();
   }
}
