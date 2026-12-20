package com.derivandi.api.dsl.class_;

import com.derivandi.api.dsl.declared.DeclaredRenderable;

public interface ClassOuterStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   ClassJavaDocStep outer(String qualifiedOuterType);

   ClassJavaDocStep outer(DeclaredRenderable outerType);
}