package com.derivandi.api.model;

import java.util.Collection;

public sealed interface JavaVariable
      extends JavaAnnotationable,
              JavaDocumented,
              JavaNameable,
              JavaModuleEnclosed,
              JavaModifiable
      permits JavaEnumConstant,
              JavaField,
              JavaParameter {
   /**
    * Compares this variable with another variable by name, type, and modifiers.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this variable's name, type, and modifiers.
    */
   @Override
   int hashCode();

   /**
    * returns true if this can be cast to that.
    * This can be useful if you want to check if a type implements for example a
    * {@link Collection} {@code typeToTest.erasure().isSubtypeOf(context.getDeclared("java.util.Collection").orElseThrow().erasure())}
    */
   boolean isSubtypeOf(JavaType type);

   /**
    * Equivalent to {@link #isSubtypeOf(JavaType)} except for primitives.
    * if one is a primitive and the other is not it tries to convert them
    */
   boolean isAssignableFrom(JavaType type);

   JavaVariableType getType();

   boolean isDeprecated();

   JavaOrigin getOrigin();
}