package com.derivandi.api.dsl.record;

import org.jetbrains.annotations.Contract;

public interface RecordJavaDocStep
      extends RecordAnnotateStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   @Contract(value = "_ -> new", pure = true)
   RecordAnnotateStep javadoc(String javadoc);
}