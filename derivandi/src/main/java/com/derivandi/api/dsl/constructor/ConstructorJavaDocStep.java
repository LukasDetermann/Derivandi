package com.derivandi.api.dsl.constructor;

import org.jetbrains.annotations.Contract;

public interface ConstructorJavaDocStep
      extends ConstructorAnnotateStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ConstructorAnnotateStep javadoc(String javadoc);
}
