package com.derivandi.api.dsl.enum_;

import org.jetbrains.annotations.Contract;

public interface EnumNameStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   EnumImplementsStep name(String name);
}
