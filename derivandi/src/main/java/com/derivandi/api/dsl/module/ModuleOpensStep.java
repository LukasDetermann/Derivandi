package com.derivandi.api.dsl.module;

import com.derivandi.api.dsl.opens.OpensRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface ModuleOpensStep
      extends ModuleUsesStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ModuleOpensStep opens(String... opens);

   @Contract(value = "_ -> new", pure = true)
   default ModuleOpensStep opens(OpensRenderable... opens)
   {
      return opens(Arrays.asList(opens));
   }

   @Contract(value = "_ -> new", pure = true)
   ModuleOpensStep opens(List<? extends OpensRenderable> opens);
}
