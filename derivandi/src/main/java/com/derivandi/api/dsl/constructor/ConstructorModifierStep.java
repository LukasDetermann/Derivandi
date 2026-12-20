package com.derivandi.api.dsl.constructor;

import com.derivandi.api.model.JavaModifier;
import org.jetbrains.annotations.Contract;

import java.util.Set;

public interface ConstructorModifierStep
      extends ConstructorGenericStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ConstructorModifierStep modifier(String... modifiers);

   @Contract(value = "_ -> new", pure = true)
   default ConstructorModifierStep modifier(JavaModifier... modifiers)
   {
      return modifier(Set.of(modifiers));
   }

   @Contract(value = "_ -> new", pure = true)
   ConstructorModifierStep modifier(Set<JavaModifier> modifiers);

   @Contract(value = " -> new", pure = true)
   ConstructorModifierStep public_();

   @Contract(value = " -> new", pure = true)
   ConstructorModifierStep protected_();

   @Contract(value = " -> new", pure = true)
   ConstructorModifierStep private_();
}
