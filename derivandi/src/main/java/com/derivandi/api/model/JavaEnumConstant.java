package com.derivandi.api.model;

import com.derivandi.api.dsl.enum_constant.EnumConstantRenderable;

public non-sealed interface JavaEnumConstant
      extends JavaVariable,
              EnumConstantRenderable
{
   @Override
   JavaEnum getSurrounding();
}
