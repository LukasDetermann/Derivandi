package com.derivandi.api.dsl.enum_constant;

import org.jetbrains.annotations.Contract;

public interface EnumConstantBodyStep
      extends EnumConstantRenderable
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   EnumConstantRenderable body(String body);
}
