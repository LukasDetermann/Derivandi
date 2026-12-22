package com.derivandi.internal.model;

import com.derivandi.api.adapter.Adapters;
import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.model.JavaEnum;
import com.derivandi.api.model.JavaEnumConstant;
import com.derivandi.api.processor.SimpleContext;

import javax.lang.model.element.VariableElement;
import javax.lang.model.type.TypeMirror;

import static com.derivandi.api.dsl.JavaDsl.enumConstant;

public class EnumConstantImpl extends VariableImpl implements JavaEnumConstant
{
   public EnumConstantImpl(SimpleContext context, VariableElement variableElement, TypeMirror typeMirror)
   {
      super(context, variableElement, typeMirror);
   }

   @Override
   public JavaEnum getSurrounding()
   {
      return (JavaEnum) Adapters.adapt(getApi(), getElement().getEnclosingElement());
   }

   @Override
   public String renderDeclaration(RenderingContext renderingContext)
   {
      return enumConstant()
            .annotate(getDirectAnnotationUsages())
            .name(getName()).renderDeclaration(renderingContext);
   }
}
