package com.derivandi.api.dsl.enum_;

import com.derivandi.api.model.JavaModifier;
import org.jetbrains.annotations.Contract;

import java.util.Set;

public interface EnumModifierStep
      extends EnumNameStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   EnumModifierStep modifier(String... modifiers);

   @Contract(value = "_ -> new", pure = true)
   default EnumModifierStep modifier(JavaModifier... modifiers)
   {
      return modifier(Set.of(modifiers));
   }

   @Contract(value = "_ -> new", pure = true)
   EnumModifierStep modifier(Set<JavaModifier> modifiers);

   @Contract(value = " -> new", pure = true)
   EnumModifierStep public_();

   @Contract(value = " -> new", pure = true)
   EnumModifierStep protected_();

   @Contract(value = " -> new", pure = true)
   EnumModifierStep private_();

   @Contract(value = " -> new", pure = true)
   EnumModifierStep static_();

   @Contract(value = " -> new", pure = true)
   EnumModifierStep strictfp_();
}
