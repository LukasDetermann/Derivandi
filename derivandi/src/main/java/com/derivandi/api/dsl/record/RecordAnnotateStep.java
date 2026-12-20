package com.derivandi.api.dsl.record;

import com.derivandi.api.dsl.annotation_usage.AnnotationUsageRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface RecordAnnotateStep
      extends RecordModifierStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   RecordAnnotateStep annotate(String... annotation);

   @Contract(value = "_ -> new", pure = true)
   default RecordAnnotateStep annotate(AnnotationUsageRenderable... annotation)
   {
      return annotate(Arrays.asList(annotation));
   }

   @Contract(value = "_ -> new", pure = true)
   RecordAnnotateStep annotate(List<? extends AnnotationUsageRenderable> annotation);
}