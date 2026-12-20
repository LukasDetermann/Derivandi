package com.derivandi.api.dsl.class_;

import com.derivandi.api.dsl.annotation_usage.AnnotationUsageRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface ClassAnnotateStep
      extends ClassModifierStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ClassAnnotateStep annotate(String... annotation);

   @Contract(value = "_ -> new", pure = true)
   default ClassAnnotateStep annotate(AnnotationUsageRenderable... annotation)
   {
      return annotate(Arrays.asList(annotation));
   }

   @Contract(value = "_ -> new", pure = true)
   ClassAnnotateStep annotate(List<? extends AnnotationUsageRenderable> annotation);
}