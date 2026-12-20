package com.derivandi.api.dsl.enum_;

import com.derivandi.api.dsl.interface_.InterfaceRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface EnumImplementsStep
      extends EnumEnumConstantStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   EnumImplementsStep implements_(String... interfaces);

   @Contract(value = "_ -> new", pure = true)
   default EnumImplementsStep implements_(InterfaceRenderable... interfaces)
   {
      return implements_(Arrays.asList(interfaces));
   }

   @Contract(value = "_ -> new", pure = true)
   EnumImplementsStep implements_(List<? extends InterfaceRenderable> interfaces);
}