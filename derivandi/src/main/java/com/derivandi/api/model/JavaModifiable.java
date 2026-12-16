package com.derivandi.api.model;

import java.util.Set;

public interface JavaModifiable
{
   Set<JavaModifier> getModifiers();

   default boolean hasModifier(JavaModifier modifier)
   {
      return getModifiers().contains(modifier);
   }
}
