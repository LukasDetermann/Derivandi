package com.derivandi.api.dsl.enum_;


import org.jetbrains.annotations.Contract;

public interface EnumCopyrightHeaderStep
      extends EnumPackageStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   EnumPackageStep copyright(String copyrightHeader);
}
