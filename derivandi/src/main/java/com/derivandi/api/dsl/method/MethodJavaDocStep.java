package com.derivandi.api.dsl.method;

import org.jetbrains.annotations.Contract;

public interface MethodJavaDocStep
      extends MethodAnnotateStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   MethodAnnotateStep javadoc(String javadoc);
}
