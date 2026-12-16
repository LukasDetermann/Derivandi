package com.derivandi.api.adapter;

import com.derivandi.api.model.JavaType;
import com.derivandi.internal.model.TypeImpl;

import javax.lang.model.type.TypeMirror;

public class TypeAdapter
{
   private final JavaType type;

   TypeAdapter(JavaType type)
   {
      this.type = type;
   }

   public TypeMirror toTypeMirror()
   {
      //noinspection unchecked
      return ((TypeImpl<TypeMirror>) type).getMirror();
   }
}
