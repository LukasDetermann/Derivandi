package com.derivandi.api.model;

public interface JavaAbstractModifiable
      extends JavaModifiable
{
   default boolean isAbstract()
   {
      return hasModifier(JavaModifier.ABSTRACT);
   }
}
