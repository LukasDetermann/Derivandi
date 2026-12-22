package com.derivandi.internal.model;

import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.dsl.method.MethodReceiverStep;
import com.derivandi.api.model.JavaMethod;
import com.derivandi.api.processor.SimpleContext;

import javax.lang.model.element.ExecutableElement;
import javax.lang.model.type.ExecutableType;

import static com.derivandi.api.dsl.JavaDsl.method;

public class MethodImpl
      extends ExecutableImpl
      implements JavaMethod
{
   public MethodImpl(SimpleContext context, ExecutableElement executableElement, ExecutableType executableType)
   {
      super(context, executableElement, executableType);
   }

   @Override
   public String renderDeclaration(RenderingContext renderingContext)
   {
      MethodReceiverStep receiverStep = method()
            .annotate(getDirectAnnotationUsages())
            .modifier(getModifiers())
            .genericDeclaration(getGenericDeclarations())
            .result(getResult())
            .name(getName());

      return getReceiver().map(receiverStep::receiver).orElse(receiverStep)
                          .parameter(getParameters())
                          .throws_(getThrows())
                          .renderDeclaration(renderingContext);
   }

   @Override
   public String renderName(RenderingContext renderingContext)
   {
      return getName();
   }
}
