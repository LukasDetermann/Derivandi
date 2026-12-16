package com.derivandi.api.processor;

import com.derivandi.api.dsl.declared.DeclaredRenderable;
import com.derivandi.api.dsl.module.ModuleRenderable;
import com.derivandi.api.dsl.package_.PackageRenderable;
import com.derivandi.api.model.*;

import javax.tools.FileObject;
import javax.tools.StandardLocation;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static com.derivandi.api.dsl.RenderingContext.createRenderingContext;

/**
 * This is the core class for a lightweight wrapper around the java annotationProcessor api. The {@link SimpleContext} is transient. Meaning you can
 * transition between using the derivandi and the java annotation processor api from line to line if you so wish.
 * <br><br>
 *
 * <h2>Usage:</h2>
 *
 * <ul>
 *    <li>get anything that is annotated {@link #getAnnotatedWith(String)}</li>
 *    <li>get already compiled sources {@link #getDeclaredOrThrow(String)} for example</li>
 *    <li>get constants {@link #getConstants()}</li>
 *    <li>log using {@link #logAndRaiseError(String)} or log at {@link #logAndRaiseErrorAt(JavaAnnotationable, String)}</li>
 * </ul>
 *
 * @see DerivandiProcessor
 * @see JavaType
 */
public interface SimpleContext
{
   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaAnnotationable> getAnnotatedWith(String qualifiedAnnotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaAnnotationable> getAnnotatedWith(JavaAnnotation annotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaDeclared> getDeclaredAnnotatedWith(String qualifiedAnnotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaDeclared> getDeclaredAnnotatedWith(JavaAnnotation annotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaClass> getClassesAnnotatedWith(String qualifiedAnnotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaClass> getClassesAnnotatedWith(JavaAnnotation annotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaEnum> getEnumsAnnotatedWith(String qualifiedAnnotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaEnum> getEnumsAnnotatedWith(JavaAnnotation annotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaInterface> getInterfacesAnnotatedWith(String qualifiedAnnotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaInterface> getInterfacesAnnotatedWith(JavaAnnotation annotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaRecord> getRecordsAnnotatedWith(String qualifiedAnnotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaRecord> getRecordsAnnotatedWith(JavaAnnotation annotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaField> getFieldsAnnotatedWith(String qualifiedAnnotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaField> getFieldsAnnotatedWith(JavaAnnotation annotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaParameter> getParametersAnnotatedWith(String qualifiedAnnotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaParameter> getParametersAnnotatedWith(JavaAnnotation annotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaMethod> getMethodsAnnotatedWith(String qualifiedAnnotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaMethod> getMethodsAnnotatedWith(JavaAnnotation annotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaConstructor> getConstructorsAnnotatedWith(String qualifiedAnnotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaConstructor> getConstructorsAnnotatedWith(JavaAnnotation annotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaAnnotation> getAnnotationsAnnotatedWith(String qualifiedAnnotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaAnnotation> getAnnotationsAnnotatedWith(JavaAnnotation annotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaPackage> getPackagesAnnotatedWith(String qualifiedAnnotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaPackage> getPackagesAnnotatedWith(JavaAnnotation annotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaGeneric> getGenericDeclarationsAnnotatedWith(String qualifiedAnnotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaGeneric> getGenericsAnnotatedWith(JavaAnnotation annotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaModule> getModulesAnnotatedWith(String qualifiedAnnotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaModule> getModulesAnnotatedWith(JavaAnnotation annotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaRecordComponent> getRecordComponentsAnnotatedWith(String qualifiedAnnotation);

   /**
    * Looks up annotated elements in currently compiled code. <br>
    * Annotation processing happens in rounds.
    * If a processor generates sources the next round will contain only these.
    *
    * @see #writeAndCompileSourceFile(String, String)
    * @see #writeClassFile(String, String)
    */
   Set<JavaRecordComponent> getRecordComponentsAnnotatedWith(JavaAnnotation annotation);

   /**
    * the created file will be registered for the next annotation processor round. writes .java files
    */
   void writeAndCompileSourceFile(String qualifiedName, String content);

   /**
    * the created file will be registered for the next annotation processor round. writes .java files
    */
   default void writeAndCompileSourceFile(DeclaredRenderable declaredRenderable)
   {
      writeAndCompileSourceFile(declaredRenderable.renderQualifiedName(createRenderingContext()),
                                declaredRenderable.renderDeclaration(createRenderingContext()));
   }

   /**
    * the created file will be registered for the next annotation processor round. writes .java files
    */
   default void writeAndCompileSourceFile(ModuleRenderable moduleRenderable)
   {
      writeAndCompileSourceFile(moduleRenderable.renderQualifiedName(createRenderingContext()),
                                moduleRenderable.renderModuleInfo(createRenderingContext()));
   }

   /**
    * the created file will be registered for the next annotation processor round. writes .java files
    */
   default void writeAndCompileSourceFile(PackageRenderable packageRenderable)
   {
      writeAndCompileSourceFile(packageRenderable.renderQualifiedName(createRenderingContext()),
                                packageRenderable.renderPackageInfo(createRenderingContext()));
   }

   /**
    * the created file will be registered for the next annotation processor round. writes .class files
    */
   void writeClassFile(String qualifiedName, String content);

   /**
    * the created file will NOT be registered for the next annotation processor round. writes anything
    */
   void writeResource(StandardLocation location, String moduleAndPkg, String relativePath, String content);

   FileObject readResource(StandardLocation location, String moduleAndPkg, String relativePath) throws IOException;

   /**
    * Last round of annotation processing
    */
   boolean isProcessingOver();

   /**
    * First round of annotation processing
    */
   boolean isFirstRound();

   /**
    * starts at 0
    */
   int getProcessingRound();

   void logAndRaiseError(String msg);

   void logInfo(String msg);

   void logWarning(String msg);

   void logAndRaiseErrorAt(JavaAnnotationable annotationable, String msg);

   void logInfoAt(JavaAnnotationable annotationable, String msg);

   void logWarningAt(JavaAnnotationable annotationable, String msg);

   List<JavaDeclared> getDeclared();

   Optional<JavaDeclared> getDeclared(String qualifiedName);

   default JavaDeclared getDeclaredOrThrow(String qualifiedName)
   {
      return getDeclared(qualifiedName).orElseThrow();
   }

   default List<JavaAnnotation> getAnnotations()
   {
      return getDeclared().stream()
                          .filter(JavaAnnotation.class::isInstance)
                          .map(JavaAnnotation.class::cast)
                          .toList();
   }

   default Optional<JavaAnnotation> getAnnotation(String qualifiedName)
   {
      return getDeclared(qualifiedName).map(JavaAnnotation.class::cast);
   }

   default JavaAnnotation getAnnotationOrThrow(String qualifiedName)
   {
      return ((JavaAnnotation) getDeclaredOrThrow(qualifiedName));
   }

   default List<JavaClass> getClasses()
   {
      return getDeclared().stream()
                          .filter(JavaClass.class::isInstance)
                          .map(JavaClass.class::cast)
                          .toList();
   }

   default Optional<JavaClass> getClass(String qualifiedName)
   {
      return getDeclared(qualifiedName).map(JavaClass.class::cast);
   }

   default JavaClass getClassOrThrow(String qualifiedName)
   {
      return ((JavaClass) getDeclaredOrThrow(qualifiedName));
   }

   default List<JavaEnum> getEnums()
   {
      return getDeclared().stream()
                          .filter(JavaEnum.class::isInstance)
                          .map(JavaEnum.class::cast)
                          .toList();
   }

   default Optional<JavaEnum> getEnum(String qualifiedName)
   {
      return getDeclared(qualifiedName).map(JavaEnum.class::cast);
   }

   default JavaEnum getEnumOrThrow(String qualifiedName)
   {
      return ((JavaEnum) getDeclaredOrThrow(qualifiedName));
   }

   default List<JavaInterface> getInterfaces()
   {
      return getDeclared().stream()
                          .filter(JavaInterface.class::isInstance)
                          .map(JavaInterface.class::cast)
                          .toList();
   }

   default Optional<JavaInterface> getInterface(String qualifiedName)
   {
      return getDeclared(qualifiedName).map(JavaInterface.class::cast);
   }

   default JavaInterface getInterfaceOrThrow(String qualifiedName)
   {
      return ((JavaInterface) getDeclaredOrThrow(qualifiedName));
   }

   default List<JavaRecord> getRecords()
   {
      return getDeclared().stream()
                          .filter(JavaRecord.class::isInstance)
                          .map(JavaRecord.class::cast)
                          .toList();
   }

   default Optional<JavaRecord> getRecord(String qualifiedName)
   {
      return getDeclared(qualifiedName).map(JavaRecord.class::cast);
   }

   default JavaRecord getRecordOrThrow(String qualifiedName)
   {
      return ((JavaRecord) getDeclaredOrThrow(qualifiedName));
   }

   List<JavaModule> getModules();

   Optional<JavaModule> getModule(String name);

   JavaModule getModuleOrThrow(String name);

   /**
    * a package is unique per module. With multiple modules there can be multiple packages with the same name
    */
   List<JavaPackage> getPackage(String qualifiedName);

   List<JavaPackage> getPackages();

   Optional<JavaPackage> getPackage(String qualifiedModuleName, String qualifiedPackageName);

   JavaPackage getPackageOrThrow(String qualifiedModuleName, String qualifiedPackageName);

   Optional<JavaPackage> getPackage(JavaModule module, String qualifiedPackageName);

   JavaPackage getPackageOrThrow(JavaModule module, String qualifiedPackageName);

   Constants getConstants();
}
