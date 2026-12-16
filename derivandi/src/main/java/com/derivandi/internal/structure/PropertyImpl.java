package com.derivandi.internal.structure;

import com.derivandi.api.model.JavaBeanProperty;
import com.derivandi.api.model.JavaField;
import com.derivandi.api.model.JavaMethod;
import com.derivandi.api.model.JavaVariableType;

import java.util.Objects;
import java.util.Optional;

import static java.util.Optional.ofNullable;

public class PropertyImpl
      implements JavaBeanProperty
{
   private final String name;
   private final JavaVariableType type;
   private final JavaField field;
   private final JavaMethod getter;
   private final JavaMethod setter;

   PropertyImpl(String name,
                JavaVariableType type,
                JavaField field,
                JavaMethod getter,
                JavaMethod setter)
   {
      this.name = name;
      this.type = type;
      this.field = field;
      this.getter = getter;
      this.setter = setter;
   }

   @Override
   public String getName()
   {
      return name;
   }

   @Override
   public JavaVariableType getType()
   {
      return type;
   }

   @Override
   public Optional<JavaField> getField()
   {
      return ofNullable(field);
   }

   @Override
   public JavaField getFieldOrThrow()
   {
      return getField().orElseThrow();
   }

   @Override
   public JavaMethod getGetter()
   {
      return getter;
   }

   @Override
   public Optional<JavaMethod> getSetter()
   {
      return ofNullable(setter);
   }

   @Override
   public JavaMethod getSetterOrThrow()
   {
      return getSetter().orElseThrow();
   }

   @Override
   public boolean isMutable()
   {
      return getSetter().isPresent();
   }

   @Override
   public boolean equals(Object other)
   {
      return other instanceof JavaBeanProperty property &&
             Objects.equals(getName(), property.getName()) &&
             Objects.equals(getType(), property.getType());
   }

   @Override
   public int hashCode()
   {
      return Objects.hash(getName(), getType());
   }

   @Override
   public String toString()
   {
      return "Property{" +
             "name='" + getName() + '\'' +
             ", type=" + getType() +
             '}';
   }
}
