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
   public Javaboolean getPrimitiveBoolean()
   {
      return (Javaboolean) Adapters.adapt(context, adapt(context).toTypes().getPrimitiveType(BOOLEAN));
   }

   @Override
   public Javabyte getPrimitiveByte()
   {
      return (Javabyte) Adapters.adapt(context, adapt(context).toTypes().getPrimitiveType(BYTE));
   }

   @Override
   public Javashort getPrimitiveShort()
   {
      return (Javashort) Adapters.adapt(context, adapt(context).toTypes().getPrimitiveType(SHORT));
   }

   @Override
   public Javaint getPrimitiveInt()
   {
      return (Javaint) Adapters.adapt(context, adapt(context).toTypes().getPrimitiveType(INT));
   }

   @Override
   public Javalong getPrimitiveLong()
   {
      return (Javalong) Adapters.adapt(context, adapt(context).toTypes().getPrimitiveType(LONG));
   }

   @Override
   public Javachar getPrimitiveChar()
   {
      return (Javachar) Adapters.adapt(context, adapt(context).toTypes().getPrimitiveType(CHAR));
   }

   @Override
   public Javafloat getPrimitiveFloat()
   {
      return (Javafloat) Adapters.adapt(context, adapt(context).toTypes().getPrimitiveType(FLOAT));
   }

   @Override
   public Javadouble getPrimitiveDouble()
   {
      return (Javadouble) Adapters.adapt(context, adapt(context).toTypes().getPrimitiveType(DOUBLE));
   }
}
