package com.derivandi.internal.model;

import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.model.*;
import com.derivandi.api.processor.SimpleContext;

import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.PrimitiveType;
import java.util.Objects;

import static com.derivandi.api.adapter.Adapters.adapt;

public abstract class PrimitiveImpl extends TypeImpl<PrimitiveType>
{
   private final String name;

   public static class LM_booleanImpl extends PrimitiveImpl implements JavaPrimitiveBoolean
   {
      public LM_booleanImpl(SimpleContext context, PrimitiveType primitiveTypeMirror)
      {
         super(context, primitiveTypeMirror, "boolean");
      }
   }

   public static class LM_byteImpl extends PrimitiveImpl implements JavaPrimitiveByte
   {
      public LM_byteImpl(SimpleContext context, PrimitiveType primitiveTypeMirror)
      {
         super(context, primitiveTypeMirror, "byte");
      }
   }

   public static class LM_charImpl extends PrimitiveImpl implements JavaPrimitiveChar
   {
      public LM_charImpl(SimpleContext context, PrimitiveType primitiveTypeMirror)
      {
         super(context, primitiveTypeMirror, "char");
      }
   }

   public static class LM_doubleImpl extends PrimitiveImpl implements JavaPrimitiveDouble
   {
      public LM_doubleImpl(SimpleContext context, PrimitiveType primitiveTypeMirror)
      {
         super(context, primitiveTypeMirror, "double");
      }
   }

   public static class LM_floatImpl extends PrimitiveImpl implements JavaPrimitiveFloat
   {
      public LM_floatImpl(SimpleContext context, PrimitiveType primitiveTypeMirror)
      {
         super(context, primitiveTypeMirror, "float");
      }
   }

   public static class LM_intImpl extends PrimitiveImpl implements JavaPrimitiveInt
   {
      public LM_intImpl(SimpleContext context, PrimitiveType primitiveTypeMirror)
      {
         super(context, primitiveTypeMirror, "int");
      }
   }

   public static class LM_longImpl extends PrimitiveImpl implements JavaPrimitiveLong
   {
      public LM_longImpl(SimpleContext context, PrimitiveType primitiveTypeMirror)
      {
         super(context, primitiveTypeMirror, "long");
      }
   }

   public static class LM_shortImpl extends PrimitiveImpl implements JavaPrimitiveShort
   {
      public LM_shortImpl(SimpleContext context, PrimitiveType primitiveTypeMirror)
      {
         super(context, primitiveTypeMirror, "short");
      }
   }

   private PrimitiveImpl(SimpleContext context, PrimitiveType primitiveTypeMirror, String name)
   {
      super(context, primitiveTypeMirror);
      this.name = name;
   }

   public boolean isSubtypeOf(JavaType type)
   {
      return adapt(getApi()).toTypes().isSubtype(getMirror(), adapt(type).toTypeMirror());
   }

   public boolean isAssignableFrom(JavaType type)
   {
      return adapt(getApi()).toTypes().isAssignable(getMirror(), adapt(type).toTypeMirror());
   }

   public JavaClass asBoxed()
   {
      return (JavaClass) adapt(getApi(), ((DeclaredType) adapt(getApi()).toTypes().boxedClass(getMirror()).asType()));
   }

   public JavaArray asArray()
   {
      return adapt(getApi(), adapt(getApi()).toTypes().getArrayType(getMirror()));
   }

   public String getName()
   {
      return name;
   }

   public String renderType(RenderingContext renderingContext)
   {
      return renderName(renderingContext);
   }

   public String renderName(RenderingContext renderingContext)
   {
      return getName();
   }

   @Override
   public boolean equals(Object other)
   {
      return other instanceof JavaPrimitive primitive &&
             Objects.equals(getName(), primitive.getName());
   }

   @Override
   public int hashCode()
   {
      return Objects.hash(getName());
   }

   @Override
   public String toString()
   {
      return name;
   }
}
