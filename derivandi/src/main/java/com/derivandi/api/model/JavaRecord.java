package com.derivandi.api.model;

import com.derivandi.api.dsl.record.RecordRenderable;
import com.derivandi.api.processor.SimpleContext;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public non-sealed interface JavaRecord
      extends JavaDeclared,
              JavaStaticModifiable,
              JavaFinalModifiable,
              JavaErasable,
              RecordRenderable
{
   default Optional<JavaRecordComponent> getRecordComponent(String simpleName)
   {
      return getRecordComponents().stream()
                                  .filter(field -> field.getName().equals(simpleName))
                                  .findAny();
   }

   List<JavaRecordComponent> getRecordComponents();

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
    * {@code context.getRecord("org.example.MyRecord").orElseThrow()} represents {@code MyRecord}
    * {@code context.getRecord("org.example.MyRecord").orElseThrow().withGenerics(context.getDeclared("java.lang.String").orElseThrow())} represents {@code MyRecord<String>}
    */
   JavaRecord withGenerics(JavaType... generics);

   /**
    * like {@link #withGenerics(JavaType...)} but resolves the names using {@link SimpleContext#getDeclared(String)}
    */
   JavaRecord withGenerics(String... qualifiedGenerics);

   /**
    * Used when constructing types to compare to at compile time that contain multiple, on each other depended, generics.
    * <p>
    * it answers the question: given {@snippet class = "com.derivandi.javadoc.InterpolateGenericsTest" region = "InterpolateGenerics.interpolateGenerics.code"}
    * and A being {@code String} what can B be by returning the "simplest" possible answer. in this case String
    * <p>
    * The code for the example
    * {@snippet class = "com.derivandi.javadoc.InterpolateGenericsTest" region = "InterpolateGenerics.interpolateGenerics"}
    */
   JavaRecord capture();

   /**
    * Information regarding generics is lost after the compilation. For Example {@code List<String>} becomes {@code List}. This method Does the same.
    * This can be useful if you want to check if a derivandi implements for example {@link Collection}
    * {@code typeToTest.erasure().isSubtypeOf(context.getDeclared("java.util.Collection").orElseThrow().erasure())}
    * <p>
    * for {@link JavaInterface}s this means for example {@code interface MyInterface<T>{}} -&gt; {@code interface MyInterface{}}
    */
   @Override
   JavaRecord erasure();
}
