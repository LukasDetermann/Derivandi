package com.derivandi.api.dsl.generic;

import com.derivandi.api.dsl.interface_.InterfaceRenderable;
import org.jetbrains.annotations.Contract;

public interface GenericAndExtendsStep
      extends GenericRenderable
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   GenericAndExtendsStep extends_(String bound);

   @Contract(value = "_ -> new", pure = true)
   GenericAndExtendsStep extends_(InterfaceRenderable bound);
}
