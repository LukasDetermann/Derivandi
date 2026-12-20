package com.derivandi.api.dsl.class_;

import com.derivandi.api.dsl.interface_.InterfaceRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface ClassImplementsStep
      extends ClassPermitsStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ClassImplementsStep implements_(String... interfaces);

   @Contract(value = "_ -> new", pure = true)
   default ClassImplementsStep implements_(InterfaceRenderable... interfaces)
   {
      return implements_(Arrays.asList(interfaces));
   }

   @Contract(value = "_ -> new", pure = true)
   ClassImplementsStep implements_(List<? extends InterfaceRenderable> interfaces);
}