package com.derivandi.api.model;

import java.util.List;
import java.util.Optional;

/// anything that can be annotated
public interface JavaAnnotationable
{
   /// returns all annotations. Annotations on parentClasses are included when they are annotated with {@link java.lang.annotation.Inherited}
   List<JavaAnnotationUsage> getAnnotationUsages();

   default List<JavaAnnotationUsage> getUsagesOf(JavaAnnotation annotation)
   {
      return getAnnotationUsages().stream()
                                  .filter(usage -> usage.getAnnotation().equals(annotation))
                                  .toList();
   }

   default List<JavaAnnotationUsage> getUsagesOf(String annotation)
   {
      return getAnnotationUsages().stream()
                                  .filter(usage -> usage.getAnnotation().getQualifiedName().equals(annotation))
                                  .toList();
   }

   default Optional<JavaAnnotationUsage> getFirstUsageOf(JavaAnnotation annotation)
   {
      return getUsagesOf(annotation).stream().findFirst();
   }

   default Optional<JavaAnnotationUsage> getFirstUsageOf(String annotation)
   {
      return getUsagesOf(annotation).stream().findFirst();
   }

   default JavaAnnotationUsage getFirstUsageOfOrThrow(JavaAnnotation annotation)
   {
      return getFirstUsageOf(annotation).orElseThrow(IllegalArgumentException::new);
   }

   default JavaAnnotationUsage getFirstUsageOfOrThrow(String annotation)
   {
      return getFirstUsageOf(annotation).orElseThrow(IllegalArgumentException::new);
   }

   default boolean isAnnotatedWith(JavaAnnotation annotation)
   {
      return getAnnotationUsages().stream()
                                  .map(JavaAnnotationUsage::getAnnotation)
                                  .anyMatch(annotation1 -> annotation1.equals(annotation));
   }

   default boolean isAnnotatedWith(String annotation)
   {
      return getAnnotationUsages().stream()
                                  .map(JavaAnnotationUsage::getAnnotation)
                                  .anyMatch(annotation1 -> annotation1.getQualifiedName().equals(annotation));
   }

   /// returns all direkt annotations
   ///
   /// @see #getAnnotationUsages()
   List<JavaAnnotationUsage> getDirectAnnotationUsages();

   default List<JavaAnnotationUsage> getDirectUsagesOf(JavaAnnotation annotation)
   {
      return getDirectAnnotationUsages().stream()
                                        .filter(usage -> usage.getAnnotation().equals(annotation))
                                        .toList();
   }

   default List<JavaAnnotationUsage> getDirectUsagesOf(String annotation)
   {
      return getDirectAnnotationUsages().stream()
                                        .filter(usage -> usage.getAnnotation().getQualifiedName().equals(annotation))
                                        .toList();
   }

   default Optional<JavaAnnotationUsage> getFirstDirectUsageOf(JavaAnnotation annotation)
   {
      return getDirectAnnotationUsages().stream()
                                        .filter(usage -> usage.getAnnotation().equals(annotation))
                                        .findFirst();
   }

   default Optional<JavaAnnotationUsage> getFirstDirectUsageOf(String annotation)
   {
      return getDirectAnnotationUsages().stream()
                                        .filter(usage -> usage.getAnnotation().getQualifiedName().equals(annotation))
                                        .findFirst();
   }

   default JavaAnnotationUsage getFirstDirectUsageOfOrThrow(JavaAnnotation annotation)
   {
      return getFirstDirectUsageOf(annotation).orElseThrow();
   }

   default JavaAnnotationUsage getFirstDirectUsageOfOrThrow(String annotation)
   {
      return getFirstDirectUsageOf(annotation).orElseThrow();
   }

   default boolean isDirectlyAnnotatedWith(JavaAnnotation annotation)
   {
      return getDirectAnnotationUsages().stream()
                                        .map(JavaAnnotationUsage::getAnnotation)
                                        .anyMatch(annotation1 -> annotation1.equals(annotation));
   }

   default boolean isDirectlyAnnotatedWith(String annotation)
   {
      return getDirectAnnotationUsages().stream()
                                        .map(JavaAnnotationUsage::getAnnotation)
                                        .anyMatch(annotation1 -> annotation1.getQualifiedName().equals(annotation));
   }
}
