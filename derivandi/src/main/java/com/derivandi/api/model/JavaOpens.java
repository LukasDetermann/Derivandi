package com.derivandi.api.model;

import com.derivandi.api.dsl.opens.OpensRenderable;

import java.util.List;

/**
 * Allows reflection access to {@link #getPackage()} for {@link #getTargetModules()} or {@link #toAll()}
 */
non-sealed public interface JavaOpens
      extends JavaDirective,
              OpensRenderable
{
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
