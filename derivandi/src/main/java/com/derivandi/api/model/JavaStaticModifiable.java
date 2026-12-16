package com.derivandi.api.model;

import static com.derivandi.api.model.JavaModifier.STATIC;

public interface JavaStaticModifiable
      extends JavaModifiable
{
   default boolean isStatic()
   {
      return hasModifier(STATIC);
   }
}
