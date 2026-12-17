package com.derivandi.api.model;

import com.derivandi.api.dsl.module.ModuleRenderable;

import java.util.List;
import java.util.Optional;

public interface JavaModule
      extends JavaAnnotationable,
              JavaNameable,
              JavaQualifiedNameable,
              JavaDocumented,
              ModuleRenderable
{
   /**
    * Compares this module with another module by qualified name.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this module's qualified name.
    */
   @Override
   int hashCode();

   List<JavaPackage> getPackages();

   /**
    * can everybody use reflection on this module?
    */
   boolean isOpen();

   boolean isUnnamed();

   boolean isAutomatic();

   boolean isDeprecated();

   JavaOrigin getOrigin();

   /**
    * Relations between modules
    */
   List<JavaDirective> getDirectives();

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
