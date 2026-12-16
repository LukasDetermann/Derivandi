package com.derivandi.api.model;

import java.util.Collection;

sealed public interface JavaVariable
      extends JavaAnnotationable,
              JavaDocumented,
              JavaNameable,
              JavaModuleEnclosed,
              JavaModifiable
      permits JavaEnumConstant,
              JavaField,
              JavaParameter
{
   /**
    * returns true if this can be cast to that.
    * This can be useful if you want to check if a type implements for example a
    * {@link Collection} {@code typeToTest.erasure().isSubtypeOf(context.getDeclaredOrThrow("java.util.Collection").erasure())}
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

   /**
    * The {@link Object} surrounding this {@link JavaVariable}
    */
   Object getSurrounding();
}
