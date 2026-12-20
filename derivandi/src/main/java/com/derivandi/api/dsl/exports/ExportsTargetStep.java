package com.derivandi.api.dsl.exports;

import com.derivandi.api.dsl.module.ModuleRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface ExportsTargetStep
      extends ExportsRenderable
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ExportsTargetStep to(String... moduleNames);

   @Contract(value = "_ -> new", pure = true)
   default ExportsTargetStep to(ModuleRenderable... modules)
   {
      return to(Arrays.asList(modules));
   }

   @Contract(value = "_ -> new", pure = true)
   ExportsTargetStep to(List<? extends ModuleRenderable> modules);
}
