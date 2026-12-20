package com.derivandi.api.dsl.enum_;

import com.derivandi.api.dsl.annotation_usage.AnnotationUsageRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface EnumAnnotateStep
      extends EnumModifierStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   EnumAnnotateStep annotate(String... annotation);

   @Contract(value = "_ -> new", pure = true)
   default EnumAnnotateStep annotate(AnnotationUsageRenderable... annotation)
   {
      return annotate(Arrays.asList(annotation));
   }

   @Contract(value = "_ -> new", pure = true)
   EnumAnnotateStep annotate(List<? extends AnnotationUsageRenderable> annotation);
}