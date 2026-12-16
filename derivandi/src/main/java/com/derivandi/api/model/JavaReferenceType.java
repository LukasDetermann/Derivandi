package com.derivandi.api.model;

import com.derivandi.api.dsl.ReferenceTypeRenderable;

sealed public interface JavaReferenceType
      extends JavaVariableType,
              ReferenceTypeRenderable
      permits JavaArray,
              JavaDeclared,
              JavaGeneric {}
