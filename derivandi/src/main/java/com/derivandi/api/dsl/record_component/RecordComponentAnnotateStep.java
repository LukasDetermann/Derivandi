package com.derivandi.api.dsl.record_component;

import com.derivandi.api.dsl.annotation_usage.AnnotationUsageRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface RecordComponentAnnotateStep
      extends RecordComponentTypeStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   RecordComponentAnnotateStep annotate(String... annotation);

   @Contract(value = "_ -> new", pure = true)
   default RecordComponentAnnotateStep annotate(AnnotationUsageRenderable... annotation)
   {
      return annotate(Arrays.asList(annotation));
   }

   @Contract(value = "_ -> new", pure = true)
   RecordComponentAnnotateStep annotate(List<? extends AnnotationUsageRenderable> annotation);
}