package com.derivandi.api.dsl.field;

import org.jetbrains.annotations.Contract;

public interface FieldJavaDocStep
      extends FieldAnnotateStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   FieldAnnotateStep javadoc(String javadoc);
}
