package com.derivandi.api.dsl.annotation_usage;

import com.derivandi.api.dsl.annotation.AnnotationRenderable;
import org.jetbrains.annotations.Contract;

public interface AnnotationUsageTypeStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   AnnotationUsageNameStep type(String annotation);

   @Contract(value = "_ -> new", pure = true)
   AnnotationUsageNameStep type(AnnotationRenderable annotation);
}
