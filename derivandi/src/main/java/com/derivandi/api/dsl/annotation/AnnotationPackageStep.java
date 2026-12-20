package com.derivandi.api.dsl.annotation;

import com.derivandi.api.dsl.package_.PackageRenderable;
import org.jetbrains.annotations.Contract;

public interface AnnotationPackageStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   AnnotationImportStep package_(String packageName);

   @Contract(value = "_ -> new", pure = true)
   AnnotationImportStep package_(PackageRenderable aPackage);

   @Contract(value = "-> new", pure = true)
   AnnotationImportStep noPackage();
}
