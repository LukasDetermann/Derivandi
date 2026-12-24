package com.derivandi.api.model;

import com.derivandi.api.dsl.interface_.InterfaceRenderable;

import java.util.List;

public non-sealed interface JavaInterface
      extends JavaDeclared,
              JavaAbstractModifiable,
              JavaStaticModifiable,
              JavaSealable,
              JavaErasable,
              InterfaceRenderable
{
   /**
    * Compares this interface type with another interface by qualified name. Generic arguments and other declaration
    * metadata are not compared. Use {@link #isSameType(JavaType)} for compiler-level type comparison.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this interface's qualified name.
    */
   @Override
   int hashCode();

   boolean isFunctional();

   List<JavaDeclared> getPermittedSubTypes();

   /**
    * {@snippet class = "com.derivandi.javadoc.GenericUsageTest" region = "GenericUsage.getGenericTypes"}
    */
   List<JavaType> getGenericUsages();

   /**
    * {@snippet class = "com.derivandi.javadoc.GenericUsageTest" region = "GenericUsage.getGenerics"}
    */
   List<JavaGeneric> getGenericDeclarations();

   /**
    * Returns this interface parameterized with the supplied type arguments in declaration order. If no arguments are
    * supplied, this instance is returned unchanged; otherwise, the number of arguments must match the number of
    * generic declarations.
    * <p>
    * {@code context.getDeclared("java.util.List").orElseThrow()} represents {@code List}
    * {@code context.getDeclared("java.util.List").orElseThrow().withGenerics(context.getDeclared("java.lang.String").orElseThrow())} represents {@code List<String>}
    *
    * @param generics the type arguments to apply
    * @return this interface with the supplied type arguments, or this instance if no arguments are supplied
    * @throws IllegalArgumentException if the number of arguments does not match the generic declarations
    */
   JavaInterface withGenerics(JavaType... generics);

   /**
    * Used when constructing types to compare to at compile time that contain multiple, on each other depended, generics.
    * <p>
    * it answers the question: given {@snippet class = "com.derivandi.javadoc.InterpolateGenericsTest" region = "InterpolateGenerics.interpolateGenerics.code"}
    * and A being {@code String} what can B be by returning the "simplest" possible answer. in this case String
    * <p>
    * The code for the example
    * {@snippet class = "com.derivandi.javadoc.InterpolateGenericsTest" region = "InterpolateGenerics.interpolateGenerics"}
    */
   JavaInterface capture();

   /**
    * Information regarding generics is lost after the compilation. For Example {@code List<String>} becomes {@code List}. This method Does the same.
    * This can be useful if you want to check if a derivandi implements for example {@link java.util.Collection}
    * {@code typeToTest.erasure().isSubtypeOf(context.getDeclared("java.util.Collection").orElseThrow().erasure())}
    * <p>
    * for {@link JavaInterface}s this means for example {@code interface MyInterface<T>{}} -&gt; {@code interface MyInterface{}}
    */
   @Override
   JavaInterface erasure();
}
