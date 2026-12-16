package com.derivandi.api.model;

import com.derivandi.api.dsl.uses.UsesRenderable;

/**
 * Uses a Service of another module
 *
 * @see JavaProvides
 */
public non-sealed interface JavaUses
      extends JavaDirective,
              UsesRenderable
{
   JavaDeclared getService();
}
