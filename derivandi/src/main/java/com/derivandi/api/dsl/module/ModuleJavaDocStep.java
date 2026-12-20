package com.derivandi.api.dsl.module;

import org.jetbrains.annotations.Contract;

public interface ModuleJavaDocStep
      extends ModuleAnnotateStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ModuleAnnotateStep javadoc(String javadoc);
}
