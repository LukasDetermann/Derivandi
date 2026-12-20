package com.derivandi.api.dsl.method;

import com.derivandi.api.dsl.receiver.ReceiverRenderable;
import org.jetbrains.annotations.Contract;

public interface MethodReceiverStep
      extends MethodParameterStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   MethodParameterStep receiver(String receiver);

   @Contract(value = "_ -> new", pure = true)
   MethodParameterStep receiver(ReceiverRenderable receiver);
}
