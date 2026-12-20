package com.derivandi.api.dsl.enum_;

import com.derivandi.api.dsl.package_.PackageRenderable;
import org.jetbrains.annotations.Contract;

public interface EnumPackageStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   EnumImportStep package_(String packageName);

   @Contract(value = "_ -> new", pure = true)
   EnumImportStep package_(PackageRenderable aPackage);

   @Contract(value = "-> new", pure = true)
   EnumImportStep noPackage();
}