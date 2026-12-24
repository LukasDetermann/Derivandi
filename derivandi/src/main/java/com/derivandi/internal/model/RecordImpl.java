package com.derivandi.internal.model;

import com.derivandi.api.adapter.Adapters;
import com.derivandi.api.adapter.TypeAdapter;
import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.model.JavaGeneric;
import com.derivandi.api.model.JavaRecord;
import com.derivandi.api.model.JavaRecordComponent;
import com.derivandi.api.model.JavaType;
import com.derivandi.api.processor.SimpleContext;

import javax.lang.model.element.TypeElement;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.ExecutableType;
import javax.lang.model.type.TypeMirror;
import java.util.List;

import static com.derivandi.api.adapter.Adapters.adapt;
import static com.derivandi.api.dsl.JavaDsl.innerRecord;
import static com.derivandi.api.dsl.JavaDsl.record;
import static java.util.Arrays.stream;

public class RecordImpl
      extends DeclaredImpl
      implements JavaRecord
{
   public RecordImpl(SimpleContext context, DeclaredType declaredTypeMirror)
   {
      super(context, declaredTypeMirror);
   }

   public RecordImpl(SimpleContext context, TypeElement typeElement)
   {
      super(context, typeElement);
   }

   @Override
   public List<JavaRecordComponent> getRecordComponents()
   {
      return getElement().getRecordComponents()
                         .stream()
                         .map(recordComponentElement -> adapt(getApi(),
                                                              recordComponentElement,
                                                              adapt(getApi()).toTypes().asMemberOf(getMirror(), recordComponentElement),
                                                              (ExecutableType) adapt(getApi()).toTypes().asMemberOf(getMirror(),
                                                                                                                    recordComponentElement.getAccessor())))
                         .toList();
   }

   @Override
   public List<JavaType> getGenericUsages()
   {
      return getMirror().getTypeArguments()
                        .stream()
                        .map(typeMirror -> adapt(getApi(), typeMirror))
                        .toList();
   }

   @Override
   public List<JavaGeneric> getGenericDeclarations()
   {
      return getElement().getTypeParameters()
                         .stream()
                         .map(element -> adapt(getApi(), element))
                         .toList();
   }

   @Override
   public JavaRecord withGenerics(JavaType... generics)
   {
      if (generics.length == 0) {
         return this;
      }
      if (getGenericDeclarations().size() != generics.length)
      {
         throw new IllegalArgumentException(getQualifiedName() +
                                            " has " +
                                            getGenericDeclarations().size() +
                                            " generics. " +
                                            generics.length +
                                            " are provided");
      }
      TypeMirror[] typeMirrors = stream(generics)
            .map(Adapters::adapt)
            .map(TypeAdapter::toTypeMirror)
            .toArray(TypeMirror[]::new);

      return (JavaRecord) adapt(getApi(), adapt(getApi()).toTypes().getDeclaredType(getElement(), typeMirrors));
   }

   @Override
   public JavaRecord capture()
   {
      return (JavaRecord) adapt(getApi(), ((DeclaredType) adapt(getApi()).toTypes().capture(getMirror())));
   }

   @Override
   public JavaRecord erasure()
   {
      return (JavaRecord) adapt(getApi(), ((DeclaredType) adapt(getApi()).toTypes().erasure(getMirror())));
   }

   @Override
   public String renderDeclaration(RenderingContext renderingContext)
   {
      return (switch (getNesting())
              {
                 case OUTER -> record().package_(getPackage());
                 case INNER -> innerRecord().outer(getSurrounding().orElseThrow());
              }).annotate(getDirectAnnotationUsages())
                .modifier(getModifiers())
                .name(getName())
                .component(getRecordComponents())
                .genericDeclaration(getGenericDeclarations())
                .genericUsage(getGenericUsages())
                .implements_(getDirectInterfaces())
                .field(getFields())
                .method(getMethods())
                .constructor(getConstructors())
                .renderDeclaration(renderingContext);
   }

   @Override
   public String renderQualifiedName(RenderingContext renderingContext)
   {
      return getQualifiedName();
   }

   @Override
   public String renderSimpleName(RenderingContext renderingContext)
   {
      return getName();
   }

   @Override
   public String renderType(RenderingContext renderingContext)
   {
      return (switch (getNesting())
              {
                 case OUTER -> record().package_(getPackage());
                 case INNER -> innerRecord().outer(getSurrounding().orElseThrow());
              }).name(getName())
                .genericDeclaration(getGenericDeclarations())
                .genericUsage(getGenericUsages())
                .renderType(renderingContext);
   }

   @Override
   public String renderName(RenderingContext renderingContext)
   {
      return renderingContext.renderName(renderQualifiedName(renderingContext));
   }

   @Override
   public boolean equals(Object other)
   {
      return equals(JavaRecord.class, other);
   }

   @Override
   public String toString()
   {
      return toString("Record");
   }
}
