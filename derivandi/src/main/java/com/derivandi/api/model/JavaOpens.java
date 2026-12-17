package com.derivandi.api.model;

import com.derivandi.api.dsl.opens.OpensRenderable;

import java.util.List;

/**
 * Allows reflection access to {@link #getPackage()} for {@link #getTargetModules()} or {@link #toAll()}
 */
public non-sealed interface JavaOpens
      extends JavaDirective,
              OpensRenderable
{
   /**
    * Compares this open directive with another directive by package and target modules.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on package and target modules.
    */
   @Override
   int hashCode();

   /**
    * the package to be accessed by reflection
    */
   JavaPackage getPackage();

   /**
    * Modules allowed to access {@link #getPackage()} or {@link #toAll()} if the list is empty
    */
   List<JavaModule> getTargetModules();

   boolean toAll();
}
