package com.derivandi.api.model;

import com.derivandi.api.dsl.annotation_value.AnnotationValueRenderable;

import java.util.List;
import java.util.Optional;

public sealed interface JavaAnnotationValue
      extends AnnotationValueRenderable
{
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

   Object getValue();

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

   default List<JavaAnnotationValue> asValues() throws IllegalStateException
   {
      throw new IllegalStateException();
   }

   /// is this the default value specified in the annotation?
   boolean isDefault();

   Optional<? extends Object> getExplicitValue();

   non-sealed interface StringValue
         extends JavaAnnotationValue
   {
      @Override
      String getValue();

      @Override
      Optional<String> getExplicitValue();
   }

   non-sealed interface BooleanValue
         extends JavaAnnotationValue
   {
      @Override
      Boolean getValue();

      @Override
      Optional<Boolean> getExplicitValue();
   }

   non-sealed interface ByteValue
         extends JavaAnnotationValue
   {
      @Override
      Byte getValue();

      @Override
      Optional<Byte> getExplicitValue();
   }

   non-sealed interface ShortValue
         extends JavaAnnotationValue
   {
      @Override
      Short getValue();

      @Override
      Optional<Short> getExplicitValue();
   }

   non-sealed interface IntegerValue
         extends JavaAnnotationValue
   {
      @Override
      Integer getValue();

      @Override
      Optional<Integer> getExplicitValue();
   }

   non-sealed interface LongValue
         extends JavaAnnotationValue
   {
      @Override
      Long getValue();

      @Override
      Optional<Long> getExplicitValue();
   }

   non-sealed interface CharacterValue
         extends JavaAnnotationValue
   {
      @Override
      Character getValue();

      @Override
      Optional<Character> getExplicitValue();
   }

   non-sealed interface FloatValue
         extends JavaAnnotationValue
   {
      @Override
      Float getValue();

      @Override
      Optional<Float> getExplicitValue();
   }

   non-sealed interface DoubleValue
         extends JavaAnnotationValue
   {
      @Override
      Double getValue();

      @Override
      Optional<Double> getExplicitValue();
   }

   non-sealed interface TypeValue
         extends JavaAnnotationValue
   {
      @Override
      JavaType getValue();

      @Override
      Optional<JavaType> getExplicitValue();
   }

   non-sealed interface EnumValue
         extends JavaAnnotationValue
   {
      @Override
      JavaEnumConstant getValue();

      @Override
      Optional<JavaEnumConstant> getExplicitValue();
   }

   non-sealed interface AnnotationUsageValue
         extends JavaAnnotationValue
   {
      @Override
      JavaAnnotationUsage getValue();

      @Override
      Optional<JavaAnnotationUsage> getExplicitValue();
   }

   non-sealed interface Values<T extends JavaAnnotationValue>
         extends JavaAnnotationValue
   {
      @Override
      List<T> getValue();

      @Override
      Optional<List<T>> getExplicitValue();
   }
}
