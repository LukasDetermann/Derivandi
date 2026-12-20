package com.derivandi.api.dsl.field;

import com.derivandi.api.model.JavaModifier;
import org.jetbrains.annotations.Contract;

import java.util.Set;

public interface FieldModifierStep
      extends FieldTypeStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   FieldModifierStep modifier(String... modifiers);

   @Contract(value = "_ -> new", pure = true)
   default FieldModifierStep modifier(JavaModifier... modifiers)
   {
      return modifier(Set.of(modifiers));
   }

   @Contract(value = "_ -> new", pure = true)
   FieldModifierStep modifier(Set<JavaModifier> modifiers);

   @Contract(value = " -> new", pure = true)
   FieldModifierStep public_();

   @Contract(value = " -> new", pure = true)
   FieldModifierStep protected_();

   @Contract(value = " -> new", pure = true)
   FieldModifierStep private_();

   @Contract(value = " -> new", pure = true)
   FieldModifierStep final_();

   @Contract(value = " -> new", pure = true)
   FieldModifierStep static_();

   @Contract(value = " -> new", pure = true)
   FieldModifierStep strictfp_();

   @Contract(value = " -> new", pure = true)
   FieldModifierStep transient_();

   @Contract(value = " -> new", pure = true)
   FieldModifierStep volatile_();
}
