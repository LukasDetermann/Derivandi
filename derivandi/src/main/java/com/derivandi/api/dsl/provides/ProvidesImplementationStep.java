package com.derivandi.api.dsl.provides;

import com.derivandi.api.dsl.declared.DeclaredRenderable;
import org.jetbrains.annotations.Contract;

import java.util.List;

public interface ProvidesImplementationStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ProvidesAdditionalImplementationStep with(String... implementationName);

   @Contract(value = "_ -> new", pure = true)
   ProvidesAdditionalImplementationStep with(DeclaredRenderable... implementation);

   @Contract(value = "_ -> new", pure = true)
   ProvidesAdditionalImplementationStep with(List<? extends DeclaredRenderable> implementation);
}
