package com.derivandi.api.dsl.interface_;

import org.jetbrains.annotations.Contract;

public interface InterfaceJavaDocStep
      extends InterfaceAnnotateStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   InterfaceAnnotateStep javadoc(String javadoc);
}