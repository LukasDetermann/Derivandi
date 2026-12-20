package com.derivandi.api.dsl.record;

import com.derivandi.api.dsl.declared.DeclaredRenderable;

public interface RecordOuterStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   RecordJavaDocStep outer(String qualifiedOuterType);

   RecordJavaDocStep outer(DeclaredRenderable outerType);
}