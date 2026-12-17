package com.derivandi.api.model;

import com.derivandi.api.dsl.method.MethodRenderable;

import java.lang.annotation.ElementType;

public non-sealed interface JavaMethod
      extends JavaExecutable,
              JavaStaticModifiable,
              JavaDefaultModifiable,
              JavaAccessModifiable,
              JavaAbstractModifiable,
              JavaFinalModifiable,
              JavaStrictfpModifiable,
              JavaNativeModifiable,
              MethodRenderable
{
   /**
    * Compares this method with another method by name, parameters, and modifiers.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this method's name, parameter types, parameters, and modifiers.
    */
   @Override
   int hashCode();

   JavaType getResultType();

   boolean overrides(JavaMethod method);

   boolean overwrittenBy(JavaMethod method);

   /**
    * <pre>{@code
    * Do both methods have the same parameter types in the same order?
    * a() && b() -> true
    * a(String name) && b() -> false
    * a(String name, Long id) && b(Long id, String name) -> false
    * a(String name) && b(String name2) -> true
    * a(List list) && b(List<String> strings) -> true
    * a(List<String> strings) b(List list) -> false
    * }</pre>
    */
   boolean sameParameterTypes(JavaMethod method);

   default boolean sameSignature(JavaMethod method)
   {
      return getName().equals(method.getName()) && sameParameterTypes(method);
   }

   /**
    * The java language and the java virtual machine have different specification. Bridge Methods are created to bridge that gap
    */
   boolean isBridge();

   /**
    * Can be annotated using annotations with {@link ElementType#TYPE_USE}
    */
   JavaResult getResult();
}
