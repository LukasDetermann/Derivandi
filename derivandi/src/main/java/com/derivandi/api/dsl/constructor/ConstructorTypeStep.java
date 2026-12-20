package com.derivandi.api.dsl.constructor;

import com.derivandi.api.dsl.class_.ClassRenderable;
import com.derivandi.api.dsl.enum_.EnumRenderable;
import com.derivandi.api.dsl.record.RecordRenderable;
import org.jetbrains.annotations.Contract;

public interface ConstructorTypeStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ConstructorReceiverStep type(String type);

   @Contract(value = "_ -> new", pure = true)
   ConstructorReceiverStep type(ClassRenderable type);

   @Contract(value = "_ -> new", pure = true)
   ConstructorReceiverStep type(EnumRenderable type);

   @Contract(value = "_ -> new", pure = true)
   ConstructorReceiverStep type(RecordRenderable type);

   @Contract(value = "-> new", pure = true)
   ConstructorReceiverStep surroundingType();
}