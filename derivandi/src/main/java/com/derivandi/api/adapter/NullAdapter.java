package com.derivandi.api.adapter;

import com.derivandi.api.model.JavaNull;
import com.derivandi.internal.model.NullImpl;

import javax.lang.model.type.NullType;

public class NullAdapter
{
   private final JavaNull aNull;

   NullAdapter(JavaNull aNull)
   {
      this.aNull = aNull;
   }

   public NullType toNullType()
   {
      //noinspection OverlyStrongTypeCast
      return ((NullImpl) aNull).getMirror();
   }
}
