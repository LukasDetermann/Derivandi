package com.derivandi.api.model;

import com.derivandi.api.dsl.result.ResultRenderable;

public interface JavaResult
      extends JavaAnnotationable,
              ResultRenderable
{
   JavaType getType();
}
