package com.derivandi.api.adapter;

import com.derivandi.api.model.JavaRecordComponent;
import com.derivandi.internal.structure.RecordComponentImpl;

import javax.lang.model.element.RecordComponentElement;

public class RecordComponentAdapter
{
   private final JavaRecordComponent recordComponent;

   RecordComponentAdapter(JavaRecordComponent recordComponent)
   {
      this.recordComponent = recordComponent;
   }

   public RecordComponentElement toRecordComponentElement()
   {
      return ((RecordComponentImpl) recordComponent).getElement();
   }
}
