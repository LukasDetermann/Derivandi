package com.derivandi.api.model;

import com.derivandi.api.dsl.ReferenceTypeRenderable;

public sealed interface JavaReferenceType
      extends JavaVariableType,
              ReferenceTypeRenderable
      permits JavaArray,
              JavaDeclared,
              JavaThrownType {}
