package com.derivandi.internal.structure;

import com.derivandi.api.adapter.Adapters;
import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.model.JavaAnnotationUsage;
import com.derivandi.api.model.JavaReceiver;
import com.derivandi.api.model.JavaType;
import com.derivandi.api.processor.SimpleContext;

import javax.lang.model.type.TypeMirror;
import java.util.List;
import java.util.Objects;

import static com.derivandi.api.dsl.JavaDsl.receiver;

public class ReceiverImpl implements JavaReceiver
{
   private final SimpleContext context;
   private final TypeMirror typeMirror;

   ReceiverImpl(SimpleContext context, TypeMirror typeMirror)
   {
      this.context = context;
      this.typeMirror = typeMirror;
   }

   @Override
   public List<JavaAnnotationUsage> getAnnotationUsages()
   {
      return getDirectAnnotationUsages();
   }

   @Override
   public List<JavaAnnotationUsage> getDirectAnnotationUsages()
   {
      return Adapters.adapt(context, getTypeMirror(), getTypeMirror().getAnnotationMirrors());
   }

   @Override
   public JavaType getType()
   {
      return Adapters.adapt(context, getTypeMirror());
   }

   public TypeMirror getTypeMirror()
   {
      return typeMirror;
   }

   @Override
   public String renderDeclaration(RenderingContext renderingContext)
   {
      return receiver().annotate(getDirectAnnotationUsages())
                       .renderDeclaration(renderingContext);
   }

   @Override
   public int hashCode()
   {
      return Objects.hashCode(getType());
   }

   @Override
   public boolean equals(Object other)
   {
      if (other == this)
      {
         return true;
      }
      if (!(other instanceof JavaReceiver otherReceiver))
      {
         return false;
      }
      return Objects.equals(getType(), otherReceiver.getType());
   }
}
