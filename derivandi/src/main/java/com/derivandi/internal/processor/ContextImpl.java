package com.derivandi.internal.processor;

import com.derivandi.api.adapter.Adapters;
import com.derivandi.api.model.*;
import com.derivandi.api.processor.Constants;
import com.derivandi.api.processor.Context;
import com.derivandi.api.processor.SimpleContext;
import com.derivandi.internal.ApConstantsImpl;
import org.jetbrains.annotations.Nullable;

import javax.annotation.processing.ProcessingEnvironment;
import javax.annotation.processing.RoundEnvironment;
import javax.lang.model.element.*;
import javax.lang.model.util.Elements;
import javax.lang.model.util.Types;
import javax.tools.Diagnostic;
import javax.tools.FileObject;
import javax.tools.StandardLocation;
import java.io.IOException;
import java.io.Writer;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.derivandi.api.adapter.Adapters.adapt;
import static java.util.Optional.ofNullable;
import static java.util.stream.Collectors.toSet;

public class ContextImpl
      implements Context<Object>
{
   private final ProcessingEnvironment processingEnv;
   private final RoundEnvironment roundEnv;
   @Nullable private final Function<Map<String, String>, Object> optionsMapper;
   private final int processingRound;
   private final Types types;
   private final Elements elements;
   private Object optionsCache;

   public ContextImpl(ProcessingEnvironment processingEnv,
                      RoundEnvironment roundEnv,
                      int processingRound,
                      @Nullable Function<Map<String, String>, Object> optionsMapper)
   {
      types = processingEnv.getTypeUtils();
      elements = processingEnv.getElementUtils();
      this.processingRound = processingRound;
      this.processingEnv = processingEnv;
      this.roundEnv = roundEnv;
      this.optionsMapper = optionsMapper;
   }

   private <TYPE> Set<TYPE> getAnnotated(String qualifiedAnnotation, java.lang.Class<TYPE> typeClass)
   {
      TypeElement annotation = getProcessingEnv().getElementUtils().getTypeElement(qualifiedAnnotation);
      if (annotation == null || !annotation.getKind().equals(ElementKind.ANNOTATION_TYPE))
      {
         throw new IllegalArgumentException("No annotation found with qualified name \"" + qualifiedAnnotation + "\"");
      }
      return getAnnotated(annotation, typeClass);
   }

   private <TYPE> Set<TYPE> getAnnotated(TypeElement annotation, java.lang.Class<TYPE> typeClass)
   {
      return getRoundEnv().getElementsAnnotatedWith(annotation).stream()
                          .map(element ->
                               {
                                  if (element.getKind().isExecutable())
                                  {
                                     return (JavaAnnotationable) Adapters.adapt(getApi(), ((ExecutableElement) element));
                                  }
                                  return ((JavaAnnotationable) Adapters.adapt(getApi(), element));
                               })
                          .filter(typeClass::isInstance)
                          .map(typeClass::cast)
                          .collect(toSet());
   }

   private <RESULT> Set<RESULT> getAnnotated(JavaQualifiedNameable input, java.lang.Class<RESULT> resultClass)
   {
      if (input instanceof JavaAnnotation annotationLangModel)
      {
         return getAnnotated(adapt(annotationLangModel).toTypeElement(), resultClass);
      }
      return getAnnotated(input.getQualifiedName(), resultClass);
   }

   @Override
   public Set<JavaAnnotationable> getAnnotatedWith(String qualifiedAnnotation)
   {
      return getAnnotated(qualifiedAnnotation, JavaAnnotationable.class);
   }

   @Override
   public Set<JavaAnnotationable> getAnnotatedWith(JavaAnnotation annotation)
   {
      return getAnnotated(annotation, JavaAnnotationable.class);
   }

   @Override
   public Set<JavaDeclared> getDeclaredAnnotatedWith(String qualifiedAnnotation)
   {
      return getAnnotated(qualifiedAnnotation, JavaDeclared.class);
   }

   @Override
   public Set<JavaDeclared> getDeclaredAnnotatedWith(JavaAnnotation annotation)
   {
      return getAnnotated(annotation, JavaDeclared.class);
   }

   @Override
   public Set<JavaClass> getClassesAnnotatedWith(String qualifiedAnnotation)
   {
      return getAnnotated(qualifiedAnnotation, JavaClass.class);
   }

   @Override
   public Set<JavaClass> getClassesAnnotatedWith(JavaAnnotation annotation)
   {
      return getAnnotated(annotation, JavaClass.class);
   }

   @Override
   public Set<JavaEnum> getEnumsAnnotatedWith(String qualifiedAnnotation)
   {
      return getAnnotated(qualifiedAnnotation, JavaEnum.class);
   }

   @Override
   public Set<JavaEnum> getEnumsAnnotatedWith(JavaAnnotation annotation)
   {
      return getAnnotated(annotation, JavaEnum.class);
   }

   @Override
   public Set<JavaInterface> getInterfacesAnnotatedWith(String qualifiedAnnotation)
   {
      return getAnnotated(qualifiedAnnotation, JavaInterface.class);
   }

   @Override
   public Set<JavaInterface> getInterfacesAnnotatedWith(JavaAnnotation annotation)
   {
      return getAnnotated(annotation, JavaInterface.class);
   }

   @Override
   public Set<JavaRecord> getRecordsAnnotatedWith(String qualifiedAnnotation)
   {
      return getAnnotated(qualifiedAnnotation, JavaRecord.class);
   }

   @Override
   public Set<JavaRecord> getRecordsAnnotatedWith(JavaAnnotation annotation)
   {
      return getAnnotated(annotation, JavaRecord.class);
   }

   @Override
   public Set<JavaField> getFieldsAnnotatedWith(String qualifiedAnnotation)
   {
      return getAnnotated(qualifiedAnnotation, JavaField.class);
   }

   @Override
   public Set<JavaField> getFieldsAnnotatedWith(JavaAnnotation annotation)
   {
      return getAnnotated(annotation, JavaField.class);
   }

   @Override
   public Set<JavaParameter> getParametersAnnotatedWith(String qualifiedAnnotation)
   {
      return getAnnotated(qualifiedAnnotation, JavaParameter.class);
   }

   @Override
   public Set<JavaParameter> getParametersAnnotatedWith(JavaAnnotation annotation)
   {
      return getAnnotated(annotation, JavaParameter.class);
   }

   @Override
   public Set<JavaMethod> getMethodsAnnotatedWith(String qualifiedAnnotation)
   {
      return getAnnotated(qualifiedAnnotation, JavaMethod.class);
   }

   @Override
   public Set<JavaMethod> getMethodsAnnotatedWith(JavaAnnotation annotation)
   {
      return getAnnotated(annotation, JavaMethod.class);
   }

   @Override
   public Set<JavaConstructor> getConstructorsAnnotatedWith(String qualifiedAnnotation)
   {
      return getAnnotated(qualifiedAnnotation, JavaConstructor.class);
   }

   @Override
   public Set<JavaConstructor> getConstructorsAnnotatedWith(JavaAnnotation annotation)
   {
      return getAnnotated(annotation, JavaConstructor.class);
   }

   @Override
   public Set<JavaAnnotation> getAnnotationsAnnotatedWith(String qualifiedAnnotation)
   {
      return getAnnotated(qualifiedAnnotation, JavaAnnotation.class);
   }

   @Override
   public Set<JavaAnnotation> getAnnotationsAnnotatedWith(JavaAnnotation annotation)
   {
      return getAnnotated(annotation, JavaAnnotation.class);
   }

   @Override
   public Set<JavaPackage> getPackagesAnnotatedWith(String qualifiedAnnotation)
   {
      return getAnnotated(qualifiedAnnotation, JavaPackage.class);
   }

   @Override
   public Set<JavaPackage> getPackagesAnnotatedWith(JavaAnnotation annotation)
   {
      return getAnnotated(annotation, JavaPackage.class);
   }

   @Override
   public Set<JavaGeneric> getGenericDeclarationsAnnotatedWith(String qualifiedAnnotation)
   {
      return getAnnotated(qualifiedAnnotation, JavaGeneric.class);
   }

   @Override
   public Set<JavaGeneric> getGenericsAnnotatedWith(JavaAnnotation annotation)
   {
      return getAnnotated(annotation, JavaGeneric.class);
   }

   @Override
   public Set<JavaModule> getModulesAnnotatedWith(String qualifiedAnnotation)
   {
      return getAnnotated(qualifiedAnnotation, JavaModule.class);
   }

   @Override
   public Set<JavaModule> getModulesAnnotatedWith(JavaAnnotation annotation)
   {
      return getAnnotated(annotation, JavaModule.class);
   }

   @Override
   public Set<JavaRecordComponent> getRecordComponentsAnnotatedWith(String qualifiedAnnotation)
   {
      return getAnnotated(qualifiedAnnotation, JavaRecordComponent.class);
   }

   @Override
   public Set<JavaRecordComponent> getRecordComponentsAnnotatedWith(JavaAnnotation annotation)
   {
      return getAnnotated(annotation, JavaRecordComponent.class);
   }

   @Override
   public void writeAndCompileSourceFile(String qualifiedName, String content)
   {
      try (Writer writer = getProcessingEnv().getFiler().createSourceFile(qualifiedName).openWriter())
      {
         writer.write(content);
      }
      catch (IOException e)
      {
         throw new RuntimeException(e);
      }
   }

   @Override
   public void writeClassFile(String qualifiedName, String content)
   {
      try (Writer writer = getProcessingEnv().getFiler().createClassFile(qualifiedName).openWriter())
      {
         writer.write(content);
      }
      catch (IOException e)
      {
         throw new RuntimeException(e);
      }
   }

   @Override
   public void writeResource(StandardLocation location, String moduleAndPkg, String relativePath, String content)
   {
      try (Writer writer = getProcessingEnv().getFiler().createResource(location, moduleAndPkg, relativePath).openWriter())
      {
         writer.write(content);
      }
      catch (IOException e)
      {
         throw new RuntimeException(e);
      }
   }

   @Override
   public FileObject readResource(StandardLocation location, String moduleAndPkg, String relativePath) throws IOException
   {
      return getProcessingEnv().getFiler().getResource(location, moduleAndPkg, relativePath);
   }

   @Override
   public boolean isProcessingOver()
   {
      return getRoundEnv().processingOver();
   }

   @Override
   public boolean isFirstRound()
   {
      return processingRound == 0;
   }

   @Override
   public int getProcessingRound()
   {
      return processingRound;
   }

   @Override
   public void logAndRaiseError(String msg)
   {
      processingEnv.getMessager().printMessage(Diagnostic.Kind.ERROR, msg);
   }

   @Override
   public void logInfo(String msg)
   {
      processingEnv.getMessager().printMessage(Diagnostic.Kind.NOTE, msg);
   }

   @Override
   public void logWarning(String msg)
   {
      processingEnv.getMessager().printMessage(Diagnostic.Kind.MANDATORY_WARNING, msg);
   }

   @Override
   public void logAndRaiseErrorAt(JavaAnnotationable annotationable, String msg)
   {
      processingEnv.getMessager().printMessage(Diagnostic.Kind.ERROR, msg, adapt(annotationable).toElement());
   }

   @Override
   public void logInfoAt(JavaAnnotationable annotationable, String msg)
   {
      processingEnv.getMessager().printMessage(Diagnostic.Kind.NOTE, msg, adapt(annotationable).toElement());
   }

   @Override
   public void logWarningAt(JavaAnnotationable annotationable, String msg)
   {
      processingEnv.getMessager().printMessage(Diagnostic.Kind.MANDATORY_WARNING, msg, adapt(annotationable).toElement());
   }

   @Override
   public List<JavaModule> getModules()
   {
      return elements.getAllModuleElements()
                     .stream()
                     .map(moduleElement -> adapt(this, moduleElement))
                     .toList();
   }

   @Override
   public Optional<JavaModule> getModule(String name)
   {
      return ofNullable(elements.getModuleElement(name))
            .map(moduleElement -> adapt(this, moduleElement));
   }

   @Override
   public JavaModule getModuleOrThrow(String name)
   {
      return getModule(name).orElseThrow();
   }

   @Override
   public List<JavaPackage> getPackage(String qualifiedName)
   {
      return elements.getAllPackageElements(qualifiedName)
                     .stream()
                     .map(packageElement -> adapt(this, packageElement))
                     .toList();
   }

   @Override
   public List<JavaPackage> getPackages()
   {
      return elements.getAllModuleElements()
                     .stream()
                     .flatMap(moduleElement -> moduleElement.getEnclosedElements().stream())
                     .map(PackageElement.class::cast)
                     .map(packageElement -> adapt(this, packageElement))
                     .toList();
   }

   @Override
   public Optional<JavaPackage> getPackage(String qualifiedModuleName, String qualifiedPackageName)
   {
      return getPackage(getModuleOrThrow(qualifiedModuleName), qualifiedPackageName);
   }

   @Override
   public JavaPackage getPackageOrThrow(String qualifiedModuleName, String qualifiedPackageName)
   {
      return getPackage(qualifiedModuleName, qualifiedPackageName).orElseThrow();
   }

   @Override
   public Optional<JavaPackage> getPackage(JavaModule module, String qualifiedPackageName)
   {
      return ofNullable(elements.getPackageElement(adapt(module).toModuleElement(), qualifiedPackageName))
            .map(packageElement -> adapt(this, packageElement));
   }

   @Override
   public JavaPackage getPackageOrThrow(JavaModule module, String qualifiedPackageName)
   {
      return getPackage(module, qualifiedPackageName).orElseThrow();
   }

   @Override
   public Optional<JavaDeclared> getDeclared(String qualifiedName)
   {
      return ofNullable(elements.getTypeElement(qualifiedName))
            .map(typeElement -> adapt(this, typeElement));
   }

   @Override
   public List<JavaDeclared> getDeclared()
   {
      return getPackages()
            .stream()
            .flatMap(packageType -> packageType.getDeclared().stream())
            .toList();
   }

   @Override
   public Constants getConstants()
   {
      return new ApConstantsImpl(this);
   }

   public static Set<JavaModifier> getModifiers(Element element)
   {
      Set<JavaModifier> result = element.getModifiers().stream().map(ContextImpl::mapModifier).collect(Collectors.toSet());
      if ((element.getKind().isExecutable() || element.getKind().isDeclaredType() || element.getKind().isVariable()) &&
          !result.contains(JavaModifier.PUBLIC) &&
          !result.contains(JavaModifier.PROTECTED) &&
          !result.contains(JavaModifier.PRIVATE))
      {
         result.add(JavaModifier.PACKAGE_PRIVATE);
      }
      return Collections.unmodifiableSet(result);
   }

   private static JavaModifier mapModifier(javax.lang.model.element.Modifier modifier)
   {
      return switch (modifier)
      {
         case PUBLIC -> JavaModifier.PUBLIC;
         case PROTECTED -> JavaModifier.PROTECTED;
         case PRIVATE -> JavaModifier.PRIVATE;
         case ABSTRACT -> JavaModifier.ABSTRACT;
         case STATIC -> JavaModifier.STATIC;
         case SEALED -> JavaModifier.SEALED;
         case NON_SEALED -> JavaModifier.NON_SEALED;
         case FINAL -> JavaModifier.FINAL;
         case STRICTFP -> JavaModifier.STRICTFP;
         case DEFAULT -> JavaModifier.DEFAULT;
         case TRANSIENT -> JavaModifier.TRANSIENT;
         case VOLATILE -> JavaModifier.VOLATILE;
         case SYNCHRONIZED -> JavaModifier.SYNCHRONIZED;
         case NATIVE -> JavaModifier.NATIVE;
      };
   }

   @Override
   public Object getOptions()
   {
      if (optionsMapper == null)
      {
         throw new IllegalStateException();
      }
      if (optionsCache == null)
      {
         optionsCache = optionsMapper.apply(processingEnv.getOptions());
      }
      return optionsCache;
   }

   public Types getTypes()
   {
      return types;
   }

   public Elements getElements()
   {
      return elements;
   }

   public SimpleContext getApi()
   {
      return this;
   }

   public ProcessingEnvironment getProcessingEnv()
   {
      return processingEnv;
   }

   public RoundEnvironment getRoundEnv()
   {
      return roundEnv;
   }
}
