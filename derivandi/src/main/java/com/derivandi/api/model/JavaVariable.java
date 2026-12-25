package com.derivandi.api.model;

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
    * Returns whether this variable's type is a subtype of the given type. For example, a {@code String} parameter is
    * a subtype of {@link CharSequence}:
    * {@snippet class = "com.derivandi.structure.VariableJavadocTest" region = "JavaVariable.isSubtypeOf"}
    * The input source is:
    * {@snippet class = "com.derivandi.structure.VariableJavadocTest" region = "JavaVariable.isSubtypeOf.source"}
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