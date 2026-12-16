package com.derivandi.api.adapter;

import com.derivandi.api.model.JavaPrimitive;
import com.derivandi.internal.model.PrimitiveImpl;

import javax.lang.model.type.PrimitiveType;

public class PrimitiveAdapter
{
   private final JavaPrimitive primitive;

   PrimitiveAdapter(JavaPrimitive primitive)
   {
      this.primitive = primitive;
   }

   public PrimitiveType toPrimitiveType()
   {
      //noinspection OverlyStrongTypeCast
      return ((PrimitiveImpl) primitive).getMirror();
   }
}
