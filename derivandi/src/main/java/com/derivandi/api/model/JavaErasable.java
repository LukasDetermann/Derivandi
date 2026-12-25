package com.derivandi.api.model;

public sealed interface JavaErasable
      permits JavaArray,
              JavaClass,
              JavaGeneric,
              JavaInterface,
              JavaRecord,
              JavaWildcard
{
   /// Returns this type after generic type arguments have been erased. This can be useful when comparing types by their
   /// raw declarations. For example, {@code Box<String>} erases to {@code Box}:
   /// {@snippet class = "com.derivandi.type.GenericTest" region = "JavaErasable.erasure"}
   /// The input source is:
   /// {@snippet class = "com.derivandi.type.GenericTest" region = "JavaErasable.erasure.source"}
   JavaErasable erasure();
}
