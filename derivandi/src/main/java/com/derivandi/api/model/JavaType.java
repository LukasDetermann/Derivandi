package com.derivandi.api.model;

import com.derivandi.api.dsl.TypeRenderable;

public sealed interface JavaType
      extends TypeRenderable
      permits JavaNull,
              JavaVariableType,
              JavaVoid,
              JavaWildcard
{
   /**
    * type equals from the compiler perspective. for example ? does not equal ? for the compiler
    */
   boolean isSameType(JavaType type);
}
