package com.derivandi.api.dsl.class_;

import com.derivandi.api.dsl.constructor.ConstructorRenderable;
import com.derivandi.api.dsl.declared.DeclaredRenderable;
import com.derivandi.api.dsl.field.FieldRenderable;
import com.derivandi.api.dsl.method.MethodRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface ClassBodyStep
      extends ClassRenderable
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ClassRenderable body(String body);

   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ClassBodyStep field(String... fields);

   @Contract(value = "_ -> new", pure = true)
   default ClassBodyStep field(FieldRenderable... fields)
   {
      return field(Arrays.asList(fields));
   }

   @Contract(value = "_ -> new", pure = true)
   ClassBodyStep field(List<? extends FieldRenderable> fields);

   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ClassBodyStep method(String... methods);

   @Contract(value = "_ -> new", pure = true)
   default ClassBodyStep method(MethodRenderable... methods)
   {
      return method(Arrays.asList(methods));
   }

   @Contract(value = "_ -> new", pure = true)
   ClassBodyStep method(List<? extends MethodRenderable> methods);

   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ClassBodyStep inner(String... inner);

   @Contract(value = "_ -> new", pure = true)
   default ClassBodyStep inner(DeclaredRenderable... inner)
   {
      return inner(Arrays.asList(inner));
   }

   @Contract(value = "_ -> new", pure = true)
   ClassBodyStep inner(List<? extends DeclaredRenderable> inner);

   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ClassBodyStep instanceInitializer(String... instanceInitializers);

   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ClassBodyStep staticInitializer(String... staticInitializer);

   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ClassBodyStep constructor(String... constructors);

   @Contract(value = "_ -> new", pure = true)
   default ClassBodyStep constructor(ConstructorRenderable... constructors)
   {
      return constructor(Arrays.asList(constructors));
   }

   @Contract(value = "_ -> new", pure = true)
   ClassBodyStep constructor(List<? extends ConstructorRenderable> constructors);
}