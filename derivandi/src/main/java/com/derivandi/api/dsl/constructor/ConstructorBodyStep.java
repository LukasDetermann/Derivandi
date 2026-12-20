package com.derivandi.api.dsl.constructor;

import org.jetbrains.annotations.Contract;

public interface ConstructorBodyStep
      extends ConstructorRenderable
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ConstructorRenderable body(String body);
}
