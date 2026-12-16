package com.derivandi.api.adapter;

import com.derivandi.api.model.JavaProvides;
import com.derivandi.internal.directive.ProvidesImpl;

import javax.lang.model.element.ModuleElement;

public class ProvidesAdapter
{
   private final JavaProvides provides;

   ProvidesAdapter(JavaProvides provides) {this.provides = provides;}

   public ModuleElement.ProvidesDirective toProvidesDirective()
   {
      return ((ProvidesImpl) provides).getMirror();
   }
}
