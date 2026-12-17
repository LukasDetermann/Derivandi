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
    * String[] -&gt; String[][]
    */
   JavaArray asArray();

   JavaWildcard asExtendsWildcard();

   JavaWildcard asSuperWildcard();

   /**
    * Information regarding generics is lost after the compilation. For Example {@code List<String>} becomes {@code List}. This method Does the same.
    * This can be useful if you want to check if a derivandi implements for example {@link java.util.Collection}
    * {@code typeToTest.erasure().isSubtypeOf(context.getDeclared("java.util.Collection").orElseThrow().erasure())}
    * <p>
    * for {@link JavaArray}s this means for example {@code T[]} -&gt; {@code java.lang.Object[]}
    */
   @Override
   JavaArray erasure();
}
