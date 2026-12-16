package com.derivandi.api.model;

import com.derivandi.api.dsl.enum_constant.EnumConstantRenderable;

non-sealed public interface JavaEnumConstant
      extends JavaVariable,
              EnumConstantRenderable
{
   @Override
   JavaEnum getSurrounding();
}
