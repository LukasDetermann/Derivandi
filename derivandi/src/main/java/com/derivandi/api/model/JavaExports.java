package com.derivandi.api.model;

import com.derivandi.api.dsl.exports.ExportsRenderable;

import java.util.List;

/**
 * Exports a {@link #getPackage()} to {@link #getTargetModules()} or {@link #toAll()}
 */
public non-sealed interface JavaExports
      extends JavaDirective,
              ExportsRenderable
{
   /**
    * Compares this export with another export by package and target modules.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on package and target modules.
    */
   @Override
   int hashCode();

   /**
    * packages to export to every module in {@link #getTargetModules()} or all if the list is empty
    */
   JavaPackage getPackage();

   /**
    * The list of modules the package is exported to. or all if the list is empty
    */
   List<JavaModule> getTargetModules();

   boolean toAll();
}
