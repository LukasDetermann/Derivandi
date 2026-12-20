package com.derivandi.api.dsl.annotation_usage;

import org.jetbrains.annotations.Contract;

public interface AnnotationUsageNameStep
      extends AnnotationUsageRenderable
{
   /// the name "value" can be omitted
   AnnotationUsageValueStep noName();

   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   AnnotationUsageValueStep name(String name);
}
