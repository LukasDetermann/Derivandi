package com.derivandi.api.dsl.record;

import com.derivandi.api.dsl.package_.PackageRenderable;
import org.jetbrains.annotations.Contract;

public interface RecordPackageStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   RecordImportStep package_(String packageName);

   @Contract(value = "_ -> new", pure = true)
   RecordImportStep package_(PackageRenderable aPackage);

   @Contract(value = "-> new", pure = true)
   RecordImportStep noPackage();
}