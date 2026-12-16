package com.derivandi.api.adapter;

import com.derivandi.api.model.JavaUses;
import com.derivandi.internal.directive.UsesImpl;

import javax.lang.model.element.ModuleElement;

public class UsesAdapter
{
   private final JavaUses uses;

   UsesAdapter(JavaUses uses)
   {
      this.uses = uses;
   }

   public ModuleElement.UsesDirective toUsesDirective()
   {
      return ((UsesImpl) uses).getMirror();
   }
}
