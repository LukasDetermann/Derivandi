package com.derivandi.api.model;

import java.util.Collection;
import java.util.Optional;

/**
 * {@snippet id = "test":
 *  List<? extends Number>//@highlight substring="? extends Number"
 * }
 * or
 * {@snippet :
 *  List<? super Number>//@highlight substring="? super Number"
 * }
 */
public non-sealed interface JavaWildcard
      extends JavaType,
              JavaErasable
{
   /**
    * Compares this wildcard type with another wildcard by comparing their extends and super bounds.
    * Use {@link #isSameType(JavaType)} for compiler-level type comparison.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this wildcard's extends and super bounds.
    */
   @Override
   int hashCode();

   /**
    * {@snippet :
    *  List<? extends Number>//@highlight substring="? extends Number"* }
    */
   Optional<JavaType> getExtends();

   /**
    * {@snippet :
    *  List<? super Number>//@highlight substring="? super Number"
    * }
    */
   Optional<JavaType> getSuper();

   /**
    * {@snippet class = "com.derivandi.javadoc.WildcardTest" region = "Wildcard.contains"}
    */
   boolean contains(JavaReferenceType referenceType);

   /**
    * Information regarding generics is lost after the compilation. For Example {@code List<String>} becomes {@code List}. This method Does the same.
    * This can be useful if you want to check if a derivandi implements for example {@link Collection}
    * {@code typeToTest.erasure().isSubtypeOf(context.getDeclared("java.util.Collection").orElseThrow().erasure())}
    * <p>
    * for {@link JavaWildcard}s this means for example {@code ? extends java.lang.Number} -&gt; {@code java.lang.Number}
    */
   @Override
   JavaErasable erasure();
}
