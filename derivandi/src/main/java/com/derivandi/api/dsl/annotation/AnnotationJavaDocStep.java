package com.derivandi.api.dsl.annotation;

import org.jetbrains.annotations.Contract;

public interface AnnotationJavaDocStep
      extends AnnotationAnnotateStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   AnnotationAnnotateStep javadoc(String javadoc);
}
