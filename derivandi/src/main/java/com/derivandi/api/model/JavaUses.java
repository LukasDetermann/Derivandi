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
   /**
    * Compares this uses directive with another directive by service.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on service.
    */
   @Override
   int hashCode();

   JavaDeclared getService();
}
