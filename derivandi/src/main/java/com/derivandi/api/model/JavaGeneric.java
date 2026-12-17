package com.derivandi.api.model;

import com.derivandi.api.dsl.generic.GenericRenderable;

import java.util.List;
import java.util.Optional;

/**
 * represents the generic parameter at a class, method, constructor etc.
 */
public non-sealed interface JavaGeneric
      extends JavaReferenceType,
              JavaAnnotationable,
              JavaNameable,
              JavaErasable,
              GenericRenderable
{
   /**
    * Compares this generic type with another generic type by name and bounds. The enclosing declaration is not
    * compared. Use {@link #isSameType(JavaType)} for compiler-level type comparison.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this generic type's name and bounds.
    */
   @Override
   int hashCode();

   JavaType getBound();

   /**
    * {@snippet :
    * T extends Collection & Serializable//@highlight substring="Collection & Serializable"
    * }
    */
   List<JavaType> getBounds();

   List<JavaInterface> getAdditionalBounds();

   /// Can not be declared in java normal java code. some results of [JavaClass#capture()] can create a [JavaGeneric] with a super type
   Optional<JavaType> getSuper();

   /**
    * returns the class, method constructor etc. this is the generic for
    */
   Object getEnclosing();

   JavaOrigin getOrigin();

   /**
    * Information regarding generics is lost after the compilation. For Example {@code List<String>} becomes {@code List}. This method Does the same.
    * This can be useful if you want to check if a derivandi implements for example {@link java.util.Collection}
    * {@code typeToTest.erasure().isSubtypeOf(context.getDeclared("java.util.Collection").orElseThrow().erasure())}
    * <p>
    * for {@link JavaGeneric}s this means for example {@code T extends Number} -&gt; {@code Number}
    */
   @Override
   JavaGeneric erasure();
}
