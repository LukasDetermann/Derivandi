package com.derivandi.api.dsl.field;

import com.derivandi.api.dsl.annotation_usage.AnnotationUsageRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface FieldAnnotateStep
      extends FieldModifierStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   FieldAnnotateStep annotate(String... annotation);

   @Contract(value = "_ -> new", pure = true)
   default FieldAnnotateStep annotate(AnnotationUsageRenderable... annotation)
   {
      return annotate(Arrays.asList(annotation));
   }

   @Contract(value = "_ -> new", pure = true)
   FieldAnnotateStep annotate(List<? extends AnnotationUsageRenderable> annotation);
}