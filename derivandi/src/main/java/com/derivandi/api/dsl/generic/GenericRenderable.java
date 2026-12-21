package com.derivandi.api.dsl.generic;

import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.dsl.ThrownTypeRenderable;
import org.jetbrains.annotations.Contract;

public interface GenericRenderable
      extends ThrownTypeRenderable
{
   @Contract(value = "_ -> new", pure = true)
   String renderDeclaration(RenderingContext renderingContext);
}
