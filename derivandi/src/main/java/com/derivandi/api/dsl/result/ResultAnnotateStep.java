package com.derivandi.api.dsl.result;

import com.derivandi.api.dsl.annotation_usage.AnnotationUsageRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface ResultAnnotateStep
      extends ResultTypeStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ResultAnnotateStep annotate(String... annotation);

   @Contract(value = "_ -> new", pure = true)
   default ResultAnnotateStep annotate(AnnotationUsageRenderable... annotation)
   {
      return annotate(Arrays.asList(annotation));
   }

   @Contract(value = "_ -> new", pure = true)
   ResultAnnotateStep annotate(List<? extends AnnotationUsageRenderable> annotation);
}