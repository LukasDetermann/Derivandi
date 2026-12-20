package com.derivandi.api.dsl.record_component;

import org.jetbrains.annotations.Contract;

public interface RecordComponentNameStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   RecordComponentRenderable name(String name);
}
