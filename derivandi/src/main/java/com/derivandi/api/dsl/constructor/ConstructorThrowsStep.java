package com.derivandi.api.dsl.constructor;

import com.derivandi.api.dsl.ThrownTypeRenderable;
import org.jetbrains.annotations.Contract;

import java.util.List;

public interface ConstructorThrowsStep
      extends ConstructorBodyStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ConstructorThrowsStep throws_(String... exception);

   @Contract(value = "_ -> new", pure = true)
   ConstructorThrowsStep throws_(ThrownTypeRenderable... exception);

   @Contract(value = "_ -> new", pure = true)
   ConstructorThrowsStep throws_(List<? extends ThrownTypeRenderable> exception);
}
