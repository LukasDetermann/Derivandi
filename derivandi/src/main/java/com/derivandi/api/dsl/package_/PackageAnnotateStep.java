package com.derivandi.api.dsl.package_;

import com.derivandi.api.dsl.annotation_usage.AnnotationUsageRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface PackageAnnotateStep
      extends PackageNameStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   PackageAnnotateStep annotate(String... annotation);

   @Contract(value = "_ -> new", pure = true)
   default PackageAnnotateStep annotate(AnnotationUsageRenderable... annotation)
   {
      return annotate(Arrays.asList(annotation));
   }

   @Contract(value = "_ -> new", pure = true)
   PackageAnnotateStep annotate(List<? extends AnnotationUsageRenderable> annotation);
}
