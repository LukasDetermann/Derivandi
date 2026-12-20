package com.derivandi.api.dsl.record;

import com.derivandi.api.model.JavaModifier;
import org.jetbrains.annotations.Contract;

import java.util.Set;

public interface RecordModifierStep
      extends RecordNameStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   RecordModifierStep modifier(String... modifiers);

   @Contract(value = "_ -> new", pure = true)
   default RecordModifierStep modifier(JavaModifier... modifiers)
   {
      return modifier(Set.of(modifiers));
   }

   @Contract(value = "_ -> new", pure = true)
   RecordModifierStep modifier(Set<JavaModifier> modifiers);

   @Contract(value = " -> new", pure = true)
   RecordModifierStep public_();

   @Contract(value = " -> new", pure = true)
   RecordModifierStep protected_();

   @Contract(value = " -> new", pure = true)
   RecordModifierStep private_();

   @Contract(value = " -> new", pure = true)
   RecordModifierStep final_();

   @Contract(value = " -> new", pure = true)
   RecordModifierStep static_();

   @Contract(value = " -> new", pure = true)
   RecordModifierStep strictfp_();
}
