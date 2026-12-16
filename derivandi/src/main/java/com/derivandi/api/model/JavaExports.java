package com.derivandi.api.model;

import com.derivandi.api.dsl.exports.ExportsRenderable;

import java.util.List;

/**
 * Exports a {@link #getPackage()} to {@link #getTargetModules()} or {@link #toAll()}
 */
non-sealed public interface JavaExports
      extends JavaDirective,
              ExportsRenderable
{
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
