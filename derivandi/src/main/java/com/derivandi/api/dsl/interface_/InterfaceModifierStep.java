package com.derivandi.api.dsl.interface_;

import com.derivandi.api.model.JavaModifier;
import org.jetbrains.annotations.Contract;

import java.util.Set;

public interface InterfaceModifierStep
      extends InterfaceNameStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   InterfaceModifierStep modifier(String... modifiers);

   @Contract(value = "_ -> new", pure = true)
   default InterfaceModifierStep modifier(JavaModifier... modifiers)
   {
      return modifier(Set.of(modifiers));
   }

   @Contract(value = "_ -> new", pure = true)
   InterfaceModifierStep modifier(Set<JavaModifier> modifiers);

   @Contract(value = " -> new", pure = true)
   InterfaceModifierStep abstract_();

   @Contract(value = " -> new", pure = true)
   InterfaceModifierStep public_();

   @Contract(value = " -> new", pure = true)
   InterfaceModifierStep protected_();

   @Contract(value = " -> new", pure = true)
   InterfaceModifierStep private_();

   @Contract(value = " -> new", pure = true)
   InterfaceModifierStep sealed();

   @Contract(value = " -> new", pure = true)
   InterfaceModifierStep nonSealed();

   @Contract(value = " -> new", pure = true)
   InterfaceModifierStep static_();

   @Contract(value = " -> new", pure = true)
   InterfaceModifierStep strictfp_();
}
