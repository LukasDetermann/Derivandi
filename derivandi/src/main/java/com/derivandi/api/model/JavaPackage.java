package com.derivandi.api.model;

import com.derivandi.api.dsl.package_.PackageRenderable;

import java.util.List;
import java.util.Optional;

public interface JavaPackage
      extends JavaAnnotationable,
              JavaNameable,
              JavaQualifiedNameable,
              JavaModuleEnclosed,
              JavaDocumented,
              PackageRenderable
{
   /**
    * Compares this package with another package by qualified name and module.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this package's qualified name and module.
    */
   @Override
   int hashCode();

   /**
    * Unnamed packages are intend for small snips of code like jShell and not seen in regular projects
    */
   boolean isUnnamed();

   boolean isDeprecated();

   JavaOrigin getOrigin();

   List<JavaDeclared> getDeclared();

   Optional<JavaDeclared> getDeclared(String qualifiedName);

   default List<JavaAnnotation> getAnnotations()
   {
      return getDeclared().stream()
                          .filter(JavaAnnotation.class::isInstance)
                          .map(JavaAnnotation.class::cast)
                          .toList();
   }

   default Optional<JavaAnnotation> getAnnotation(String qualifiedName)
   {
      return getDeclared(qualifiedName).filter(JavaAnnotation.class::isInstance).map(JavaAnnotation.class::cast);
   }

   default List<JavaClass> getClasses()
   {
      return getDeclared().stream()
                          .filter(JavaClass.class::isInstance)
                          .map(JavaClass.class::cast)
                          .toList();
   }

   default Optional<JavaClass> getClass(String qualifiedName)
   {
      return getDeclared(qualifiedName).filter(JavaClass.class::isInstance).map(JavaClass.class::cast);
   }

   default List<JavaEnum> getEnums()
   {
      return getDeclared().stream()
                          .filter(JavaEnum.class::isInstance)
                          .map(JavaEnum.class::cast)
                          .toList();
   }

   default Optional<JavaEnum> getEnum(String qualifiedName)
   {
      return getDeclared(qualifiedName).filter(JavaEnum.class::isInstance).map(JavaEnum.class::cast);
   }

   default List<JavaInterface> getInterfaces()
   {
      return getDeclared().stream()
                          .filter(JavaInterface.class::isInstance)
                          .map(JavaInterface.class::cast)
                          .toList();
   }

   default Optional<JavaInterface> getInterface(String qualifiedName)
   {
      return getDeclared(qualifiedName).filter(JavaInterface.class::isInstance).map(JavaInterface.class::cast);
   }

   default List<JavaRecord> getRecords()
   {
      return getDeclared().stream()
                          .filter(JavaRecord.class::isInstance)
                          .map(JavaRecord.class::cast)
                          .toList();
   }

   default Optional<JavaRecord> getRecord(String qualifiedName)
   {
      return getDeclared(qualifiedName).filter(JavaRecord.class::isInstance).map(JavaRecord.class::cast);
   }
}
