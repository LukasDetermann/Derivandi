package com.derivandi.api.dsl.generic;

import org.jetbrains.annotations.Contract;

public interface GenericNameStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   GenericExtendsStep name(String name);
}
