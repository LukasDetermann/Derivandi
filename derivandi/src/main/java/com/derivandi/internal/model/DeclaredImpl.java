package com.derivandi.internal.model;

import com.derivandi.api.model.*;
import com.derivandi.api.processor.SimpleContext;
import com.derivandi.internal.processor.ContextImpl;

import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.VariableElement;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.ExecutableType;
import javax.lang.model.type.TypeKind;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.util.ElementFilter;
import java.util.*;

import static com.derivandi.api.adapter.Adapters.adapt;
import static java.util.Collections.unmodifiableList;
import static java.util.Optional.ofNullable;

public class DeclaredImpl extends TypeImpl<DeclaredType>
{
   private final TypeElement typeElement;

   DeclaredImpl(SimpleContext context, DeclaredType declaredTypeMirror)
   {
      super(context, declaredTypeMirror);
      this.typeElement = (TypeElement) declaredTypeMirror.asElement();
   }

   DeclaredImpl(SimpleContext context, TypeElement typeElement)
   {
      super(context, (DeclaredType) typeElement.asType());
      this.typeElement = typeElement;
   }

   public Set<JavaModifier> getModifiers()
   {
      return ContextImpl.getModifiers(getElement());
   }

   public boolean isSubtypeOf(JavaReferenceType referenceType)
   {
      TypeMirror typemirror = switch (referenceType)
      {
         case JavaArray array -> adapt(array).toArrayType();
         case JavaGeneric generic -> adapt(generic).toTypeVariable();
         case JavaDeclared declared -> adapt(declared).toDeclaredType();
      };

      return adapt(getApi()).toTypes().isSubtype(getMirror(), typemirror);
   }

   public TypeElement getElement()
   {
      return typeElement;
   }

   public JavaNestingKind getNesting()
   {
      return switch (getElement().getNestingKind())
      {
         case MEMBER -> JavaNestingKind.INNER;
         case TOP_LEVEL -> JavaNestingKind.OUTER;
         default -> throw new IllegalStateException();
      };
   }

   public List<JavaField> getFields()
   {
      return getElement().getEnclosedElements()
                         .stream()
                         .filter(element -> element.getKind().equals(ElementKind.FIELD))
                         .map(VariableElement.class::cast)
                         .map(variableElement -> adapt(getApi(),
                                                       variableElement,
                                                       adapt(getApi()).toTypes().asMemberOf(getMirror(), variableElement)))
                         .map(JavaField.class::cast)
                         .toList();
   }

   public List<JavaMethod> getMethods()
   {
      return ElementFilter.methodsIn(getElement().getEnclosedElements())
                          .stream()
                          .map(element -> adapt(getApi(),
                                                element,
                                                (ExecutableType) adapt(getApi()).toTypes()
                                                                                .asMemberOf(getMirror(), element)))
                          .map(JavaMethod.class::cast)
                          .toList();
   }

   public List<JavaConstructor> getConstructors()
   {
      return ElementFilter.constructorsIn(getElement().getEnclosedElements())
                          .stream()
                          .map(element -> adapt(getApi(),
                                                element,
                                                (ExecutableType) adapt(getApi()).toTypes()
                                                                                .asMemberOf(getMirror(), element)))
                          .map(JavaConstructor.class::cast)
                          .toList();
   }

   public List<JavaDeclared> getDirectSuperTypes()
   {
      return adapt(getApi()).toTypes()
                        .directSupertypes(getMirror())
                        .stream()
                        .map(typeMirror1 -> adapt(getApi(), ((DeclaredType) typeMirror1)))
                        .toList();
   }

   public List<JavaDeclared> getSuperTypes()
   {
      List<JavaDeclared> found = new ArrayList<>();
      Set<JavaDeclared> visited = new HashSet<>();
      visited.add((JavaDeclared) this);
      Queue<JavaDeclared> pending = new ArrayDeque<>();
      for (JavaDeclared directSupertype : getDirectSuperTypes())
      {
         if (visited.add(directSupertype))
         {
            pending.add(directSupertype);
         }
      }
      while (!pending.isEmpty())
      {
         JavaDeclared declared = pending.remove();
         found.add(declared);
         for (JavaDeclared directSupertype : declared.getDirectSuperTypes())
         {
            if (visited.add(directSupertype))
            {
               pending.add(directSupertype);
            }
         }
      }
      return unmodifiableList(found);
   }

   public String getQualifiedName()
   {
      return getElement().getQualifiedName().toString();
   }

   public String getBinaryName()
   {
      return adapt(getApi()).toElements().getBinaryName(getElement()).toString();
   }

   public JavaArray asArray()
   {
      return adapt(getApi(), adapt(getApi()).toTypes().getArrayType(getMirror()));
   }

   public Optional<JavaDeclared> getSurrounding()
   {
      if (getModifiers().contains(JavaModifier.STATIC)) {
         Element enclosingElement = getElement().getEnclosingElement();
         if (!enclosingElement.getKind().isDeclaredType())
         {
            return Optional.empty();
         }
         return Optional.of((JavaDeclared) adapt(getApi(), enclosingElement));
      }
      TypeMirror enclosingType = getMirror().getEnclosingType();
      if (!TypeKind.DECLARED.equals(enclosingType.getKind())){
         return Optional.empty();
      }
      return Optional.of(adapt(getApi(), (DeclaredType) enclosingType));
   }

   public Optional<JavaDeclared> getOutermostSurrounding()
   {
      TypeElement outermost = adapt(getApi()).toElements().getOutermostTypeElement(getElement());
      if (outermost == null)
      {
         return Optional.empty();
      }
      return Optional.of(adapt(getApi(), outermost));
   }

   public JavaOrigin getOrigin()
   {
      return adapt(adapt(getApi()).toElements().getOrigin(getElement()));
   }

   public JavaWildcard asExtendsWildcard()
   {
      return adapt(getApi(), adapt(getApi()).toTypes().getWildcardType(getMirror(), null));
   }

   public JavaWildcard asSuperWildcard()
   {
      return adapt(getApi(), adapt(getApi()).toTypes().getWildcardType(null, getMirror()));
   }

   public List<JavaInterface> getDirectInterfaces()
   {
      return getDirectSuperTypes().stream()
                                  .filter(JavaInterface.class::isInstance)
                                  .map(JavaInterface.class::cast)
                                  .toList();
   }

   public List<JavaInterface> getInterfaces()
   {
      return getSuperTypes().stream()
                            .filter(declared -> declared instanceof JavaInterface)
                            .map(JavaInterface.class::cast)
                            .toList();
   }

   public JavaPackage getPackage()
   {
      return adapt(getApi(), adapt(getApi()).toElements().getPackageOf(getElement()));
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

   @Override
   public boolean isSameType(JavaType type)
   {
      return type instanceof JavaDeclared declared &&
             adapt(getApi()).toTypes().isSameType(getMirror(), adapt(declared).toDeclaredType());
   }

   @Override
   public int hashCode()
   {
      return Objects.hash(getQualifiedName());
   }

   protected boolean equals(Class<? extends JavaDeclared> type, Object other)
   {
      if (other == this)
      {
         return true;
      }
      if (!type.isInstance(other))
      {
         return false;
      }
      JavaDeclared declared = (JavaDeclared) other;

      return Objects.equals(getQualifiedName(), declared.getQualifiedName());
   }

   protected String toString(String type)
   {
      return type + "{" +
             "qualifiedName='" + getQualifiedName()  + '\'' +
             '}';
   }
}
