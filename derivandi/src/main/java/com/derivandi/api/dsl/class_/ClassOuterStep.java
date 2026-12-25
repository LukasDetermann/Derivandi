package com.derivandi.api.dsl.class_;

import com.derivandi.api.dsl.declared.DeclaredRenderable;

/// no simple string overload is possible. Implement your own [DeclaredRenderable] if needed.
public interface ClassOuterStep
{
   ClassJavaDocStep outer(DeclaredRenderable outerType);
}