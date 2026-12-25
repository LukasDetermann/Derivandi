package com.derivandi.api.model;

import com.derivandi.api.dsl.declared.DeclaredRenderable;

import java.util.List;
import java.util.Optional;

/**
 * Anything that can be a file.
 */
public sealed interface JavaDeclared
      extends JavaReferenceType,
              JavaAnnotationable,
              JavaAccessModifiable,
              JavaStrictfpModifiable,
              JavaNameable,
              JavaQualifiedNameable,
              JavaModuleEnclosed,
              JavaDocumented,
              DeclaredRenderable
      permits JavaAnnotation,
              JavaClass,
              JavaEnum,
              JavaInterface,
              JavaRecord,
              JavaUnresolved
{
   /**
    * returns true if this can be cast to that.
    * This can be useful if you want to check if a type implements for example a {@link java.util.Collection}
    * {@snippet class = "com.derivandi.javadoc.GenericUsageTest" region = "GenericUsage.isSubtypeOf"}
    */
   boolean isSubtypeOf(JavaReferenceType referenceType);

   /**
    * is it an outer or inner class? etc.
    */
   JavaNestingKind getNesting();


   default Optional<JavaField> getField(String simpleName)
   {
      return getFields().stream().filter(field -> field.getName().equals(simpleName)).findFirst();
   }

   List<JavaField> getFields();

   default List<JavaMethod> getMethods(String simpleName)
   {
      return getMethods().stream().filter(field -> field.getName().equals(simpleName)).toList();
   }

   List<JavaMethod> getMethods();

   /**
    * returns the parentClass including interfaces
    */
   List<JavaDeclared> getDirectSuperTypes();

   /**
    * returns all distinct supertypes including interfaces in breadth-first order, preserving declaration order at each level
    */
   List<JavaDeclared> getSuperTypes();

   List<JavaInterface> getInterfaces();

   default Optional<JavaInterface> getInterface(String qualifiedName)
   {
      return getInterfaces().stream()
                            .filter(anInterface -> anInterface.getQualifiedName().equals(qualifiedName))
                            .findFirst();
   }

   List<JavaInterface> getDirectInterfaces();


   default Optional<JavaInterface> getDirectInterface(String qualifiedName)
   {
      return getDirectInterfaces().stream()
                                  .filter(anInterface -> anInterface.getQualifiedName().equals(qualifiedName))
                                  .findFirst();
   }

   JavaPackage getPackage();

   /**
    * part of the java language specification:
    * <p>
    * The binary name of a top level type is its canonical name. (qualified name)
    * The binary name of a member type consists of the binary name of its immediately enclosing type, followed by $, followed by the simple name of the member.
    */
   String getBinaryName();

   /**
    * Returns an array type with this declared type as its component. For example, {@link String} becomes {@code String[]}:
    * {@snippet class = "com.derivandi.type.ClassTest" region = "JavaDeclared.asArray"}
    */
   JavaArray asArray();

   /**
    * returns the {@link JavaDeclared} that surrounds this {@link JavaDeclared}
    */
   Optional<JavaDeclared> getSurrounding();

   Optional<JavaDeclared> getOutermostSurrounding();

   JavaOrigin getOrigin();

   JavaWildcard asExtendsWildcard();

   JavaWildcard asSuperWildcard();
}
