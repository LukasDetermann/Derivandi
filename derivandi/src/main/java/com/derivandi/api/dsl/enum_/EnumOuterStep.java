package com.derivandi.api.dsl.enum_;

import com.derivandi.api.dsl.declared.DeclaredRenderable;

public interface EnumOuterStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   EnumJavaDocStep outer(String qualifiedOuterType);

   EnumJavaDocStep outer(DeclaredRenderable outerType);
}