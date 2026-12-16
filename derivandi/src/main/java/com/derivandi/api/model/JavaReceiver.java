package com.derivandi.api.model;

import com.derivandi.api.dsl.receiver.ReceiverRenderable;

public interface JavaReceiver
      extends JavaAnnotationable,
              ReceiverRenderable
{
   JavaType getType();
}
