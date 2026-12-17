package com.derivandi.internal.processor;

import com.derivandi.api.adapter.Adapters;
import com.derivandi.api.model.*;
import com.derivandi.api.processor.Constants;
import com.derivandi.api.processor.SimpleContext;

import static com.derivandi.api.adapter.Adapters.adapt;
import static javax.lang.model.type.TypeKind.*;

public class ApConstantsImpl
      implements Constants
{
   private final SimpleContext context;

   public ApConstantsImpl(SimpleContext context)
   {
      this.context = context;
   }

   @Override
   public JavaWildcard getUnboundWildcard()
   {
      return Adapters.adapt(context, adapt(context).toTypes().getWildcardType(null, null));
   }

   @Override
   public JavaNull getNull()
   {
      return Adapters.adapt(context, adapt(context).toTypes().getNullType());
   }

   @Override
   public JavaVoid getVoid()
   {
      return Adapters.adapt(context, adapt(context).toTypes().getNoType(VOID));
   }

   @Override
   public JavaPrimitiveBoolean getPrimitiveBoolean()
   {
      return (JavaPrimitiveBoolean) Adapters.adapt(context, adapt(context).toTypes().getPrimitiveType(BOOLEAN));
   }

   @Override
   public JavaPrimitiveByte getPrimitiveByte()
   {
      return (JavaPrimitiveByte) Adapters.adapt(context, adapt(context).toTypes().getPrimitiveType(BYTE));
   }

   @Override
   public JavaPrimitiveShort getPrimitiveShort()
   {
      return (JavaPrimitiveShort) Adapters.adapt(context, adapt(context).toTypes().getPrimitiveType(SHORT));
   }

   @Override
   public JavaPrimitiveInt getPrimitiveInt()
   {
      return (JavaPrimitiveInt) Adapters.adapt(context, adapt(context).toTypes().getPrimitiveType(INT));
   }

   @Override
   public JavaPrimitiveLong getPrimitiveLong()
   {
      return (JavaPrimitiveLong) Adapters.adapt(context, adapt(context).toTypes().getPrimitiveType(LONG));
   }

   @Override
   public JavaPrimitiveChar getPrimitiveChar()
   {
      return (JavaPrimitiveChar) Adapters.adapt(context, adapt(context).toTypes().getPrimitiveType(CHAR));
   }

   @Override
   public JavaPrimitiveFloat getPrimitiveFloat()
   {
      return (JavaPrimitiveFloat) Adapters.adapt(context, adapt(context).toTypes().getPrimitiveType(FLOAT));
   }

   @Override
   public JavaPrimitiveDouble getPrimitiveDouble()
   {
      return (JavaPrimitiveDouble) Adapters.adapt(context, adapt(context).toTypes().getPrimitiveType(DOUBLE));
   }
}
