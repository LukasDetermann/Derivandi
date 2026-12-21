package com.derivandi.api.dsl.method;

import com.derivandi.api.dsl.ThrownTypeRenderable;
import org.jetbrains.annotations.Contract;

import java.util.List;

public interface MethodThrowsStep
      extends MethodBodyStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   MethodThrowsStep throws_(String... exception);

   @Contract(value = "_ -> new", pure = true)
   MethodThrowsStep throws_(ThrownTypeRenderable... exception);

   @Contract(value = "_ -> new", pure = true)
   MethodThrowsStep throws_(List<? extends ThrownTypeRenderable> exception);
}
