package com.derivandi.api.dsl.enum_;

import com.derivandi.api.dsl.constructor.ConstructorRenderable;
import com.derivandi.api.dsl.declared.DeclaredRenderable;
import com.derivandi.api.dsl.field.FieldRenderable;
import com.derivandi.api.dsl.method.MethodRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface EnumBodyStep
      extends EnumRenderable
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   EnumRenderable body(String body);

   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   EnumBodyStep field(String... fields);

   @Contract(value = "_ -> new", pure = true)
   default EnumBodyStep field(FieldRenderable... fields)
   {
      return field(Arrays.asList(fields));
   }

   @Contract(value = "_ -> new", pure = true)
   EnumBodyStep field(List<? extends FieldRenderable> fields);

   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   EnumBodyStep method(String... methods);

   @Contract(value = "_ -> new", pure = true)
   default EnumBodyStep method(MethodRenderable... methods)
   {
      return method(Arrays.asList(methods));
   }

   @Contract(value = "_ -> new", pure = true)
   EnumBodyStep method(List<? extends MethodRenderable> methods);

   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   EnumBodyStep inner(String... inner);

   @Contract(value = "_ -> new", pure = true)
   default EnumBodyStep inner(DeclaredRenderable... inner)
   {
      return inner(Arrays.asList(inner));
   }

   @Contract(value = "_ -> new", pure = true)
   EnumBodyStep inner(List<? extends DeclaredRenderable> inner);

   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   EnumBodyStep instanceInitializer(String... instanceInitializers);

   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   EnumBodyStep staticInitializer(String... staticInitializer);

   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   EnumBodyStep constructor(String... constructors);

   @Contract(value = "_ -> new", pure = true)
   default EnumBodyStep constructor(ConstructorRenderable... constructors)
   {
      return constructor(Arrays.asList(constructors));
   }

   @Contract(value = "_ -> new", pure = true)
   EnumBodyStep constructor(List<? extends ConstructorRenderable> constructors);
}