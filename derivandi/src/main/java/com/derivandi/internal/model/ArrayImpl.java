package com.derivandi.internal.model;

import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.model.JavaArray;
import com.derivandi.api.model.JavaType;
import com.derivandi.api.model.JavaWildcard;
import com.derivandi.api.processor.SimpleContext;

import javax.lang.model.type.ArrayType;
import java.util.List;
import java.util.Objects;

import static com.derivandi.api.adapter.Adapters.adapt;

public final class ArrayImpl extends TypeImpl<ArrayType> implements JavaArray
{

   public ArrayImpl(SimpleContext context, ArrayType arrayType)
   {
      super(context, arrayType);
   }

   @Override
   public boolean isSubtypeOf(JavaType type)
   {
      return adapt(getApi()).toTypes().isSubtype(getMirror(), adapt(type).toTypeMirror());
   }

   @Override
   public JavaType getComponentType()
   {
      return adapt(getApi(), getMirror().getComponentType());
   }

   @Override
   public List<JavaType> getDirectSuperTypes()
   {
      return adapt(getApi()).toTypes()
                       .directSupertypes(getMirror())
                       .stream()
                       .map(typeMirror1 -> adapt(getApi(), typeMirror1))
                       .toList();
   }

   @Override
   public JavaArray asArray()
   {
      return adapt(getApi(), adapt(getApi()).toTypes().getArrayType(getMirror()));
   }

   @Override
   public JavaWildcard asExtendsWildcard()
   {
      return adapt(getApi(), adapt(getApi()).toTypes().getWildcardType(getMirror(), null));
   }

   @Override
   public JavaWildcard asSuperWildcard()
   {
      return adapt(getApi(), adapt(getApi()).toTypes().getWildcardType(null, getMirror()));
   }

   @Override
   public boolean isSameType(JavaType type)
   {
      return equals(type);
   }

   @Override
   public JavaArray erasure()
   {
      return adapt(getApi(), ((ArrayType) adapt(getApi()).toTypes().erasure(getMirror())));
   }

   @Override
   public String renderType(RenderingContext renderingContext)
   {
      return getComponentType().renderName(renderingContext) + "[]";
   }

   @Override
   public String renderName(RenderingContext renderingContext)
   {
      return renderType(renderingContext);
   }

   @Override
   public boolean equals(Object other)
   {
      return other instanceof JavaArray array &&
             Objects.equals(getComponentType(), array.getComponentType());
   }

   @Override
   public int hashCode()
   {
      return Objects.hash(getComponentType());
   }

   @Override
   public String toString()
   {
      return "Array{" +
             "componentType=" + getComponentType() +
             '}';
   }
}
