package com.derivandi.api.adapter;

import com.derivandi.api.model.JavaWildcard;
import com.derivandi.internal.model.WildcardImpl;

import javax.lang.model.type.WildcardType;

public class WildcardAdapter
{
   private final JavaWildcard wildcard;

   WildcardAdapter(JavaWildcard wildcard)
   {
      this.wildcard = wildcard;
   }

   public WildcardType toWildcardType()
   {
      //noinspection OverlyStrongTypeCast
      return ((WildcardImpl) wildcard).getMirror();
   }
}
