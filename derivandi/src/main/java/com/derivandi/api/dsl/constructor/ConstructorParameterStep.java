package com.derivandi.api.dsl.constructor;

import com.derivandi.api.dsl.parameter.ParameterRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface ConstructorParameterStep
      extends ConstructorThrowsStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ConstructorParameterStep parameter(String... parameter);

   @Contract(value = "_ -> new", pure = true)
   default ConstructorParameterStep parameter(ParameterRenderable... parameter)
   {
      return parameter(Arrays.asList(parameter));
   }

   @Contract(value = "_ -> new", pure = true)
   ConstructorParameterStep parameter(List<? extends ParameterRenderable> parameter);
}
