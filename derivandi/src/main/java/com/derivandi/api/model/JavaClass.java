package com.derivandi.api.model;

import com.derivandi.api.dsl.class_.ClassRenderable;
import com.derivandi.api.processor.SimpleContext;

import java.util.List;
import java.util.Optional;

public non-sealed interface JavaClass
      extends JavaDeclared,
              JavaAbstractModifiable,
              JavaStaticModifiable,
              JavaSealable,
              JavaFinalModifiable,
              JavaErasable,
              ClassRenderable
{
   /**
    * returns the super class of this class. calling {@code getSuperClass())} on {@link Integer} will return {@link Number}.
    */
   Optional<JavaClass> getSuperClass();

   /**
    * returns the super class of this class. calling {@code getSuperClass())} on {@link Integer} will return {@link Number}.
    */
   default JavaClass getSuperClassOrThrow()
   {
      return getSuperClass().orElseThrow();
   }

   List<JavaClass> getPermittedSubclasses();

   List<JavaBeanProperty> getProperties();

   /**
    * Equivalent to {@link JavaDeclared#isSubtypeOf(JavaReferenceType)} except for primitives.
    * if one is a primitive and the other is not it tries to convert them
    */
   boolean isAssignableFrom(JavaType type);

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
    * {@code context.getDeclaredOrThrow("java.util.List")} represents {@code List}
    * {@code context.getDeclaredOrThrow("java.util.List").withGenerics(context.getDeclaredOrThrow("java.lang.String"))} represents {@code List<String>}
    */
   JavaClass withGenerics(JavaType... generics);

   /**
    * like {@link #withGenerics(JavaType...)} but resolves the names using {@link SimpleContext#getDeclaredOrThrow(String)}
    */
   JavaClass withGenerics(String... qualifiedGenerics);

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
    * Integer -&gt; int<br>
    * Long -&gt; long<br>
    * etc...
    */
   JavaPrimitive asUnboxed();

   /**
    * Information regarding generics is lost after the compilation. For Example {@code List<String>} becomes {@code List}. This method Does the same.
    * This can be useful if you want to check if a derivandi implements for example {@link java.util.Collection}
    * {@code typeToTest.erasure().isSubtypeOf(context.getDeclaredOrThrow("java.util.Collection").erasure())}
    * <p>
    * for {@link JavaClass}s this means for example {@code class MyClass<T>{}} -&gt; {@code class MyClass{}}
    */
   JavaClass erasure();
}
