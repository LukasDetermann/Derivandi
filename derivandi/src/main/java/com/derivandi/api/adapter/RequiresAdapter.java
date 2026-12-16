package com.derivandi.api.adapter;

import com.derivandi.api.model.JavaRequires;
import com.derivandi.internal.directive.RequiresImpl;

import javax.lang.model.element.ModuleElement;

public class RequiresAdapter
{
   private final JavaRequires requires;

   RequiresAdapter(JavaRequires requires)
   {
      this.requires = requires;
   }

   public ModuleElement.RequiresDirective toRequiresDirective()
   {
      return ((RequiresImpl) requires).getMirror();
   }
}
