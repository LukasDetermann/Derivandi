package com.derivandi.api.dsl.interface_;

import com.derivandi.api.dsl.TypeRenderable;
import com.derivandi.api.dsl.generic.GenericRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface InterfaceGenericStep
      extends InterfaceExtendsStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   InterfaceGenericStep genericDeclaration(String... genericDeclarations);

   @Contract(value = "_ -> new", pure = true)
   default InterfaceGenericStep genericDeclaration(GenericRenderable... genericDeclarations)
   {
      return genericDeclaration(Arrays.asList(genericDeclarations));
   }

   @Contract(value = "_ -> new", pure = true)
   InterfaceGenericStep genericDeclaration(List<? extends GenericRenderable> genericDeclarations);

   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   InterfaceGenericStep genericUsage(String... genericUsages);

   @Contract(value = "_ -> new", pure = true)
   default InterfaceGenericStep genericUsage(TypeRenderable... genericUsages)
   {
      return genericUsage(Arrays.asList(genericUsages));
   }

   @Contract(value = "_ -> new", pure = true)
   InterfaceGenericStep genericUsage(List<? extends TypeRenderable> genericUsages);
}
