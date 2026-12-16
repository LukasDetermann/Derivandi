package com.derivandi.api.adapter;

import com.derivandi.api.model.JavaExports;
import com.derivandi.internal.directive.ExportsImpl;

import javax.lang.model.element.ModuleElement;

public class ExportsAdapter
{
   private final JavaExports exports;

   ExportsAdapter(JavaExports exports)
   {
      this.exports = exports;
   }

   public ModuleElement.ExportsDirective toExportsDirective()
   {
      return ((ExportsImpl) exports).getMirror();
   }
}
