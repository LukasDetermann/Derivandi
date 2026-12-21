package com.derivandi.api.model;

import com.derivandi.api.dsl.ThrownTypeRenderable;

/// A reference type that can appear in a method or constructor throws clause.
public sealed interface JavaThrownType
      extends JavaReferenceType,
              ThrownTypeRenderable
      permits JavaClass,
              JavaGeneric {}