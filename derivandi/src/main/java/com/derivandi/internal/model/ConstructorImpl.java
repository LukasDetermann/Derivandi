package com.derivandi.internal.model;

import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.dsl.constructor.ConstructorGenericStep;
import com.derivandi.api.dsl.constructor.ConstructorParameterStep;
import com.derivandi.api.dsl.constructor.ConstructorReceiverStep;
import com.derivandi.api.model.*;
import com.derivandi.api.processor.SimpleContext;

import javax.lang.model.element.ExecutableElement;
import javax.lang.model.type.ExecutableType;

import static com.derivandi.api.adapter.Adapters.adapt;
import static com.derivandi.api.dsl.JavaDsl.constructor;

public class ConstructorImpl
      extends ExecutableImpl
      implements JavaConstructor
{
   public ConstructorImpl(SimpleContext context, ExecutableElement executableElement, ExecutableType executableType)
   {
      super(context, executableElement, executableType);
   }

   @Override
   public boolean isCompact()
   {
      return adapt(getApi()).toElements().isCompactConstructor(getElement());
   }

   @Override
   public boolean isCanonical()
   {
      return adapt(getApi()).toElements().isCanonicalConstructor(getElement());
   }

   @Override
   public String renderDeclaration(RenderingContext renderingContext)
   {
      ConstructorGenericStep genericStep = constructor()
            .annotate(getDirectAnnotationUsages())
            .modifier(getModifiers()).
            genericDeclaration(getGenericDeclarations());

      JavaDeclared type = getSurrounding();
      ConstructorReceiverStep receiverStep = switch (type)
      {
         case JavaClass cClass -> genericStep.type(cClass);
         case JavaEnum cEnum -> genericStep.type(cEnum);
         case JavaRecord cRecord -> genericStep.type(cRecord);
         default -> throw new IllegalStateException("Unexpected value: " + type);
      };

      ConstructorParameterStep parameterStep = getReceiver()
            .map(receiverStep::receiver)
            .orElse(receiverStep);

      return parameterStep.parameter(getParameters())
                          .throws_(getThrows())
                          .renderDeclaration(renderingContext);
   }
}
