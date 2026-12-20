package com.derivandi.api.dsl.module;


import org.jetbrains.annotations.Contract;

public interface ModuleCopyrightHeaderStep
      extends ModuleJavaDocStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ModuleJavaDocStep copyright(String copyrightHeader);
}
