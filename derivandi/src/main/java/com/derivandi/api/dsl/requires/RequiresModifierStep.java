package com.derivandi.api.dsl.requires;

import org.jetbrains.annotations.Contract;

public interface RequiresModifierStep
      extends RequiresNameStep
{
   @Contract(value = " -> new", pure = true)
   RequiresModifierStep transitive();

   @Contract(value = " -> new", pure = true)
   RequiresModifierStep static_();
}
