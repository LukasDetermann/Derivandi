package com.derivandi.api.dsl.annotation;

import com.derivandi.api.dsl.annotation_value.AnnotationValueRenderable;
import com.derivandi.api.dsl.declared.DeclaredRenderable;
import com.derivandi.api.dsl.field.FieldRenderable;
import com.derivandi.api.dsl.method.MethodRenderable;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.List;

public interface AnnotationBodyStep
      extends AnnotationRenderable
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   AnnotationRenderable body(String body);

   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   AnnotationBodyStep field(String... fields);

   @Contract(value = "_ -> new", pure = true)
   default AnnotationBodyStep field(FieldRenderable... fields)
   {
      return field(Arrays.asList(fields));
   }

   @Contract(value = "_ -> new", pure = true)
   AnnotationBodyStep field(List<? extends FieldRenderable> fields);

   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   AnnotationBodyStep method(String... methods);

   @Contract(value = "_ -> new", pure = true)
   default AnnotationBodyStep method(MethodRenderable... methods)
   {
      return method(Arrays.asList(methods));
   }

   @Contract(value = "_ -> new", pure = true)
   AnnotationBodyStep method(List<? extends MethodRenderable> methods);

   AnnotationBodyStep method(MethodRenderable method, AnnotationValueRenderable defaultValue);

   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   AnnotationBodyStep inner(String... inner);

   default AnnotationBodyStep inner(DeclaredRenderable... inner)
   {
      return inner(Arrays.asList(inner));
   }

   @Contract(value = "_ -> new", pure = true)
   AnnotationBodyStep inner(List<? extends DeclaredRenderable> inner);
}
