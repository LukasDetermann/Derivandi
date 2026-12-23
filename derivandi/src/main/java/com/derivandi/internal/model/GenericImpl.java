package com.derivandi.internal.model;

import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.dsl.generic.GenericAndExtendsStep;
import com.derivandi.api.dsl.generic.GenericExtendsStep;
import com.derivandi.api.dsl.interface_.InterfaceRenderable;
import com.derivandi.api.model.*;
import com.derivandi.api.processor.SimpleContext;

import javax.lang.model.element.TypeParameterElement;
import javax.lang.model.type.IntersectionType;
import javax.lang.model.type.TypeKind;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.type.TypeVariable;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static com.derivandi.api.adapter.Adapters.adapt;
import static com.derivandi.api.dsl.JavaDsl.generic;

public class GenericImpl extends TypeImpl<TypeVariable> implements JavaGeneric
{
   private final TypeParameterElement typeParameterElement;

   public GenericImpl(SimpleContext context, TypeParameterElement typeParameterElement)
   {
      super(context, ((TypeVariable) typeParameterElement.asType()));
      this.typeParameterElement = typeParameterElement;
   }

   public GenericImpl(SimpleContext context, TypeVariable typeMirror)
   {
      super(context, typeMirror);
      this.typeParameterElement = (TypeParameterElement) adapt(getApi()).toTypes().asElement(typeMirror);
   }

   @Override
   public JavaType getBound()
   {
      return getBounds().getFirst();
   }

   @Override
   public List<JavaType> getBounds()
   {
      TypeMirror upperBound = getMirror().getUpperBound();
      if (upperBound instanceof IntersectionType intersectionType)
      {
         return intersectionType.getBounds().stream()
                                .map(typeMirror -> adapt(getApi(), typeMirror))
                                .toList();
      }
      return Collections.singletonList(adapt(getApi(), upperBound));
   }

   @Override
   public List<JavaInterface> getAdditionalBounds()
   {
      List<JavaType> bounds = getBounds();
      if (bounds.size() <= 1)
      {
         return Collections.emptyList();
      }
      return bounds.stream().skip(1)
                   .map(JavaInterface.class::cast)
                   .toList();
   }

   @Override
   public Optional<JavaType> getSuper()
   {
      TypeMirror lowerBound = getMirror().getLowerBound();
      if (lowerBound == null ||
          lowerBound.getKind().equals(TypeKind.NONE) ||
          lowerBound.getKind().equals(TypeKind.NULL))
      {
         return Optional.empty();
      }
      return Optional.of(adapt(getApi(), lowerBound));
   }

   @Override
   public Object getEnclosing()
   {
      return adapt(getApi(), getElement().getGenericElement());
   }

   @Override
   public JavaOrigin getOrigin()
   {
      return adapt(adapt(getApi()).toElements().getOrigin(getElement()));
   }

   public TypeParameterElement getElement()
   {
      return typeParameterElement;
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
   public JavaErasable erasure()
   {
      return (JavaErasable) adapt(getApi(), adapt(getApi()).toTypes().erasure(getMirror()));
   }

   @Override
   public String renderDeclaration(RenderingContext renderingContext)
   {
      GenericExtendsStep extendsStep = generic().name(getName());

      List<JavaType> bounds = getBounds();
      if (bounds.isEmpty() ||
          bounds.size() == 1 &&
          bounds.getFirst() instanceof JavaClass bound &&
          "java.lang.Object".equals(bound.getQualifiedName()))
      {
         return extendsStep.renderDeclaration(renderingContext);
      }
      GenericAndExtendsStep andExtendsStep = switch (bounds.getFirst())
      {
         case JavaClass cClass -> extendsStep.extends_(cClass);
         case JavaInterface cInterface -> extendsStep.extends_(cInterface);
         case JavaGeneric generic -> extendsStep.extends_(generic);
         default -> throw new IllegalStateException();
      };
      if (bounds.size() == 1)
      {
         return andExtendsStep.renderDeclaration(renderingContext);
      }

      for (JavaType additionalBound : bounds.subList(1, bounds.size()))
      {
         andExtendsStep = andExtendsStep.extends_(((InterfaceRenderable) additionalBound));
      }
      return andExtendsStep.renderDeclaration(renderingContext);
   }

   @Override
   public String renderType(RenderingContext context)
   {
      GenericExtendsStep extendsStep = generic().name(getName());

      List<JavaType> bounds = getBounds();
      if (bounds.isEmpty())
      {
         return extendsStep.renderType(context);
      }
      GenericAndExtendsStep andExtendsStep = switch (bounds.getFirst())
      {
         case JavaClass cClass -> extendsStep.extends_(cClass);
         case JavaInterface cInterface -> extendsStep.extends_(cInterface);
         case JavaGeneric generic -> extendsStep.extends_(generic);
         default -> throw new IllegalStateException();
      };
      if (bounds.size() == 1)
      {
         return andExtendsStep.renderType(context);
      }
      for (JavaType additionalBound : bounds.subList(1, bounds.size()))
      {
         andExtendsStep = andExtendsStep.extends_(((InterfaceRenderable) additionalBound));
      }
      return andExtendsStep.renderType(context);
   }

   @Override
   public String renderName(RenderingContext renderingContext)
   {
      return getName();
   }

   @Override
   public boolean equals(Object other)
   {
      return other instanceof JavaGeneric generic &&
             Objects.equals(getName(), generic.getName()) &&
             Objects.equals(getBounds(), generic.getBounds());
   }

   @Override
   public int hashCode()
   {
      return Objects.hash(getName(), getBounds());
   }

   @Override
   public String toString()
   {
      return "Generic{" +
             "name='" + getName() + '\'' +
             ", bounds=" + getBounds() +
             '}';
   }
}
