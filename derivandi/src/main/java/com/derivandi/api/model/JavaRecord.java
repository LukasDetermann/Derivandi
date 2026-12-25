package com.derivandi.api.model;

import com.derivandi.api.dsl.record.RecordRenderable;

import java.util.List;
import java.util.Optional;

public non-sealed interface JavaRecord
      extends JavaDeclared,
              JavaStaticModifiable,
              JavaFinalModifiable,
              JavaErasable,
              RecordRenderable
{
   /**
    * Compares this record type with another record by qualified name. Generic arguments and other declaration
    * metadata are not compared. Use {@link #isSameType(JavaType)} for compiler-level type comparison.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this record's qualified name.
    */
   @Override
   int hashCode();
   default Optional<JavaRecordComponent> getRecordComponent(String simpleName)
   {
      return getRecordComponents().stream()
                                  .filter(field -> field.getName().equals(simpleName))
                                  .findFirst();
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
    * Returns this record parameterized with the supplied type arguments in declaration order. If no arguments are
    * supplied, this instance is returned unchanged; otherwise, the number of arguments must match the number of
    * generic declarations.
    * <p>
    * For example, this parameterizes the record {@code Box<T>} with {@link String}:
    * {@snippet class = "com.derivandi.type.RecordTest" region = "JavaRecord.withGenerics"}
    * The input source is:
    * {@snippet class = "com.derivandi.type.RecordTest" region = "JavaRecord.withGenerics.source"}
    *
    * @param generics the type arguments to apply
    * @return this record with the supplied type arguments, or this instance if no arguments are supplied
    * @throws IllegalArgumentException if the number of arguments does not match the generic declarations
    */
   JavaRecord withGenerics(JavaType... generics);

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
    * Returns this record without its generic type arguments. For example, {@code Box<String>} erases to {@code Box}:
    * {@snippet class = "com.derivandi.type.RecordTest" region = "JavaRecord.erasure"}
    * The input source is:
    * {@snippet class = "com.derivandi.type.RecordTest" region = "JavaRecord.erasure.source"}
    */
   @Override
   JavaRecord erasure();
}
