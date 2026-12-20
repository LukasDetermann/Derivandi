package com.derivandi.api.dsl.enum_;

import org.jetbrains.annotations.Contract;

public interface EnumJavaDocStep
      extends EnumAnnotateStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   EnumAnnotateStep javadoc(String javadoc);
}