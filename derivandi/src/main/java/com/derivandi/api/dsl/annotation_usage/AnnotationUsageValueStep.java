package com.derivandi.api.dsl.annotation_usage;

import com.derivandi.api.dsl.annotation_value.AnnotationValueRenderable;
import org.jetbrains.annotations.Contract;

public interface AnnotationUsageValueStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   AnnotationUsageNameStep value(String annotationValue);

   @Contract(value = "_ -> new", pure = true)
   AnnotationUsageNameStep value(AnnotationValueRenderable annotationValue);
}
