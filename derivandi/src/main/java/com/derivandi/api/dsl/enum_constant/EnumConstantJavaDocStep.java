package com.derivandi.api.dsl.enum_constant;

import org.jetbrains.annotations.Contract;

public interface EnumConstantJavaDocStep
      extends EnumConstantAnnotateStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   EnumConstantAnnotateStep javadoc(String javadoc);
}
