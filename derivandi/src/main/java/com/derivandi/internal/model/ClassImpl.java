package com.derivandi.internal.model;

import com.derivandi.api.adapter.Adapters;
import com.derivandi.api.adapter.TypeAdapter;
import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.dsl.class_.ClassGenericStep;
import com.derivandi.api.model.*;
import com.derivandi.api.processor.SimpleContext;

import javax.lang.model.element.TypeElement;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.TypeMirror;
import java.util.List;
import java.util.Optional;

import static com.derivandi.api.adapter.Adapters.adapt;
import static com.derivandi.api.dsl.JavaDsl.class_;
import static com.derivandi.api.dsl.JavaDsl.innerClass;
import static java.util.Arrays.stream;

public class ClassImpl
      extends DeclaredImpl
      implements JavaClass
{
   private List<JavaBeanProperty> javaBeanPropertiesCache;

   public ClassImpl(SimpleContext context, DeclaredType declaredTypeMirror)
   {
      super(context, declaredTypeMirror);
   }

   public ClassImpl(SimpleContext context, TypeElement typeElement)
   {
      super(context, typeElement);
   }

   @Override
   public boolean isAssignable(JavaType type)
   {
      return adapt(getApi()).toTypes().isAssignable(getMirror(), adapt(type).toTypeMirror());
   }

   @Override
   public Optional<JavaClass> getSuperClass()
   {
      return getDirectSuperTypes().stream()
                                  .filter(JavaClass.class::isInstance)
                                  .map(JavaClass.class::cast)
                                  .findFirst();
   }

   @Override
   public List<JavaClass> getPermittedSubclasses()
   {
      return getElement().getPermittedSubclasses()
                         .stream()
                         .map(typeMirror -> adapt(getApi(), ((DeclaredType) typeMirror)))
                         .map(JavaClass.class::cast)
                         .toList();
   }

   @Override
   public List<JavaBeanProperty> getProperties()
   {
      if (javaBeanPropertiesCache == null) {
         javaBeanPropertiesCache = PropertyFactory.of(this);
      }
      return javaBeanPropertiesCache;
   }

   @Override
   public List<JavaType> getGenericUsages()
   {
      return getMirror().getTypeArguments()
                        .stream()
                        .map(typeMirror -> Adapters.adapt(getApi(), typeMirror))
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
   public JavaClass withGenerics(JavaType... generics)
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
      Optional<JavaDeclared> outerType = getSurrounding();
      if (!isStatic() && outerType.isPresent() &&
          (outerType.get() instanceof JavaInterface anInterface &&
           !anInterface.getGenericDeclarations().isEmpty() ||
           outerType.get() instanceof JavaClass aClass1 && !aClass1.getGenericDeclarations().isEmpty()))
      {
         throw new IllegalArgumentException("cant add generics to " +
                                            getQualifiedName() +
                                            " when the class is not static and the outer class has generics");
      }
      TypeMirror[] typeMirrors = stream(generics)
            .map(Adapters::adapt)
            .map(TypeAdapter::toTypeMirror)
            .toArray(TypeMirror[]::new);

      return (JavaClass) adapt(getApi(), adapt(getApi()).toTypes().getDeclaredType(getElement(), typeMirrors));
   }

   @Override
   public JavaClass capture()
   {
      return (JavaClass) adapt(getApi(), ((DeclaredType) adapt(getApi()).toTypes().capture(getMirror())));
   }

   @Override
   public JavaPrimitive asUnboxed()
   {
      try {
         return adapt(getApi(), adapt(getApi()).toTypes().unboxedType(getMirror()));
      } catch (IllegalArgumentException e) {
         throw new IllegalArgumentException(getQualifiedName() + " can not be unboxed");
      }
   }

   @Override
   public JavaClass erasure()
   {
      return (JavaClass) adapt(getApi(), ((DeclaredType) adapt(getApi()).toTypes().erasure(getMirror())));
   }

   @Override
   public String renderDeclaration(RenderingContext renderingContext)
   {
      ClassGenericStep extendsStep = (switch (getNesting())
                                      {
                                         case OUTER -> class_().package_(getPackage());
                                         case INNER -> innerClass().outer(getSurrounding().orElseThrow());
                                      }).annotate(getDirectAnnotationUsages())
                                        .modifier(getModifiers())
                                        .name(getName())
                                        .genericDeclaration(getGenericDeclarations())
                                        .genericUsage(getGenericUsages());

      return getSuperClass()
            .map(extendsStep::extends_)
            .orElse(extendsStep)
            .implements_(getDirectInterfaces())
            .permits(getPermittedSubclasses())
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
                 case OUTER -> class_().package_(getPackage());
                 case INNER -> {
                    JavaDeclared surrounding = getSurrounding().orElseThrow();
                    if (isStatic()) {
                       yield innerClass().outer((switch (surrounding) {
                          case JavaClass javaClass -> javaClass.erasure();
                          case JavaInterface javaInterface -> javaInterface.erasure();
                          case JavaRecord javaRecord -> javaRecord.erasure();
                          case JavaAnnotation ignored -> surrounding;
                          case JavaUnresolved ignored -> surrounding;
                          case JavaEnum ignored -> surrounding;
                       }
                       ));
                    }
                    yield innerClass().outer(surrounding);
                 }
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
      return equals(JavaClass.class, other);
   }

   @Override
   public String toString()
   {
      return toString("Class");
   }
}
