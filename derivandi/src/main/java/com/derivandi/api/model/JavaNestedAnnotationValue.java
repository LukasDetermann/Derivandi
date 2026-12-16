package com.derivandi.api.model;

import com.derivandi.api.dsl.annotation_value.AnnotationValueRenderable;

import java.util.List;

/// Lets say an Annotation has a List<String> as its value.
/// That would be modeled as `JavaAnnotationValue.Values<JavaNestedAnnotationValue.StringValue>`
/// The List has may have a default Value. The Strings do not.
/// This Type represents the Strings.
public sealed interface JavaNestedAnnotationValue
      extends AnnotationValueRenderable
{
   Object getValue();

   non-sealed interface StringValue
         extends JavaNestedAnnotationValue
   {
      @Override
      String getValue();
   }

   non-sealed interface BooleanValue
         extends JavaNestedAnnotationValue
   {
      @Override
      Boolean getValue();
   }

   non-sealed interface ByteValue
         extends JavaNestedAnnotationValue
   {
      @Override
      Byte getValue();
   }

   non-sealed interface ShortValue
         extends JavaNestedAnnotationValue
   {
      @Override
      Short getValue();
   }

   non-sealed interface IntegerValue
         extends JavaNestedAnnotationValue
   {
      @Override
      Integer getValue();
   }

   non-sealed interface LongValue
         extends JavaNestedAnnotationValue
   {
      @Override
      Long getValue();
   }

   non-sealed interface CharacterValue
         extends JavaNestedAnnotationValue
   {
      @Override
      Character getValue();
   }

   non-sealed interface FloatValue
         extends JavaNestedAnnotationValue
   {
      @Override
      Float getValue();
   }

   non-sealed interface DoubleValue
         extends JavaNestedAnnotationValue
   {
      @Override
      Double getValue();
   }

   non-sealed interface TypeValue
         extends JavaNestedAnnotationValue
   {
      @Override
      JavaType getValue();
   }

   non-sealed interface EnumValue
         extends JavaNestedAnnotationValue
   {
      @Override
      JavaEnumConstant getValue();
   }

   non-sealed interface AnnotationUsageValue
         extends JavaNestedAnnotationValue
   {
      @Override
      JavaAnnotationUsage getValue();
   }

   non-sealed interface Values<T extends JavaNestedAnnotationValue>
         extends JavaNestedAnnotationValue
   {
      @Override
      List<T> getValue();
   }
}
