package com.derivandi.api.model;

import com.derivandi.api.dsl.constructor.ConstructorRenderable;

public non-sealed interface JavaConstructor
      extends JavaExecutable,
              JavaAccessModifiable,
              ConstructorRenderable
{

   boolean isCompact();

   boolean isCanonical();
}
