package com.derivandi.api.dsl.record;

import com.derivandi.api.dsl.record_component.RecordComponentRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface RecordRecordComponentStep
      extends RecordGenericStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   RecordRecordComponentStep component(String... recordComponent);

   @Contract(value = "_ -> new", pure = true)
   default RecordRecordComponentStep component(RecordComponentRenderable... recordComponent)
   {
      return component(Arrays.asList(recordComponent));
   }

   @Contract(value = "_ -> new", pure = true)
   RecordRecordComponentStep component(List<? extends RecordComponentRenderable> recordComponent);
}
