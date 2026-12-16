package com.derivandi.api.processor;

import com.derivandi.api.model.*;

public interface Constants
{
   JavaWildcard getUnboundWildcard();

   JavaNull getNull();

   JavaVoid getVoid();

   Javaboolean getPrimitiveBoolean();

   Javabyte getPrimitiveByte();

   Javashort getPrimitiveShort();

   Javaint getPrimitiveInt();

   Javalong getPrimitiveLong();

   Javachar getPrimitiveChar();

   Javafloat getPrimitiveFloat();

   Javadouble getPrimitiveDouble();
}
