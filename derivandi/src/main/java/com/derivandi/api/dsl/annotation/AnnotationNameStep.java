package com.derivandi.api.dsl.annotation;

import org.jetbrains.annotations.Contract;

public interface AnnotationNameStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   AnnotationBodyStep name(String name);
}
