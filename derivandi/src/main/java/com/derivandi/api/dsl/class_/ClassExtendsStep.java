package com.derivandi.api.dsl.class_;

import org.jetbrains.annotations.Contract;

public interface ClassExtendsStep
      extends ClassImplementsStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ClassImplementsStep extends_(String aClass);

   @Contract(value = "_ -> new", pure = true)
   ClassImplementsStep extends_(ClassRenderable aClass);
}
