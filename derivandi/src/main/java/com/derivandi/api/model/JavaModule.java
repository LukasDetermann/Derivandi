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

   default JavaDeclared getDeclaredOrThrow(String qualifiedName)
   {
      return getDeclared(qualifiedName).orElseThrow();
   }

   default List<JavaAnnotationable> getAnnotations()
   {
      return getDeclared().stream()
                          .filter(JavaAnnotation.class::isInstance)
                          .map(JavaAnnotationable.class::cast)
                          .toList();
   }

   default Optional<JavaAnnotation> getAnnotation(String qualifiedName)
   {
      return getDeclared(qualifiedName).map(JavaAnnotation.class::cast);
   }

   default JavaAnnotation getAnnotationOrThrow(String qualifiedName)
   {
      return ((JavaAnnotation) getDeclaredOrThrow(qualifiedName));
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
      return getDeclared(qualifiedName).map(JavaClass.class::cast);
   }

   default JavaClass getClassOrThrow(String qualifiedName)
   {
      return ((JavaClass) getDeclaredOrThrow(qualifiedName));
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
      return getDeclared(qualifiedName).map(JavaEnum.class::cast);
   }

   default JavaEnum getEnumOrThrow(String qualifiedName)
   {
      return ((JavaEnum) getDeclaredOrThrow(qualifiedName));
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
      return getDeclared(qualifiedName).map(JavaInterface.class::cast);
   }

   default JavaInterface getInterfaceOrThrow(String qualifiedName)
   {
      return ((JavaInterface) getDeclaredOrThrow(qualifiedName));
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
      return getDeclared(qualifiedName).map(JavaRecord.class::cast);
   }

   default JavaRecord getRecordOrThrow(String qualifiedName)
   {
      return ((JavaRecord) getDeclaredOrThrow(qualifiedName));
   }
}
