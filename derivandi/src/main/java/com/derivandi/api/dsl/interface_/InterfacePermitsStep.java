package com.derivandi.api.dsl.interface_;

import com.derivandi.api.dsl.declared.DeclaredRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface InterfacePermitsStep
      extends InterfaceBodyStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   InterfacePermitsStep permits(String... declared);

   @Contract(value = "_ -> new", pure = true)
   default InterfacePermitsStep permits(DeclaredRenderable... declared)
   {
      return permits(Arrays.asList(declared));
   }

   @Contract(value = "_ -> new", pure = true)
   InterfacePermitsStep permits(List<? extends DeclaredRenderable> declared);
}