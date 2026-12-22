package com.derivandi.internal.model;

import com.derivandi.api.adapter.Adapters;
import com.derivandi.api.model.*;
import com.derivandi.api.processor.SimpleContext;
import com.derivandi.internal.processor.ContextImpl;

import javax.lang.model.element.VariableElement;
import javax.lang.model.type.TypeMirror;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

import static com.derivandi.api.adapter.Adapters.adapt;
import static java.util.Optional.ofNullable;

public abstract class VariableImpl
{
   private final VariableElement variableElement;
   private final SimpleContext context;
   private final TypeMirror typeMirror;

   protected VariableImpl(SimpleContext context, VariableElement variableElement, TypeMirror typeMirror)
   {
      this.context = context;
      this.variableElement = variableElement;
      this.typeMirror = typeMirror;
   }

   public Set<JavaModifier> getModifiers()
   {
      return ContextImpl.getModifiers(getElement());
   }

   public boolean isSubtypeOf(JavaType type)
   {
      return adapt(getApi()).toTypes().isSubtype(getMirror(), adapt(type).toTypeMirror());
   }

   public boolean isAssignableFrom(JavaType type)
   {
      return adapt(getApi()).toTypes().isAssignable(getMirror(), adapt(type).toTypeMirror());
   }

   public boolean isDeprecated()
   {
      return adapt(getApi()).toElements().isDeprecated(getElement());
   }

   public JavaOrigin getOrigin()
   {
      return adapt(adapt(getApi()).toElements().getOrigin(getElement()));
   }

   public JavaVariableType getType()
   {
      return (JavaVariableType) adapt(getApi(), getMirror());
   }

   public VariableElement getElement()
   {
      return variableElement;
   }

   public JavaModule getModule()
   {
      return Adapters.adapt(getApi(), adapt(getApi()).toElements().getModuleOf(getElement()));
   }

   public String getName()
   {
      return getElement().getSimpleName().toString();
   }

   public Optional<String> getJavaDoc()
   {
      return ofNullable(adapt(getApi()).toElements().getDocComment(getElement()));
   }

   public List<JavaAnnotationUsage> getAnnotationUsages()
   {
      return Adapters.adapt(getApi(), getElement(), adapt(getApi()).toElements().getAllAnnotationMirrors(getElement()));
   }

   public List<JavaAnnotationUsage> getDirectAnnotationUsages()
   {
      return adapt(getApi(), getElement(), getElement().getAnnotationMirrors());
   }

   public SimpleContext getApi()
   {
      return context;
   }

   public TypeMirror getMirror()
   {
      return typeMirror;
   }

   @Override
   public String toString()
   {
      return getElement().toString();
   }

   @Override
   public int hashCode()
   {
      return Objects.hash(getName(),
                          getType(),
                          getModifiers());
   }

   @Override
   public boolean equals(Object other)
   {
      if (other == this)
      {
         return true;
      }
      if (!(other instanceof JavaVariable otherVariable))
      {
         return false;
      }
      return Objects.equals(getName(), otherVariable.getName()) &&
             Objects.equals(getType(), otherVariable.getType()) &&
             Objects.equals(getModifiers(), otherVariable.getModifiers());
   }
}
