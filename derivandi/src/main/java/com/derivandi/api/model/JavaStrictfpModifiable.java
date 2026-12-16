package com.derivandi.api.model;

import static com.derivandi.api.model.JavaModifier.STRICTFP;

public interface JavaStrictfpModifiable
      extends JavaModifiable
{
   default boolean isStrictfp()
   {
      return hasModifier(STRICTFP);
   }
}
