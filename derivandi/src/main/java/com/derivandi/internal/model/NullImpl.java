package com.derivandi.internal.model;

import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.model.JavaNull;
import com.derivandi.api.model.JavaType;
import com.derivandi.api.processor.SimpleContext;

import javax.lang.model.type.NullType;
import java.util.Objects;

public class NullImpl extends TypeImpl<NullType> implements JavaNull
{
   public NullImpl(SimpleContext context, NullType nullType)
   {
      super(context, nullType);
   }

   @Override
   public boolean isSameType(JavaType type)
   {
      return type instanceof JavaNull;
   }

   @Override
   public String renderName(RenderingContext renderingContext)
   {
      return "null";
   }

   @Override
   public String renderType(RenderingContext renderingContext)
   {
      return renderName(renderingContext);
   }

   @Override
   public boolean equals(Object other)
   {
      return other instanceof JavaNull;
   }

   @Override
   public int hashCode()
   {
      return Objects.hash(JavaNull.class);
   }

   @Override
   public String toString()
   {
      return "Null";
   }
}
