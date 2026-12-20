package com.derivandi.api.dsl.module;

import com.derivandi.api.dsl.annotation_usage.AnnotationUsageRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface ModuleAnnotateStep
      extends ModuleNameStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ModuleAnnotateStep annotate(String... annotation);

   @Contract(value = "_ -> new", pure = true)
   default ModuleAnnotateStep annotate(AnnotationUsageRenderable... annotation)
   {
      return annotate(Arrays.asList(annotation));
   }

   @Contract(value = "_ -> new", pure = true)
   ModuleAnnotateStep annotate(List<? extends AnnotationUsageRenderable> annotation);
}