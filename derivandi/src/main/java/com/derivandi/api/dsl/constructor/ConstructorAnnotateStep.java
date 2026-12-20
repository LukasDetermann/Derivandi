package com.derivandi.api.dsl.constructor;

import com.derivandi.api.dsl.annotation_usage.AnnotationUsageRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface ConstructorAnnotateStep
      extends ConstructorModifierStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ConstructorAnnotateStep annotate(String... annotation);

   @Contract(value = "_ -> new", pure = true)
   default ConstructorAnnotateStep annotate(AnnotationUsageRenderable... annotation)
   {
      return annotate(Arrays.asList(annotation));
   }

   @Contract(value = "_ -> new", pure = true)
   ConstructorAnnotateStep annotate(List<? extends AnnotationUsageRenderable> annotation);
}