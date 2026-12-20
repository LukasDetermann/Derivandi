package com.derivandi.api.dsl.module;

import org.jetbrains.annotations.Contract;

public interface ModuleNameStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ModuleRequiresStep name(String name);
}
