package com.derivandi.api.dsl.provides;

import com.derivandi.api.dsl.declared.DeclaredRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface ProvidesAdditionalImplementationStep
      extends ProvidesRenderable,
              ProvidesImplementationStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ProvidesAdditionalImplementationStep with(String... implementationName);

   @Contract(value = "_ -> new", pure = true)
   default ProvidesAdditionalImplementationStep with(DeclaredRenderable... implementation)
   {
      return with(Arrays.asList(implementation));
   }

   @Contract(value = "_ -> new", pure = true)
   ProvidesAdditionalImplementationStep with(List<? extends DeclaredRenderable> implementation);
}