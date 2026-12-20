package com.derivandi.api.dsl.interface_;


import org.jetbrains.annotations.Contract;

public interface InterfaceCopyrightHeaderStep
      extends InterfacePackageStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   InterfacePackageStep copyright(String copyrightHeader);
}
