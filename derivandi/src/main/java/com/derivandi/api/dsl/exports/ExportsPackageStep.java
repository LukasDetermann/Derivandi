package com.derivandi.api.dsl.exports;

import com.derivandi.api.dsl.package_.PackageRenderable;
import org.jetbrains.annotations.Contract;

public interface ExportsPackageStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ExportsTargetStep package_(String packageName);

   @Contract(value = "_ -> new", pure = true)
   ExportsTargetStep package_(PackageRenderable aPackage);
}
