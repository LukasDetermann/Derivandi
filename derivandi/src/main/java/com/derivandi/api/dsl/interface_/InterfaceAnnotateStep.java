package com.derivandi.api.dsl.interface_;

import com.derivandi.api.dsl.annotation_usage.AnnotationUsageRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface InterfaceAnnotateStep
      extends InterfaceModifierStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   InterfaceAnnotateStep annotate(String... annotation);

   @Contract(value = "_ -> new", pure = true)
   default InterfaceAnnotateStep annotate(AnnotationUsageRenderable... annotation)
   {
      return annotate(Arrays.asList(annotation));
   }

   @Contract(value = "_ -> new", pure = true)
   InterfaceAnnotateStep annotate(List<? extends AnnotationUsageRenderable> annotation);
}