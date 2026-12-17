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

   /// is this the default value specified in the annotation?
   boolean isDefault();

   Optional<? extends Object> getExplicitValue();

   non-sealed interface StringValue
         extends JavaAnnotationValue,
                 JavaNestedAnnotationValue.StringValue
   {
      @Override
      String getValue();

      @Override
      Optional<String> getExplicitValue();
   }

   non-sealed interface BooleanValue
         extends JavaAnnotationValue,
                 JavaNestedAnnotationValue.BooleanValue
   {
      @Override
      Boolean getValue();

      @Override
      Optional<Boolean> getExplicitValue();
   }

   non-sealed interface ByteValue
         extends JavaAnnotationValue,
                 JavaNestedAnnotationValue.ByteValue
   {
      @Override
      Byte getValue();

      @Override
      Optional<Byte> getExplicitValue();
   }

   non-sealed interface ShortValue
         extends JavaAnnotationValue,
                 JavaNestedAnnotationValue.ShortValue
   {
      @Override
      Short getValue();

      @Override
      Optional<Short> getExplicitValue();
   }

   non-sealed interface IntegerValue
         extends JavaAnnotationValue,
                 JavaNestedAnnotationValue.IntegerValue
   {
      @Override
      Integer getValue();

      @Override
      Optional<Integer> getExplicitValue();
   }

   non-sealed interface LongValue
         extends JavaAnnotationValue,
                 JavaNestedAnnotationValue.LongValue
   {
      @Override
      Long getValue();

      @Override
      Optional<Long> getExplicitValue();
   }

   non-sealed interface CharacterValue
         extends JavaAnnotationValue,
                 JavaNestedAnnotationValue.CharacterValue
   {
      @Override
      Character getValue();

      @Override
      Optional<Character> getExplicitValue();
   }

   non-sealed interface FloatValue
         extends JavaAnnotationValue,
                 JavaNestedAnnotationValue.FloatValue
   {
      @Override
      Float getValue();

      @Override
      Optional<Float> getExplicitValue();
   }

   non-sealed interface DoubleValue
         extends JavaAnnotationValue,
                 JavaNestedAnnotationValue.DoubleValue
   {
      @Override
      Double getValue();

      @Override
      Optional<Double> getExplicitValue();
   }

   non-sealed interface TypeValue
         extends JavaAnnotationValue,
                 JavaNestedAnnotationValue.TypeValue
   {
      @Override
      JavaType getValue();

      @Override
      Optional<JavaType> getExplicitValue();
   }

   non-sealed interface EnumValue
         extends JavaAnnotationValue,
                 JavaNestedAnnotationValue.EnumValue
   {
      @Override
      JavaEnumConstant getValue();

      @Override
      Optional<JavaEnumConstant> getExplicitValue();
   }

   non-sealed interface AnnotationUsageValue
         extends JavaAnnotationValue,
                 JavaNestedAnnotationValue.AnnotationUsageValue
   {
      @Override
      JavaAnnotationUsage getValue();

      @Override
      Optional<JavaAnnotationUsage> getExplicitValue();
   }

   non-sealed interface Values<T extends JavaNestedAnnotationValue>
         extends JavaAnnotationValue,
                 JavaNestedAnnotationValue.Values<T>
   {
      @Override
      List<T> getValue();

      @Override
      Optional<List<T>> getExplicitValue();
   }
}
