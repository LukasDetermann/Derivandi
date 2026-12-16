package com.derivandi.api.adapter;

import com.derivandi.api.model.JavaVoid;
import com.derivandi.internal.model.VoidImpl;

import javax.lang.model.type.NoType;

public class VoidAdapter
{
   private final JavaVoid aVoid;

   VoidAdapter(JavaVoid aVoid)
   {
      this.aVoid = aVoid;
   }

   public NoType toNoType()
   {
      //noinspection OverlyStrongTypeCast
      return ((VoidImpl) aVoid).getMirror();
   }
}
