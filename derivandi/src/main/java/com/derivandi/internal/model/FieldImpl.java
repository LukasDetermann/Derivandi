package com.derivandi.internal.model;

import com.derivandi.api.adapter.Adapters;
import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.dsl.field.FieldInitializationStep;
import com.derivandi.api.model.JavaDeclared;
import com.derivandi.api.model.JavaField;
import com.derivandi.api.processor.SimpleContext;

import javax.lang.model.element.TypeElement;
import javax.lang.model.element.VariableElement;
import javax.lang.model.type.TypeMirror;
import java.util.Optional;

import static com.derivandi.api.dsl.JavaDsl.annotationValue;
import static com.derivandi.api.dsl.JavaDsl.field;

public class FieldImpl extends VariableImpl implements JavaField
{
   public FieldImpl(SimpleContext context, VariableElement variableElement, TypeMirror typeMirror)
   {
      super(context, variableElement, typeMirror);
   }

   @Override
   public JavaDeclared getSurrounding()
   {
      return Adapters.adapt(getApi(), ((TypeElement) getElement().getEnclosingElement()));
   }

   @Override
   public boolean isConstant()
   {
      return getElement().getConstantValue() != null;
   }

   @Override
   public Optional<Object> getConstantValue()
   {
      return Optional.ofNullable(getElement().getConstantValue());
   }

   @Override
   public String renderDeclaration(RenderingContext renderingContext)
   {
      FieldInitializationStep initializationStep = field()
            .annotate(getDirectAnnotationUsages())
            .modifier(getModifiers())
            .type(getType())
            .name(getName());

      if (!isConstant())
      {
         return initializationStep.renderDeclaration(renderingContext);
      }
      String initializer = switch (getConstantValue().orElseThrow())
      {
         case String value -> annotationValue(value).render(renderingContext);
         case Boolean value -> annotationValue(value).render(renderingContext);
         case Byte value -> annotationValue(value).render(renderingContext);
         case Short value -> annotationValue(value).render(renderingContext);
         case Integer value -> annotationValue(value).render(renderingContext);
         case Long value -> annotationValue(value).render(renderingContext);
         case Character value -> annotationValue(value).render(renderingContext);
         case Float value -> annotationValue(value).render(renderingContext);
         case Double value -> annotationValue(value).render(renderingContext);
         default -> throw new IllegalStateException("Unsupported constant value");
      };
      return initializationStep.initializer(initializer)
                               .renderDeclaration(renderingContext);
   }

   @Override
   public String renderName(RenderingContext renderingContext)
   {
      return getName();
   }
}
