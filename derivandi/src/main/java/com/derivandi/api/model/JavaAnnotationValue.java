package com.derivandi.api.model;

import com.derivandi.api.dsl.annotation_value.AnnotationValueRenderable;

import java.util.List;
import java.util.Optional;

public sealed interface JavaAnnotationValue<T>
      extends AnnotationValueRenderable
{
   T getValue();

   /// was this value explicitly used?
   boolean isExplicit();

   /// returns the value explicitly written in the souce, if present
   Optional<T> getExplicitValue();

   /**
    * Compares this annotation value with another annotation value by value.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this annotation value.
    */
   @Override
   int hashCode();

   default String asString() throws IllegalStateException
   {
      throw new IllegalStateException();
   }

   default boolean asBoolean() throws IllegalStateException
   {
      throw new IllegalStateException();
   }

   default byte asByte() throws IllegalStateException
   {
      throw new IllegalStateException();
   }

   default short asShort() throws IllegalStateException
   {
      throw new IllegalStateException();
   }

   default int asInt() throws IllegalStateException
   {
      throw new IllegalStateException();
   }

   default long asLong() throws IllegalStateException
   {
      throw new IllegalStateException();
   }

   default char asChar() throws IllegalStateException
   {
      throw new IllegalStateException();
   }

   default float asFloat() throws IllegalStateException
   {
      throw new IllegalStateException();
   }

   default double asDouble() throws IllegalStateException
   {
      throw new IllegalStateException();
   }

   default JavaType asType() throws IllegalStateException
   {
      throw new IllegalStateException();
   }

   default JavaEnumConstant asEnumConstant() throws IllegalStateException
   {
      throw new IllegalStateException();
   }

   default JavaAnnotationUsage asAnnotationUsage() throws IllegalStateException
   {
      throw new IllegalStateException();
   }

   default List<JavaAnnotationValue<Object>> asValues() throws IllegalStateException
   {
      throw new IllegalStateException();
   }

   non-sealed interface StringValue
         extends JavaAnnotationValue<String> {}

   non-sealed interface BooleanValue
         extends JavaAnnotationValue<Boolean> {}

   non-sealed interface ByteValue
         extends JavaAnnotationValue<Byte> {}

   non-sealed interface ShortValue
         extends JavaAnnotationValue<Short> {}

   non-sealed interface IntegerValue
         extends JavaAnnotationValue<Integer> {}

   non-sealed interface LongValue
         extends JavaAnnotationValue<Long> {}

   non-sealed interface CharacterValue
         extends JavaAnnotationValue<Character> {}

   non-sealed interface FloatValue
         extends JavaAnnotationValue<Float> {}

   non-sealed interface DoubleValue
         extends JavaAnnotationValue<Double> {}

   non-sealed interface TypeValue
         extends JavaAnnotationValue<JavaType> {}

   non-sealed interface EnumValue
         extends JavaAnnotationValue<JavaEnumConstant> {}

   non-sealed interface AnnotationUsageValue
         extends JavaAnnotationValue<JavaAnnotationUsage> {}

   non-sealed interface Values<T extends JavaAnnotationValue<Object>>
         extends JavaAnnotationValue<List<T>> {}
}
