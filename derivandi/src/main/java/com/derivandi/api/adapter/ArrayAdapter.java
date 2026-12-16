package com.derivandi.api.adapter;

import com.derivandi.api.model.JavaArray;
import com.derivandi.internal.model.ArrayImpl;

import javax.lang.model.type.ArrayType;

public class ArrayAdapter
{
   private final JavaArray array;

   ArrayAdapter(JavaArray array)
   {
      this.array = array;
   }

   public ArrayType toArrayType()
   {
      //noinspection OverlyStrongTypeCast
      return ((ArrayImpl) array).getMirror();
   }
}
