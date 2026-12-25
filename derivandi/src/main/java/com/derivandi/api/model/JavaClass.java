package com.derivandi.api.model;

import com.derivandi.api.dsl.class_.ClassRenderable;

import java.util.List;
import java.util.Optional;

public non-sealed interface JavaClass
      extends JavaDeclared,
              JavaThrownType,
              JavaAbstractModifiable,
              JavaStaticModifiable,
              JavaSealable,
              JavaFinalModifiable,
              JavaErasable,
              ClassRenderable
{
   /**
    * Compares this class type with another class by qualified name. Generic arguments and other declaration
    * metadata are not compared. Use {@link #isSameType(JavaType)} for compiler-level type comparison.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this class's qualified name.
    */
   @Override
   int hashCode();

   /**
    * Returns this class's direct superclass, if it has one. Implemented interfaces are not included; use
    * {@link JavaDeclared#getDirectSuperTypes()} to retrieve all direct supertypes.
    * <p>
    * {@snippet class = "com.derivandi.type.ClassTest" region = "JavaClass.getSuperClass"}
    *
    * @return the direct superclass, or an empty {@link Optional} if this class has no superclass
    */
   Optional<JavaClass> getSuperClass();

   List<JavaClass> getPermittedSubclasses();

   List<JavaBeanProperty> getProperties();

   default Optional<JavaBeanProperty> getProperty(String name)
   {
      return getProperties().stream()
                            .filter(property -> property.getName().equals(name))
                            .findFirst();
   }

   /**
    * Returns whether a value of this type can be assigned to a variable of the given type, applying Java's assignment
    * conversion rules, including primitive and boxed type conversions.
    *
    * @param type the type of the variable to which a value of this type would be assigned
    * @return {@code true} if a value of this type can be assigned to a variable of the given type
    */
   boolean isAssignable(JavaType type);

   List<JavaConstructor> getConstructors();

   /**
    * {@snippet class = "com.derivandi.javadoc.GenericUsageTest" region = "GenericUsage.getGenericTypes"}
    */
   List<JavaType> getGenericUsages();

   /**
    * {@snippet class = "com.derivandi.javadoc.GenericUsageTest" region = "GenericUsage.getGenerics"}
    */
   List<JavaGeneric> getGenericDeclarations();

   /**
    * Returns this class parameterized with the supplied type arguments in declaration order. If no arguments are
    * supplied, this instance is returned unchanged; otherwise, the number of arguments must match the number of
    * generic declarations.
    * <p>
    * A non-static member class cannot be parameterized this way when its enclosing class declares type parameters.
    * <p>
    * For example, the following parameterizes {@code Box} as {@code Box<String>}:
    * {@snippet class = "com.derivandi.type.ClassTest" region = "JavaClass.withGenerics"}
    * The input source is:
    * {@snippet class = "com.derivandi.type.ClassTest" region = "JavaClass.withGenerics.source"}
    *
    * @param generics the type arguments to apply
    * @return this class with the supplied type arguments, or this instance if no arguments are supplied
    * @throws IllegalArgumentException if the number of arguments does not match the generic declarations, or if this
    *                                  is a non-static member class whose enclosing class declares type parameters
    */
   JavaClass withGenerics(JavaType... generics);

   /**
    * Used when constructing types to compare to at compile time that contain multiple, on each other depended, generics.
    * <p>
    * it answers the question: given {@snippet class = "com.derivandi.javadoc.InterpolateGenericsTest" region = "InterpolateGenerics.interpolateGenerics.code"}
    * and A being {@code String} what can B be by returning the "simplest" possible answer. in this case String
    * <p>
    * The code for the example
    * {@snippet class = "com.derivandi.javadoc.InterpolateGenericsTest" region = "InterpolateGenerics.interpolateGenerics"}
    */
   JavaClass capture();

   /**
    * Returns the primitive type corresponding to this wrapper class. For example, {@link Integer} unboxes to {@code int}:
    * {@snippet class = "com.derivandi.type.ClassTest" region = "JavaClass.asUnboxed"}
    *
    * @throws IllegalArgumentException if unboxing is not possible
    */
   JavaPrimitive asUnboxed() throws IllegalArgumentException;

   /**
    * Returns this class without its generic type arguments, following Java's type-erasure rules. The example shows a
    * parameterized class erasing to its raw class:
    * {@snippet class = "com.derivandi.type.ClassTest" region = "JavaClass.erasure"}
    * The input source is:
    * {@snippet class = "com.derivandi.type.ClassTest" region = "JavaClass.erasure.source"}
    */
   JavaClass erasure();
}
