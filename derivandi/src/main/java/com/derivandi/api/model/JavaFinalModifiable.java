package com.derivandi.api.model;

import static com.derivandi.api.model.JavaModifier.FINAL;

public interface JavaFinalModifiable
      extends JavaModifiable
{
   default boolean isFinal()
   {
      return hasModifier(FINAL);
   }
}
