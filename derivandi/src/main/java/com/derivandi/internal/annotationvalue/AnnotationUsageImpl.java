package com.derivandi.internal.annotationvalue;

import com.derivandi.api.adapter.Adapters;
import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.dsl.annotation_usage.AnnotationUsageNameStep;
import com.derivandi.api.model.*;
import com.derivandi.api.processor.SimpleContext;

import javax.lang.model.AnnotatedConstruct;
import javax.lang.model.element.AnnotationMirror;
import javax.lang.model.element.AnnotationValue;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.type.ExecutableType;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

import static com.derivandi.api.adapter.Adapters.adapt;
import static com.derivandi.api.dsl.JavaDsl.annotationUsage;

public class AnnotationUsageImpl
      implements JavaAnnotationUsage
{
   private final SimpleContext context;
   private final AnnotationMirror annotationMirror;
   private final AnnotatedConstruct annotated;

   private Map<JavaMethod, JavaAnnotationValue<Object>> values;

   public AnnotationUsageImpl(SimpleContext context, AnnotatedConstruct annotated, AnnotationMirror annotationMirror)
   {
      this.context = Objects.requireNonNull(context);
      this.annotationMirror = Objects.requireNonNull(annotationMirror);
      this.annotated = annotated;
   }

   @Override
   public Map<JavaMethod, JavaAnnotationValue<Object>> getValues()
   {
      if (values == null)
      {
         Map<JavaMethod, JavaAnnotationValue<Object>> collectedValues = new LinkedHashMap<>();

         Map<? extends ExecutableElement, ? extends AnnotationValue> withoutDefaults = annotationMirror.getElementValues();

         Map<? extends ExecutableElement, ? extends AnnotationValue> withDefaults =
               adapt(getApi()).toElements().getElementValuesWithDefaults(annotationMirror);

         for (Map.Entry<? extends ExecutableElement, ? extends AnnotationValue> entry : withDefaults.entrySet())
         {
            collectedValues.put((JavaMethod) Adapters.adapt(context, entry.getKey(), (ExecutableType) entry.getKey().asType()),
                                Adapters.adapt(context, withoutDefaults.get(entry.getKey()), withDefaults.get(entry.getKey())));
         }
         values = Collections.unmodifiableMap(collectedValues);
      }
      return values;
   }

   @Override
   public JavaOrigin getOrigin()
   {
      if (annotated == null)
      {
         throw new IllegalStateException();
      }
      return adapt(adapt(getApi()).toElements().getOrigin(annotated, getAnnotationMirror()));
   }

   @Override
   public JavaAnnotation getAnnotation()
   {
      return (JavaAnnotation) adapt(getApi(), annotationMirror.getAnnotationType());
   }

   @Override
   public String toString()
   {
      return annotationMirror.toString();
   }

   public AnnotationMirror getAnnotationMirror()
   {
      return annotationMirror;
   }

   public SimpleContext getApi()
   {
      return context;
   }

   @Override
   public String renderDeclaration(RenderingContext renderingContext)
   {
      AnnotationUsageNameStep nameStep = annotationUsage().type(getAnnotation());

      for (Map.Entry<? extends JavaMethod, ? extends JavaAnnotationValue<?>> entry : getValues().entrySet())
      {
         nameStep = nameStep.name(entry.getKey().getName()).value(entry.getValue());
      }
      return nameStep.renderDeclaration(renderingContext);
   }

   @Override
   public int hashCode()
   {
      return Objects.hash(getAnnotation(),
                          getValues());
   }

   @Override
   public boolean equals(Object other)
   {
      if (other == this)
      {
         return true;
      }
      if (!(other instanceof JavaAnnotationUsage otherAnnotationUsage))
      {
         return false;
      }
      return Objects.equals(getAnnotation(), otherAnnotationUsage.getAnnotation()) &&
             Objects.equals(getValues(), otherAnnotationUsage.getValues());
   }
}
