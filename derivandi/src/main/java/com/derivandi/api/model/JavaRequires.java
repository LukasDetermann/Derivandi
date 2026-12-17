package com.derivandi.api.model;

import com.derivandi.api.dsl.requires.RequiresRenderable;

/**
 * Dependency on another Module
 */
public non-sealed interface JavaRequires
      extends JavaDirective,
              RequiresRenderable
{
   /**
    * Compares this requirement with another requirement by static, transitive, and dependency.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on static, transitive, and dependency.
    */
   @Override
   int hashCode();

   /**
    * The dependent module is required at compile time and optional at runtime
    */
   boolean isStatic();

   /**
    * Marks transitive Dependencies.
    * Let's say A depends on B
    * and B depends transitive on C.
    * In this case A also depends on C. This is needed when B exposes C
    */
   boolean isTransitive();

   JavaModule getDependency();
}
