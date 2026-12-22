package com.derivandi.internal.model;

import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.model.*;
import com.derivandi.api.processor.SimpleContext;

import javax.lang.model.element.RecordComponentElement;
import javax.lang.model.element.TypeElement;
import javax.lang.model.type.ExecutableType;
import javax.lang.model.type.TypeMirror;
import java.util.List;
import java.util.Objects;

import static com.derivandi.api.adapter.Adapters.adapt;
import static com.derivandi.api.dsl.JavaDsl.recordComponent;

public class RecordComponentImpl implements JavaRecordComponent
{
   private final RecordComponentElement recordComponentElement;
   private final SimpleContext context;
   private final TypeMirror typeMirror;
   private final ExecutableType accessorType;

   public RecordComponentImpl(SimpleContext context,
                              RecordComponentElement recordComponentElement,
                              TypeMirror typeMirror,
                              ExecutableType accessorType)
   {
      this.context = context;
      this.recordComponentElement = recordComponentElement;
      this.typeMirror = typeMirror;
      this.accessorType = accessorType;
   }

   @Override
   public boolean isSubtypeOf(JavaType type)
   {
      return adapt(getApi()).toTypes().isSubtype(getMirror(), adapt(type).toTypeMirror());
   }

   @Override
   public boolean isAssignableFrom(JavaType type)
   {
      return adapt(getApi()).toTypes().isAssignable(getMirror(), adapt(type).toTypeMirror());
   }

   @Override
   public JavaRecord getRecord()
   {
      return (JavaRecord) adapt(getApi(), ((TypeElement) getElement().getEnclosingElement()));
   }

   @Override
   public JavaType getType()
   {
      return adapt(getApi(), getMirror());
   }

   @Override
   public JavaMethod getGetter()
   {
      return (JavaMethod) adapt(getApi(), getElement().getAccessor(), accessorType);
   }

   @Override
   public JavaOrigin getOrigin()
   {
      return adapt(adapt(getApi()).toElements().getOrigin(getElement()));
   }

   public RecordComponentElement getElement()
   {
      return recordComponentElement;
   }

   @Override
   public JavaModule getModule()
   {
      return adapt(getApi(), adapt(getApi()).toElements().getModuleOf(getElement()));
   }

   @Override
   public String getName()
   {
      return getElement().getSimpleName().toString();
   }

   @Override
   public List<JavaAnnotationUsage> getAnnotationUsages()
   {
      return adapt(getApi(), getElement(), adapt(getApi()).toElements().getAllAnnotationMirrors(getElement()));
   }

   @Override
   public List<JavaAnnotationUsage> getDirectAnnotationUsages()
   {
      return adapt(getApi(), getElement(), getElement().getAnnotationMirrors());
   }

   @Override
   public String renderDeclaration(RenderingContext renderingContext)
   {
      return recordComponent().annotate(getDirectAnnotationUsages())
                              .type(getType())
                              .name(getName())
                              .renderDeclaration(renderingContext);
   }

   @Override
   public String toString()
   {
      return getElement().toString();
   }

   @Override
   public int hashCode()
   {
      return Objects.hash(getName(), getType());
   }

   @Override
   public boolean equals(Object other)
   {
      if (other == this)
      {
         return true;
      }
      if (!(other instanceof JavaRecordComponent otherRecordComponent))
      {
         return false;
      }
      return Objects.equals(getName(), otherRecordComponent.getName()) &&
             Objects.equals(getType(), otherRecordComponent.getType());
   }

   public TypeMirror getMirror()
   {
      return typeMirror;
   }

   public SimpleContext getApi()
   {
      return context;
   }
}
