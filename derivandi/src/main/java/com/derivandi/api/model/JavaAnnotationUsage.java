package com.derivandi.api.model;

import com.derivandi.api.dsl.annotation_usage.AnnotationUsageRenderable;

import java.util.Map;
import java.util.Optional;

/// {@link JavaAnnotation} represents the java file for the java concept of an annotation. This on the other hand represents
/// a usage of such an annotation. like <br>
/// {@code @Documented("testValue) public class Test{ }}
public interface JavaAnnotationUsage
      extends AnnotationUsageRenderable
{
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

   Map<JavaMethod, JavaAnnotationValue> getValues();

   default Optional<JavaAnnotationValue> getValue(String methodName)
   {
      return getValues().entrySet()
                        .stream()
                        .filter(entry -> entry.getKey().getName().equals(methodName))
                        .map(Map.Entry::getValue)
                        .findFirst();
   }

   JavaOrigin getOrigin();

   JavaAnnotation getAnnotation();
}
