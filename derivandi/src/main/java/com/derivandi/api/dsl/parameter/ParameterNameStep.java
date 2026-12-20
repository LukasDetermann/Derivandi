package com.derivandi.api.dsl.parameter;

import org.jetbrains.annotations.Contract;

public interface ParameterNameStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ParameterVarargsStep name(String name);
}
