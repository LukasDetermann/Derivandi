package com.derivandi.api.dsl.receiver;

import com.derivandi.api.dsl.annotation_usage.AnnotationUsageRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface ReceiverAnnotateStep
      extends ReceiverRenderable
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ReceiverAnnotateStep annotate(String... annotation);

   @Contract(value = "_ -> new", pure = true)
   default ReceiverAnnotateStep annotate(AnnotationUsageRenderable... annotation)
   {
      return annotate(Arrays.asList(annotation));
   }

   @Contract(value = "_ -> new", pure = true)
   ReceiverAnnotateStep annotate(List<? extends AnnotationUsageRenderable> annotation);
}
