package com.derivandi.api.model;

import com.derivandi.api.dsl.annotation_usage.AnnotationUsageRenderable;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/// {@link JavaAnnotation} represents an annotation declaration; this interface represents a use of that annotation on a program element.
/// For example, the following reads the value of an annotation applied to a class:
/// {@snippet class = "com.derivandi.type.AnnotationUsageTest" region = "JavaAnnotationUsage.example"}
/// The source being inspected is:
/// {@snippet class = "com.derivandi.type.AnnotationUsageTest" region = "JavaAnnotationUsage.source"}
public interface JavaAnnotationUsage
      extends AnnotationUsageRenderable
{
   JavaOrigin getOrigin();

   JavaAnnotation getAnnotation();

   Map<JavaMethod, JavaAnnotationValue<Object>> getValues();

   /**
    * Returns the value of the given annotation method.
    *
    * @return the value, or empty if the method is not present
    */
   default Optional<JavaAnnotationValue<Object>> getValue(JavaMethod javaMethod)
   {
      return Optional.ofNullable(getValues().get(javaMethod));
   }

   /**
    * Returns the value of the named annotation method.
    *
    * @return the value, or empty if the method is not present
    */
   default Optional<JavaAnnotationValue<Object>> getValue(String methodName)
   {
      return getValues().entrySet()
                        .stream()
                        .filter(entry -> entry.getKey().getName().equals(methodName))
                        .map(Map.Entry::getValue)
                        .findFirst();
   }

   /**
    * Returns the string value of the given annotation method.
    *
    * @return the string value, or empty if the method is not present
    */
   default Optional<String> getStringValue(JavaMethod javaMethod)
   {
      return getValue(javaMethod).filter(JavaAnnotationValue.StringValue.class::isInstance).map(JavaAnnotationValue::asString);
   }

   /**
    * Returns the string value of the named annotation method.
    *
    * @return the string value, or empty if the method is not present
    */
   default Optional<String> getStringValue(String methodName)
   {
      return getValue(methodName).filter(JavaAnnotationValue.StringValue.class::isInstance).map(JavaAnnotationValue::asString);
   }

   /**
    * Returns the boolean value of the given annotation method.
    *
    * @return the boolean value, or empty if the method is not present
    */
   default Optional<Boolean> getBooleanValue(JavaMethod javaMethod)
   {
      return getValue(javaMethod).filter(JavaAnnotationValue.BooleanValue.class::isInstance).map(JavaAnnotationValue::asBoolean);
   }

   /**
    * Returns the boolean value of the named annotation method.
    *
    * @return the boolean value, or empty if the method is not present
    */
   default Optional<Boolean> getBooleanValue(String methodName)
   {
      return getValue(methodName).filter(JavaAnnotationValue.BooleanValue.class::isInstance).map(JavaAnnotationValue::asBoolean);
   }

   /**
    * Returns the byte value of the given annotation method.
    *
    * @return the byte value, or empty if the method is not present
    */
   default Optional<Byte> getByteValue(JavaMethod javaMethod)
   {
      return getValue(javaMethod).filter(JavaAnnotationValue.ByteValue.class::isInstance).map(JavaAnnotationValue::asByte);
   }

   /**
    * Returns the byte value of the named annotation method.
    *
    * @return the byte value, or empty if the method is not present
    */
   default Optional<Byte> getByteValue(String methodName)
   {
      return getValue(methodName).filter(JavaAnnotationValue.ByteValue.class::isInstance).map(JavaAnnotationValue::asByte);
   }

   /**
    * Returns the short value of the given annotation method.
    *
    * @return the short value, or empty if the method is not present
    */
   default Optional<Short> getShortValue(JavaMethod javaMethod)
   {
      return getValue(javaMethod).filter(JavaAnnotationValue.ShortValue.class::isInstance).map(JavaAnnotationValue::asShort);
   }

   /**
    * Returns the short value of the named annotation method.
    *
    * @return the short value, or empty if the method is not present
    */
   default Optional<Short> getShortValue(String methodName)
   {
      return getValue(methodName).filter(JavaAnnotationValue.ShortValue.class::isInstance).map(JavaAnnotationValue::asShort);
   }

   /**
    * Returns the integer value of the given annotation method.
    *
    * @return the integer value, or empty if the method is not present
    */
   default Optional<Integer> getIntValue(JavaMethod javaMethod)
   {
      return getValue(javaMethod).filter(JavaAnnotationValue.IntegerValue.class::isInstance).map(JavaAnnotationValue::asInt);
   }

   /**
    * Returns the integer value of the named annotation method.
    *
    * @return the integer value, or empty if the method is not present
    */
   default Optional<Integer> getIntValue(String methodName)
   {
      return getValue(methodName).filter(JavaAnnotationValue.IntegerValue.class::isInstance).map(JavaAnnotationValue::asInt);
   }

   /**
    * Returns the long value of the given annotation method.
    *
    * @return the long value, or empty if the method is not present
    */
   default Optional<Long> getLongValue(JavaMethod javaMethod)
   {
      return getValue(javaMethod).filter(JavaAnnotationValue.LongValue.class::isInstance).map(JavaAnnotationValue::asLong);
   }

   /**
    * Returns the long value of the named annotation method.
    *
    * @return the long value, or empty if the method is not present
    */
   default Optional<Long> getLongValue(String methodName)
   {
      return getValue(methodName).filter(JavaAnnotationValue.LongValue.class::isInstance).map(JavaAnnotationValue::asLong);
   }

   /**
    * Returns the character value of the given annotation method.
    *
    * @return the character value, or empty if the method is not present
    */
   default Optional<Character> getCharValue(JavaMethod javaMethod)
   {
      return getValue(javaMethod).filter(JavaAnnotationValue.CharacterValue.class::isInstance).map(JavaAnnotationValue::asChar);
   }

   /**
    * Returns the character value of the named annotation method.
    *
    * @return the character value, or empty if the method is not present
    */
   default Optional<Character> getCharValue(String methodName)
   {
      return getValue(methodName).filter(JavaAnnotationValue.CharacterValue.class::isInstance).map(JavaAnnotationValue::asChar);
   }

   /**
    * Returns the float value of the given annotation method.
    *
    * @return the float value, or empty if the method is not present
    */
   default Optional<Float> getFloatValue(JavaMethod javaMethod)
   {
      return getValue(javaMethod).filter(JavaAnnotationValue.FloatValue.class::isInstance).map(JavaAnnotationValue::asFloat);
   }

   /**
    * Returns the float value of the named annotation method.
    *
    * @return the float value, or empty if the method is not present
    */
   default Optional<Float> getFloatValue(String methodName)
   {
      return getValue(methodName).filter(JavaAnnotationValue.FloatValue.class::isInstance).map(JavaAnnotationValue::asFloat);
   }

   /**
    * Returns the double value of the given annotation method.
    *
    * @return the double value, or empty if the method is not present
    */
   default Optional<Double> getDoubleValue(JavaMethod javaMethod)
   {
      return getValue(javaMethod).filter(JavaAnnotationValue.DoubleValue.class::isInstance).map(JavaAnnotationValue::asDouble);
   }

   /**
    * Returns the double value of the named annotation method.
    *
    * @return the double value, or empty if the method is not present
    */
   default Optional<Double> getDoubleValue(String methodName)
   {
      return getValue(methodName).filter(JavaAnnotationValue.DoubleValue.class::isInstance).map(JavaAnnotationValue::asDouble);
   }

   /**
    * Returns the type value of the given annotation method.
    *
    * @return the type value, or empty if the method is not present
    */
   default Optional<JavaType> getTypeValue(JavaMethod javaMethod)
   {
      return getValue(javaMethod).filter(JavaAnnotationValue.TypeValue.class::isInstance).map(JavaAnnotationValue::asType);
   }

   /**
    * Returns the type value of the named annotation method.
    *
    * @return the type value, or empty if the method is not present
    */
   default Optional<JavaType> getTypeValue(String methodName)
   {
      return getValue(methodName).filter(JavaAnnotationValue.TypeValue.class::isInstance).map(JavaAnnotationValue::asType);
   }

   /**
    * Returns the enum constant value of the given annotation method.
    *
    * @return the enum constant value, or empty if the method is not present
    */
   default Optional<JavaEnumConstant> getEnumConstantValue(JavaMethod javaMethod)
   {
      return getValue(javaMethod).filter(JavaAnnotationValue.EnumValue.class::isInstance).map(JavaAnnotationValue::asEnumConstant);
   }

   /**
    * Returns the enum constant value of the named annotation method.
    *
    * @return the enum constant value, or empty if the method is not present
    */
   default Optional<JavaEnumConstant> getEnumConstantValue(String methodName)
   {
      return getValue(methodName).filter(JavaAnnotationValue.EnumValue.class::isInstance).map(JavaAnnotationValue::asEnumConstant);
   }

   /**
    * Returns the nested annotation usage of the given annotation method.
    *
    * @return the nested annotation usage, or empty if the method is not present
    */
   default Optional<JavaAnnotationUsage> getAnnotationUsageValue(JavaMethod javaMethod)
   {
      return getValue(javaMethod).filter(JavaAnnotationValue.AnnotationUsageValue.class::isInstance).map(JavaAnnotationValue::asAnnotationUsage);
   }

   /**
    * Returns the nested annotation usage of the named annotation method.
    *
    * @return the nested annotation usage, or empty if the method is not present
    */
   default Optional<JavaAnnotationUsage> getAnnotationUsageValue(String methodName)
   {
      return getValue(methodName).filter(JavaAnnotationValue.AnnotationUsageValue.class::isInstance).map(JavaAnnotationValue::asAnnotationUsage);
   }

   /**
    * Returns the value list of the given annotation method.
    *
    * @return the value list, or empty if the method is not present
    */
   default Optional<List<JavaAnnotationValue<Object>>> getValuesValue(JavaMethod javaMethod)
   {
      return getValue(javaMethod).filter(JavaAnnotationValue.Values.class::isInstance).map(JavaAnnotationValue::asValues);
   }

   /**
    * Returns the value list of the named annotation method.
    *
    * @return the value list, or empty if the method is not present
    */
   default Optional<List<JavaAnnotationValue<Object>>> getValuesValue(String methodName)
   {
      return getValue(methodName).filter(JavaAnnotationValue.Values.class::isInstance).map(JavaAnnotationValue::asValues);
   }

   /**
    * Compares this annotation usage with another usage by annotation and values.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this usage's annotation and values.
    */
   @Override
   int hashCode();
}
