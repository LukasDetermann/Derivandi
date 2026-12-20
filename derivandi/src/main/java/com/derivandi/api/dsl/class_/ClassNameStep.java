package com.derivandi.api.dsl.class_;

import org.jetbrains.annotations.Contract;

public interface ClassNameStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ClassGenericStep name(String name);
}
