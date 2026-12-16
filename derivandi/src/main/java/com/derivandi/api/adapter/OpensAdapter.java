package com.derivandi.api.adapter;

import com.derivandi.api.model.JavaOpens;
import com.derivandi.internal.directive.OpensImpl;

import javax.lang.model.element.ModuleElement;

public class OpensAdapter
{
   private final JavaOpens opens;

   OpensAdapter(JavaOpens opens)
   {
      this.opens = opens;
   }

   public ModuleElement.OpensDirective toOpensDirective()
   {
      return ((OpensImpl) opens).getMirror();
   }
}
