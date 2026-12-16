package com.derivandi.api.model;

import static com.derivandi.api.model.JavaModifier.NATIVE;

public interface JavaNativeModifiable
      extends JavaModifiable
{
   default boolean isNative()
   {
      return hasModifier(NATIVE);
   }
}
