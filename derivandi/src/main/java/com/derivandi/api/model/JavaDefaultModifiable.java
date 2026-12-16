package com.derivandi.api.model;

import static com.derivandi.api.model.JavaModifier.DEFAULT;

public interface JavaDefaultModifiable
      extends JavaModifiable
{
   default boolean isDefault()
   {
      return hasModifier(DEFAULT);
   }
}
