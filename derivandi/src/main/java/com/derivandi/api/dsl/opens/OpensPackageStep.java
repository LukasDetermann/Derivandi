package com.derivandi.api.dsl.opens;

import com.derivandi.api.dsl.package_.PackageRenderable;
import org.jetbrains.annotations.Contract;

public interface OpensPackageStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   OpensTargetStep package_(String packageName);

   @Contract(value = "_ -> new", pure = true)
   OpensTargetStep package_(PackageRenderable aPackage);
}
