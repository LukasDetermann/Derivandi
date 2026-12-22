package com.derivandi.internal.model;

import com.derivandi.api.adapter.Adapters;
import com.derivandi.api.model.*;
import com.derivandi.api.processor.SimpleContext;
import com.derivandi.internal.processor.ContextImpl;

import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.VariableElement;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.ExecutableType;
import javax.lang.model.type.TypeKind;
import javax.lang.model.type.TypeMirror;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.IntStream;

import static com.derivandi.api.adapter.Adapters.adapt;
import static java.util.Optional.ofNullable;


public abstract class ExecutableImpl
{
   private final SimpleContext context;
   private final ExecutableElement executableElement;
   private final ExecutableType executableType;

   protected ExecutableImpl(SimpleContext context, ExecutableElement executableElement, ExecutableType executableType)
   {
      this.context = context;
      this.executableElement = executableElement;
      this.executableType = executableType;
   }

   public Set<JavaModifier> getModifiers()
   {
      return ContextImpl.getModifiers(getElement());
   }

   public JavaResult getResult()
   {
      return new ResultImpl(getApi(), getMirror().getReturnType());
   }

   public JavaType getResultType()
   {
      return adapt(getApi(), getMirror().getReturnType());
   }

   public List<JavaType> getParameterTypes()
   {
      return getMirror().getParameterTypes()
                        .stream()
                        .map(typeMirror -> Adapters.adapt(getApi(), typeMirror))
                        .toList();
   }

   public Optional<JavaDeclared> getReceiverType()
   {
      TypeMirror receiverType = getMirror().getReceiverType();
      if (receiverType == null || receiverType.getKind().equals(TypeKind.NONE))
      {
         return Optional.empty();
      }
      return Optional.of(adapt(getApi(), ((DeclaredType) receiverType)));
   }

   public Optional<JavaReceiver> getReceiver()
   {
      TypeMirror receiverType = getMirror().getReceiverType();
      if (receiverType == null || receiverType.getKind().equals(TypeKind.NONE))
      {
         return Optional.empty();
      }
      return Optional.of(new ReceiverImpl(getApi(), getMirror().getReceiverType()));
   }

   public List<JavaThrownType> getThrows()
   {
      return getMirror().getThrownTypes()
                        .stream()
                        .map(typeMirror -> Adapters.adapt(getApi(), typeMirror))
                        .map(JavaThrownType.class::cast)
                        .toList();
   }

   public boolean isBridge()
   {
      return adapt(getApi()).toElements().isBridge(getElement());
   }

   public boolean isDeprecated()
   {
      return adapt(getApi()).toElements().isDeprecated(getElement());
   }

   public JavaOrigin getOrigin()
   {
      return adapt(adapt(getApi()).toElements().getOrigin(getElement()));
   }

   public boolean isVarArgs()
   {
      return getElement().isVarArgs();
   }

   public JavaDeclared getSurrounding()
   {
      return adapt(getApi(), ((TypeElement) getElement().getEnclosingElement()));
   }

   public ExecutableElement getElement()
   {
      return executableElement;
   }

   public boolean overrides(JavaMethod method)
   {
      return adapt(getApi()).toElements().overrides(getElement(),
                                                    adapt(method).toExecutableElement(),
                                                    adapt(getSurrounding()).toTypeElement());
   }

   public boolean overwrittenBy(JavaMethod method)
   {
      return adapt(getApi()).toElements().overrides(adapt(method).toExecutableElement(),
                                                    getElement(),
                                                    adapt(method.getSurrounding()).toTypeElement());
   }

   public boolean isSubsignatureOf(JavaExecutable executable)
   {
      return adapt(getApi()).toTypes().isSubsignature(getMirror(), adapt(executable).toExecutableType());
   }

   public boolean isSubsignatureFor(JavaExecutable executable)
   {
      return adapt(getApi()).toTypes().isSubsignature(adapt(executable).toExecutableType(), getMirror());
   }

   public boolean sameParameterTypes(JavaMethod method)
   {
      return adapt(getApi()).toTypes().isSubsignature(getMirror(), adapt(method).toExecutableType());
   }

   public List<JavaParameter> getParameters()
   {
      List<? extends VariableElement> parameters = getElement().getParameters();
      List<? extends TypeMirror> parameterTypes = getMirror().getParameterTypes();
      return IntStream.range(0, parameters.size())
                         .mapToObj(index -> Adapters.adapt(getApi(),
                                                           parameters.get(index),
                                                           parameterTypes.get(index)))
                         .map(JavaParameter.class::cast)
                         .toList();
   }

   public List<JavaGeneric> getGenericDeclarations()
   {
      return getElement().getTypeParameters()
                         .stream()
                         .map(element -> adapt(getApi(), element))
                         .toList();
   }

   public JavaModule getModule()
   {
      return adapt(getApi(), adapt(getApi()).toElements().getModuleOf(getElement()));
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
      return adapt(getApi(), getElement(), adapt(getApi()).toElements().getAllAnnotationMirrors(getElement()));
   }

   public List<JavaAnnotationUsage> getDirectAnnotationUsages()
   {
      return adapt(getApi(), getElement(), getElement().getAnnotationMirrors());
   }

   public SimpleContext getApi()
   {
      return context;
   }

   public ExecutableType getMirror()
   {
      return executableType;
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
                          getParameterTypes(),
                          getParameters(),
                          getModifiers());
   }

   @Override
   public boolean equals(Object other)
   {
      if (other == this)
      {
         return true;
      }
      if (!(other instanceof JavaExecutable otherExecutable))
      {
         return false;
      }
      return Objects.equals(getName(), otherExecutable.getName()) &&
             Objects.equals(getParameters(), otherExecutable.getParameters()) &&
             Objects.equals(getModifiers(), otherExecutable.getModifiers());
   }
}
