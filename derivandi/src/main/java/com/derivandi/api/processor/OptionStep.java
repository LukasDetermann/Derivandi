package com.derivandi.api.processor;

import org.jetbrains.annotations.Contract;

import java.util.function.BiConsumer;
import java.util.function.Function;

public interface OptionStep<OPTIONS>
      extends ProcessorStep<ProcessingCallback<Context<OPTIONS>>>
{
   /**
    * Adds a processor option. The converter and setter are used only when the option is supplied;
    * otherwise the value initialized by the options supplier is left unchanged.
    *
    * @param name the compiler option name
    * @param converter converts the supplied option value
    * @param setter stores the converted value in the options object
    * @param <OPTION> the converted option type
    * @return the updated processor configuration step
    */
   @Contract(value = "_,_,_ -> new", pure = true)
   <OPTION> OptionStep<OPTIONS> withOption(String name,
                                           Function<String, OPTION> converter,
                                           BiConsumer<OPTIONS, OPTION> setter);

   /**
    * Adds a string-valued processor option. If it is not supplied, the options supplier's value
    * is left unchanged.
    *
    * @param name the compiler option name
    * @param setter stores the supplied value in the options object
    * @return the updated processor configuration step
    */
   @Contract(value = "_,_ -> new", pure = true)
   default OptionStep<OPTIONS> withOption(String name,
                                          BiConsumer<OPTIONS, String> setter)
   {
      return withOption(name, Function.identity(), setter);
   }
}