package com.derivandi.api.dsl.record;


import org.jetbrains.annotations.Contract;

public interface RecordCopyrightHeaderStep
      extends RecordPackageStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   RecordPackageStep copyright(String copyrightHeader);
}
