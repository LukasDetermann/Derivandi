package com.derivandi.api.model;

public enum JavaOrigin
{
   SOURCE_DECLARED,
   LANGUAGE_REQUIRED,
   COMPILER_GENERATED;

   public boolean isDeclared() {
      return this != COMPILER_GENERATED;
   }
}
