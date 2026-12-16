package com.derivandi.api.model;

import com.derivandi.api.dsl.provides.ProvidesRenderable;

import java.util.List;

/**
 * Provides a {@link #getService()} to other modules internally using {@link #getImplementations()}
 *
 * @see JavaUses
 */
non-sealed public interface JavaProvides
      extends JavaDirective,
              ProvidesRenderable
{
   /**
    * a service to provide to other modules
    */
   JavaDeclared getService();

   /**
    * Implementations of the provided service
    */
   List<JavaDeclared> getImplementations();
}
