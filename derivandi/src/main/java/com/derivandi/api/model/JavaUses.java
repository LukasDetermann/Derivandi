package com.derivandi.api.model;

import com.derivandi.api.dsl.uses.UsesRenderable;

/**
 * Uses a Service of another module
 *
 * @see JavaProvides
 */
non-sealed public interface JavaUses
      extends JavaDirective,
              UsesRenderable
{
   JavaDeclared getService();
}
