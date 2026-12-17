package com.derivandi.api.processor;

import com.derivandi.api.model.*;

public interface Constants
{
   JavaWildcard getUnboundWildcard();

   JavaNull getNull();

   JavaVoid getVoid();

   JavaPrimitiveBoolean getPrimitiveBoolean();

   JavaPrimitiveByte getPrimitiveByte();

   JavaPrimitiveShort getPrimitiveShort();

   JavaPrimitiveInt getPrimitiveInt();

   JavaPrimitiveLong getPrimitiveLong();

   JavaPrimitiveChar getPrimitiveChar();

   JavaPrimitiveFloat getPrimitiveFloat();

   JavaPrimitiveDouble getPrimitiveDouble();
}
