package com.derivandi.api.adapter;

import com.derivandi.api.model.JavaDeclared;
import com.derivandi.internal.model.DeclaredImpl;

import javax.lang.model.element.TypeElement;
import javax.lang.model.type.DeclaredType;

public class DeclaredAdapter
{
   private final JavaDeclared declared;

   DeclaredAdapter(JavaDeclared declared)
   {
      this.declared = declared;
   }

   public DeclaredType toDeclaredType()
   {
      //noinspection OverlyStrongTypeCast
      return ((DeclaredImpl) declared).getMirror();
   }

   public TypeElement toTypeElement()
   {
      return ((DeclaredImpl) declared).getElement();
   }
}
