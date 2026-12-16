package com.derivandi.api.model;

import com.derivandi.api.dsl.constructor.ConstructorRenderable;

non-sealed public interface JavaConstructor
      extends JavaExecutable,
              JavaAccessModifiable,
              ConstructorRenderable
{

   boolean isCompact();

   boolean isCanonical();
}
