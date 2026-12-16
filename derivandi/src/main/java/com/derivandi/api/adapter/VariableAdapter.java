package com.derivandi.api.adapter;

import com.derivandi.api.model.JavaVariable;
import com.derivandi.internal.structure.VariableImpl;

import javax.lang.model.element.VariableElement;

public class VariableAdapter
{
   private final JavaVariable variable;

   VariableAdapter(JavaVariable variable)
   {
      this.variable = variable;
   }

   public VariableElement toVariableElement()
   {
      return ((VariableImpl) variable).getElement();
   }
}
