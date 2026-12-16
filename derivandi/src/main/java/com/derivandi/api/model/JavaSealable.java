package com.derivandi.api.model;

import static com.derivandi.api.model.JavaModifier.NON_SEALED;
import static com.derivandi.api.model.JavaModifier.SEALED;

public interface JavaSealable
      extends JavaModifiable
{
   default boolean isSealed()
   {
      return hasModifier(SEALED);
   }

   default boolean isNonSealed()
   {
      return hasModifier(NON_SEALED);
   }
}
