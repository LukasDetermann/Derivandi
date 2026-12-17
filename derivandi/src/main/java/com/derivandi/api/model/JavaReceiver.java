package com.derivandi.api.model;

import com.derivandi.api.dsl.receiver.ReceiverRenderable;

public interface JavaReceiver
      extends JavaAnnotationable,
              ReceiverRenderable
{
   /**
    * Compares this receiver with another receiver by type.
    */
   @Override
   boolean equals(Object other);

   /**
    * Returns a hash code based on this receiver's type.
    */
   @Override
   int hashCode();

   JavaType getType();
}
