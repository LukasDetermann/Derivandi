package com.derivandi.api.dsl.field;

import org.jetbrains.annotations.Contract;

public interface FieldNameStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   FieldInitializationStep name(String name);
}
