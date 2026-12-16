package com.derivandi.api.adapter;

import com.derivandi.api.model.*;

import javax.lang.model.element.Element;

public class AnnotationableAdapter
{
   private final JavaAnnotationable annotationable;

   AnnotationableAdapter(JavaAnnotationable annotationable)
   {
      this.annotationable = annotationable;
   }

   public Element toElement()
   {
      return switch (annotationable)
      {
         case JavaDeclared declared -> new DeclaredAdapter(declared).toTypeElement();
         case JavaExecutable executable -> new ExecutableAdapter(executable).toExecutableElement();
         case JavaGeneric generic -> new GenericAdapter(generic).toTypeParameterElement();
         case JavaModule module -> new ModuleAdapter(module).toModuleElement();
         case JavaPackage aPackage -> new PackageAdapter(aPackage).toPackageElement();
         case JavaRecordComponent recordComponent -> new RecordComponentAdapter(recordComponent).toRecordComponentElement();
         case JavaVariable variable -> new VariableAdapter(variable).toVariableElement();
         case null, default -> throw new IllegalArgumentException();
      };
   }
}
