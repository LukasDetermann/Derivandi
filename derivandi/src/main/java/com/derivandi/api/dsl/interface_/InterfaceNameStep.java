package com.derivandi.api.dsl.interface_;

import org.jetbrains.annotations.Contract;

public interface InterfaceNameStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   InterfaceGenericStep name(String name);
}
