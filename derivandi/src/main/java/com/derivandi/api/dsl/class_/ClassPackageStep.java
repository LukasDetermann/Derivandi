package com.derivandi.api.dsl.class_;

import com.derivandi.api.dsl.package_.PackageRenderable;
import org.jetbrains.annotations.Contract;

public interface ClassPackageStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ClassImportStep package_(String packageName);

   @Contract(value = "_ -> new", pure = true)
   ClassImportStep package_(PackageRenderable aPackage);

   @Contract(value = "-> new", pure = true)
   ClassImportStep noPackage();
}