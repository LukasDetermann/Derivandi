package com.derivandi.api.dsl.package_;

import org.jetbrains.annotations.Contract;

public interface PackageJavaDocStep
      extends PackageAnnotateStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   PackageAnnotateStep javadoc(String javadoc);
}
