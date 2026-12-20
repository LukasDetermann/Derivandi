package com.derivandi.api.dsl.method;

import com.derivandi.api.model.JavaModifier;
import org.jetbrains.annotations.Contract;

import java.util.Set;

public interface MethodModifierStep
      extends MethodGenericStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   MethodModifierStep modifier(String... modifiers);

   @Contract(value = "_ -> new", pure = true)
   default MethodModifierStep modifier(JavaModifier... modifiers)
   {
      return modifier(Set.of(modifiers));
   }

   @Contract(value = "_ -> new", pure = true)
   MethodModifierStep modifier(Set<JavaModifier> modifiers);

   @Contract(value = " -> new", pure = true)
   MethodModifierStep abstract_();

   @Contract(value = " -> new", pure = true)
   MethodModifierStep public_();

   @Contract(value = " -> new", pure = true)
   MethodModifierStep protected_();

   @Contract(value = " -> new", pure = true)
   MethodModifierStep private_();

   @Contract(value = " -> new", pure = true)
   MethodModifierStep default_();

   @Contract(value = " -> new", pure = true)
   MethodModifierStep final_();

   @Contract(value = " -> new", pure = true)
   MethodModifierStep native_();

   @Contract(value = " -> new", pure = true)
   MethodModifierStep static_();

   @Contract(value = " -> new", pure = true)
   MethodModifierStep strictfp_();
}