package com.derivandi.api.dsl.class_;

import com.derivandi.api.model.JavaModifier;
import org.jetbrains.annotations.Contract;

import java.util.Set;

public interface ClassModifierStep
      extends ClassNameStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ClassModifierStep modifier(String... modifiers);

   @Contract(value = "_ -> new", pure = true)
   default ClassModifierStep modifier(JavaModifier... modifiers)
   {
      return modifier(Set.of(modifiers));
   }

   @Contract(value = "_ -> new", pure = true)
   ClassModifierStep modifier(Set<JavaModifier> modifiers);

   @Contract(value = " -> new", pure = true)
   ClassModifierStep abstract_();

   @Contract(value = " -> new", pure = true)
   ClassModifierStep public_();

   @Contract(value = " -> new", pure = true)
   ClassModifierStep protected_();

   @Contract(value = " -> new", pure = true)
   ClassModifierStep private_();

   @Contract(value = " -> new", pure = true)
   ClassModifierStep final_();

   @Contract(value = " -> new", pure = true)
   ClassModifierStep sealed();

   @Contract(value = " -> new", pure = true)
   ClassModifierStep nonSealed();

   @Contract(value = " -> new", pure = true)
   ClassModifierStep static_();

   @Contract(value = " -> new", pure = true)
   ClassModifierStep strictfp_();
}
