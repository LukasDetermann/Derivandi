package com.derivandi.api.dsl.annotation;

import com.derivandi.api.dsl.declared.DeclaredRenderable;

public interface AnnotationOuterStep
{
   /// String parameters are not validated. The compiler validates generated source code.
   AnnotationJavaDocStep outer(String qualifiedOuterType);

   AnnotationJavaDocStep outer(DeclaredRenderable outerType);
}