package com.derivandi.api.dsl.method;

import com.derivandi.api.dsl.parameter.ParameterRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface MethodParameterStep
      extends MethodThrowsStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   MethodParameterStep parameter(String... parameter);

   @Contract(value = "_ -> new", pure = true)
   default MethodParameterStep parameter(ParameterRenderable... parameter)
   {
      return parameter(Arrays.asList(parameter));
   }

   @Contract(value = "_ -> new", pure = true)
   MethodParameterStep parameter(List<? extends ParameterRenderable> parameter);
}
