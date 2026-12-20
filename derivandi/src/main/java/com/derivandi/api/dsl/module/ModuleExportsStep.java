package com.derivandi.api.dsl.module;

import com.derivandi.api.dsl.exports.ExportsRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface ModuleExportsStep
      extends ModuleOpensStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ModuleExportsStep exports(String... exports);

   @Contract(value = "_ -> new", pure = true)
   default ModuleExportsStep exports(ExportsRenderable... exports)
   {
      return exports(Arrays.asList(exports));
   }

   @Contract(value = "_ -> new", pure = true)
   ModuleExportsStep exports(List<? extends ExportsRenderable> exports);
}
