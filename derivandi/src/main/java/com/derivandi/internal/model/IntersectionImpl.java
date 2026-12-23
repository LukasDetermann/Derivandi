package com.derivandi.internal.model;

import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.dsl.generic.GenericAndExtendsStep;
import com.derivandi.api.dsl.generic.GenericExtendsStep;
import com.derivandi.api.dsl.interface_.InterfaceRenderable;
import com.derivandi.api.model.*;
import com.derivandi.api.processor.SimpleContext;

import javax.lang.model.type.IntersectionType;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static com.derivandi.api.adapter.Adapters.adapt;
import static com.derivandi.api.dsl.JavaDsl.generic;

public class IntersectionImpl extends TypeImpl<IntersectionType> implements JavaGeneric
{
   public IntersectionImpl(SimpleContext context, IntersectionType intersectionType)
   {
      super(context, intersectionType);
   }

   @Override
   public JavaType getBound()
   {
      return getBounds().getFirst();
   }

   @Override
   public List<JavaType> getBounds()
   {
      return getMirror().getBounds().stream()
                        .map(typeMirror -> adapt(getApi(), typeMirror))
                        .toList();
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
      return Optional.empty();
   }

   @Override
   public Object getEnclosing()
   {
      throw new IllegalStateException("can not get the enclosing Object for a generic backed by an intersection type");
   }

   @Override
   public JavaOrigin getOrigin()
   {
      return JavaOrigin.SOURCE_DECLARED;
   }

   @Override
   public JavaErasable erasure()
   {
      return (JavaErasable) adapt(getApi(), adapt(getApi()).toTypes().erasure(getMirror()));
   }

   @Override
   public List<JavaAnnotationUsage> getAnnotationUsages()
   {
      return Collections.emptyList();
   }

   @Override
   public List<JavaAnnotationUsage> getDirectAnnotationUsages()
   {
      return Collections.emptyList();
   }

   @Override
   public String getName()
   {
      return "";
   }

   @Override
   public String renderDeclaration(RenderingContext renderingContext)
   {
      GenericExtendsStep extendsStep = generic().name(getName());

      List<JavaType> bounds = getBounds();
      if (bounds.isEmpty())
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
             "name='" + getName()  + '\'' +
             ", bounds=" + getBounds() +
             '}';
   }
}
