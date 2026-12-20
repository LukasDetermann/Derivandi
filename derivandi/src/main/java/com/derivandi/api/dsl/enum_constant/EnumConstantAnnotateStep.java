package com.derivandi.api.dsl.enum_constant;

import com.derivandi.api.dsl.annotation_usage.AnnotationUsageRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface EnumConstantAnnotateStep
      extends EnumConstantNameStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   EnumConstantAnnotateStep annotate(String... annotation);

   @Contract(value = "_ -> new", pure = true)
   default EnumConstantAnnotateStep annotate(AnnotationUsageRenderable... annotation)
   {
      return annotate(Arrays.asList(annotation));
   }

   @Contract(value = "_ -> new", pure = true)
   EnumConstantAnnotateStep annotate(List<? extends AnnotationUsageRenderable> annotation);
}
