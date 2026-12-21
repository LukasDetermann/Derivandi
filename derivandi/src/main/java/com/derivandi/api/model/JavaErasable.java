package com.derivandi.api.model;

public sealed interface JavaErasable
      permits JavaArray,
              JavaClass,
              JavaGeneric,
              JavaInterface,
              JavaRecord,
              JavaWildcard
{
   /// Information regarding generics is lost after the compilation. For Example {@code List<String>} becomes {@code List}. This method Does the same.
   /// This can be useful if you want to check if a derivandi implements for example {@link java.util.Collection}
   /// {@code typeToTest.erasure().isSubtypeOf(context.getDeclared("java.util.Collection").orElseThrow().erasure())}
   /// <p>
   /// for {@link JavaClass}s this means for example {@code class MyClass<T>{}} -&gt; {@code class MyClass{}}
   JavaErasable erasure();
}
