package com.derivandi.api.dsl.class_;


import org.jetbrains.annotations.Contract;

public interface ClassCopyrightHeaderStep
      extends ClassPackageStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   ClassPackageStep copyright(String copyrightHeader);
}
