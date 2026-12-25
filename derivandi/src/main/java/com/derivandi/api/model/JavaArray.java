package com.derivandi.api.model;

import com.derivandi.api.dsl.array.ArrayRenderable;

import java.util.List;

public non-sealed interface JavaArray
      extends JavaErasable,
              JavaReferenceType,
              ArrayRenderable
{
   /**
    * Compares this array type with another array by comparing their component types.
    * Use {@link #isSameType(JavaType)} for compiler-level type comparison.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this array's component type.
    */
   @Override
   int hashCode();

   /**
    * returns true if this can be cast to that.
    * This can be useful if you want to check if a type implements for example a
    * {@link java.util.Collection} {@snippet class = "com.derivandi.javadoc.GenericUsageTest" region = "GenericUsage.isSubtypeOf"}
    */
   boolean isSubtypeOf(JavaType type);

   /**
    * {@snippet :
    *  String[]//@highlight substring="String"
    * }
    */
   JavaType getComponentType();

   /**
    * returns Object[] for declared Arrays and an {@link JavaGeneric} with bounds of {@code java.io.Serializable&java.lang.Cloneable}
    * for primitive Arrays
    */
   List<JavaType> getDirectSuperTypes();

   /**
    * Returns an array type with this array as its component. For example, a {@code String[]} becomes a {@code String[][]}:
    * {@snippet class = "com.derivandi.type.ArrayTest" region = "JavaArray.asArray"}
    */
   JavaArray asArray();

   JavaWildcard asExtendsWildcard();

   JavaWildcard asSuperWildcard();

   /**
    * Returns this array with its component type erased. For example, an array of an unbounded type variable erases to
    * {@code Object[]}:
    * {@snippet class = "com.derivandi.type.ArrayTest" region = "JavaArray.erasure"}
    * The input source is:
    * {@snippet class = "com.derivandi.type.ArrayTest" region = "JavaArray.erasure.source"}
    */
   @Override
   JavaArray erasure();
}
