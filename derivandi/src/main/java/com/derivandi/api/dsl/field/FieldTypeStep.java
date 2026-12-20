package com.derivandi.api.dsl.field;

import com.derivandi.api.dsl.VariableTypeRenderable;
import org.jetbrains.annotations.Contract;

public interface FieldTypeStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   FieldNameStep type(String type);

   @Contract(value = "_ -> new", pure = true)
   FieldNameStep type(VariableTypeRenderable type);
}
