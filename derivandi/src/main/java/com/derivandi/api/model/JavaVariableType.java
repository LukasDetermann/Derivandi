package com.derivandi.api.model;

import com.derivandi.api.dsl.VariableTypeRenderable;

/// a type that can be used as method/ constructor parameter or field
sealed public interface JavaVariableType
      extends JavaType,
              VariableTypeRenderable
      permits JavaReferenceType,
              JavaPrimitive {}
