package com.derivandi.api.dsl.class_;

import org.jetbrains.annotations.Contract;

public interface ClassJavaDocStep
      extends ClassAnnotateStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ClassAnnotateStep javadoc(String javadoc);
}