package com.derivandi.api.model;

import com.derivandi.api.dsl.provides.ProvidesRenderable;

import java.util.List;

/**
 * Provides a {@link #getService()} to other modules internally using {@link #getImplementations()}
 *
 * @see JavaUses
 */
public non-sealed interface JavaProvides
      extends JavaDirective,
              ProvidesRenderable
{
   /**
    * Compares this provide directive with another directive by service and implementations.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on service and implementations.
    */
   @Override
   int hashCode();

   /**
    * a service to provide to other modules
    */
   JavaDeclared getService();

   /**
    * Implementations of the provided service
    */
   List<JavaDeclared> getImplementations();
}
