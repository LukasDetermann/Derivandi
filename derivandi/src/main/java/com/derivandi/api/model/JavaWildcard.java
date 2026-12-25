package com.derivandi.api.model;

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
    * Returns the erasure of this wildcard's bound. For example, {@code ? extends Number} erases to {@link Number}:
    * {@snippet class = "com.derivandi.type.WildcardTest" region = "JavaWildcard.erasure"}
    * The input source is:
    * {@snippet class = "com.derivandi.type.WildcardTest" region = "JavaWildcard.erasure.source"}
    */
   @Override
   JavaErasable erasure();
}
