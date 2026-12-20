package com.derivandi.api.dsl.interface_;

import com.derivandi.api.dsl.declared.DeclaredRenderable;

public interface InterfaceOuterStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   InterfaceJavaDocStep outer(String qualifiedOuterType);

   InterfaceJavaDocStep outer(DeclaredRenderable outerType);
}