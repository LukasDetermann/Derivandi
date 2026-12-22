package com.derivandi.internal.annotationvalue;

import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.dsl.annotation_value.AnnotationValueRenderable;
import com.derivandi.api.model.JavaAnnotationUsage;
import com.derivandi.api.model.JavaAnnotationValue;
import com.derivandi.api.model.JavaEnumConstant;
import com.derivandi.api.model.JavaType;
import com.derivandi.api.processor.SimpleContext;
import org.jetbrains.annotations.Nullable;

import javax.lang.model.element.AnnotationValue;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static com.derivandi.api.dsl.JavaDsl.annotationValue;

public abstract class AnnotationValueImpl<R>
{
   protected final SimpleContext context;
   private final AnnotationValue annotationValue;
   private final @Nullable R explicitValue;
   private final AnnotationValue defaultAnnotationValue;
   private final R valueOrDefault;

   public static class StringValueImpl
         extends AnnotationValueImpl<String>
         implements JavaAnnotationValue.StringValue
   {
      public StringValueImpl(SimpleContext context,
                             AnnotationValue annotationValue,
                             @Nullable String value,
                             AnnotationValue defaultAnnotationValue,
                             String valueOrDefault)
      {
         super(context, annotationValue, value, defaultAnnotationValue, valueOrDefault);
      }

      @Override
      public String asString() throws IllegalStateException
      {
         return getValue();
      }
   }

   public static class BooleanValueImpl
         extends AnnotationValueImpl<Boolean>
         implements JavaAnnotationValue.BooleanValue
   {
      public BooleanValueImpl(SimpleContext context,
                              AnnotationValue annotationValue,
                              @Nullable Boolean value,
                              AnnotationValue defaultAnnotationValue,
                              Boolean valueOrDefault)
      {
         super(context, annotationValue, value, defaultAnnotationValue, valueOrDefault);
      }

      @Override
      public boolean asBoolean() throws IllegalStateException
      {
         return getValue();
      }
   }

   public static class ByteValueImpl
         extends AnnotationValueImpl<Byte>
         implements JavaAnnotationValue.ByteValue
   {
      public ByteValueImpl(SimpleContext context,
                           AnnotationValue annotationValue,
                           @Nullable Byte value,
                           AnnotationValue defaultAnnotationValue,
                           Byte valueOrDefault)
      {
         super(context, annotationValue, value, defaultAnnotationValue, valueOrDefault);
      }

      @Override
      public byte asByte() throws IllegalStateException
      {
         return getValue();
      }
   }

   public static class ShortValueImpl
         extends AnnotationValueImpl<Short>
         implements JavaAnnotationValue.ShortValue
   {
      public ShortValueImpl(SimpleContext context,
                            AnnotationValue annotationValue,
                            @Nullable Short value,
                            AnnotationValue defaultAnnotationValue,
                            Short valueOrDefault)
      {
         super(context, annotationValue, value, defaultAnnotationValue, valueOrDefault);
      }

      @Override
      public short asShort() throws IllegalStateException
      {
         return getValue();
      }
   }

   public static class IntegerValueImpl
         extends AnnotationValueImpl<Integer>
         implements JavaAnnotationValue.IntegerValue
   {
      public IntegerValueImpl(SimpleContext context,
                              AnnotationValue annotationValue,
                              @Nullable Integer value,
                              AnnotationValue defaultAnnotationValue,
                              Integer valueOrDefault)
      {
         super(context, annotationValue, value, defaultAnnotationValue, valueOrDefault);
      }

      @Override
      public int asInt() throws IllegalStateException
      {
         return getValue();
      }
   }

   public static class LongValueImpl
         extends AnnotationValueImpl<Long>
         implements JavaAnnotationValue.LongValue
   {
      public LongValueImpl(SimpleContext context,
                           AnnotationValue annotationValue,
                           @Nullable Long value,
                           AnnotationValue defaultAnnotationValue,
                           Long valueOrDefault)
      {
         super(context, annotationValue, value, defaultAnnotationValue, valueOrDefault);
      }

      @Override
      public long asLong() throws IllegalStateException
      {
         return getValue();
      }
   }

   public static class CharacterValueImpl
         extends AnnotationValueImpl<Character>
         implements JavaAnnotationValue.CharacterValue
   {
      public CharacterValueImpl(SimpleContext context,
                                AnnotationValue annotationValue,
                                @Nullable Character value,
                                AnnotationValue defaultAnnotationValue,
                                Character valueOrDefault)
      {
         super(context, annotationValue, value, defaultAnnotationValue, valueOrDefault);
      }

      @Override
      public char asChar() throws IllegalStateException
      {
         return getValue();
      }
   }

   public static class FloatValueImpl
         extends AnnotationValueImpl<Float>
         implements JavaAnnotationValue.FloatValue
   {
      public FloatValueImpl(SimpleContext context,
                            AnnotationValue annotationValue,
                            @Nullable Float value,
                            AnnotationValue defaultAnnotationValue,
                            Float valueOrDefault)
      {
         super(context, annotationValue, value, defaultAnnotationValue, valueOrDefault);
      }

      @Override
      public float asFloat() throws IllegalStateException
      {
         return getValue();
      }
   }

   public static class DoubleValueImpl
         extends AnnotationValueImpl<Double>
         implements JavaAnnotationValue.DoubleValue
   {
      public DoubleValueImpl(SimpleContext context,
                             AnnotationValue annotationValue,
                             @Nullable Double value,
                             AnnotationValue defaultAnnotationValue,
                             Double valueOrDefault)
      {
         super(context, annotationValue, value, defaultAnnotationValue, valueOrDefault);
      }

      @Override
      public double asDouble() throws IllegalStateException
      {
         return getValue();
      }
   }

   public static class TypeValueImpl
         extends AnnotationValueImpl<JavaType>
         implements JavaAnnotationValue.TypeValue
   {
      public TypeValueImpl(SimpleContext context,
                           AnnotationValue annotationValue,
                           @Nullable JavaType value,
                           AnnotationValue defaultAnnotationValue,
                           JavaType valueOrDefault)
      {
         super(context, annotationValue, value, defaultAnnotationValue, valueOrDefault);
      }

      @Override
      public JavaType asType() throws IllegalStateException
      {
         return getValue();
      }
   }

   public static class EnumValueImpl
         extends AnnotationValueImpl<JavaEnumConstant>
         implements JavaAnnotationValue.EnumValue
   {
      public EnumValueImpl(SimpleContext context,
                           AnnotationValue annotationValue,
                           @Nullable JavaEnumConstant value,
                           AnnotationValue defaultAnnotationValue,
                           JavaEnumConstant valueOrDefault)
      {
         super(context,
               annotationValue,
               value,
               defaultAnnotationValue,
               valueOrDefault);
      }

      @Override
      public JavaEnumConstant asEnumConstant() throws IllegalStateException
      {
         return getValue();
      }
   }

   public static class AnnotationUsageValueImpl
         extends AnnotationValueImpl<JavaAnnotationUsage>
         implements JavaAnnotationValue.AnnotationUsageValue
   {
      public AnnotationUsageValueImpl(SimpleContext context,
                                      AnnotationValue annotationValue,
                                      @Nullable JavaAnnotationUsage value,
                                      AnnotationValue defaultAnnotationValue,
                                      JavaAnnotationUsage valueOrDefault)
      {
         super(context, annotationValue, value, defaultAnnotationValue, valueOrDefault);
      }

      @Override
      public JavaAnnotationUsage asAnnotationUsage() throws IllegalStateException
      {
         return getValue();
      }
   }

   public static class ValuesImpl<T extends JavaAnnotationValue<Object>>
         extends AnnotationValueImpl<List<T>>
         implements JavaAnnotationValue.Values<T>
   {
      public ValuesImpl(SimpleContext context,
                        AnnotationValue annotationValue,
                        @Nullable List<T> value,
                        AnnotationValue defaultAnnotationValue,
                        List<T> valueOrDefault)
      {
         super(context, annotationValue, value, defaultAnnotationValue, valueOrDefault);
      }

      @Override
      public List<JavaAnnotationValue<Object>> asValues() throws IllegalStateException
      {
            //noinspection unchecked
         return (List<JavaAnnotationValue<Object>>) getValue();
      }
   }

   private AnnotationValueImpl(SimpleContext context,
                               AnnotationValue annotationValue,
                               @Nullable R explicitValue,
                               AnnotationValue defaultAnnotationValue,
                               R valueOrDefault)
   {
      this.context = context;
      this.annotationValue = annotationValue;
      this.explicitValue = explicitValue;
      this.defaultAnnotationValue = defaultAnnotationValue;
      this.valueOrDefault = valueOrDefault;
   }

   public boolean isExplicit()
   {
      return explicitValue != null;
   }

   public Optional<AnnotationValue> getAnnotationValue()
   {
      return Optional.ofNullable(annotationValue);
   }

   public AnnotationValue getDefaultAnnotationValue()
   {
      return defaultAnnotationValue;
   }

   public R getValue()
   {
      return valueOrDefault;
   }

   public Optional<R> getExplicitValue()
   {
      return Optional.ofNullable(explicitValue);
   }

   public String render(RenderingContext renderingContext)
   {
      Object object = getValue();

      return (switch (object)
              {
                 case Character c -> annotationValue(c);
                 case String s -> annotationValue(s);
                 case Boolean b -> annotationValue(b);
                 case Byte b -> annotationValue(b);
                 case Short s -> annotationValue(s);
                 case Integer i -> annotationValue(i);
                 case Long l -> annotationValue(l);
                 case Float f -> annotationValue(f);
                 case Double d -> annotationValue(d);
                 case JavaEnumConstant e -> annotationValue(e);
                 case JavaType t -> annotationValue(t);
                 case JavaAnnotationUsage a -> annotationValue(a);
                 case List<?> l ->
                    //noinspection unchecked
                       annotationValue((List<AnnotationValueRenderable>) l);

                 default -> throw new IllegalStateException("Unexpected value: " + object);
              }).render(renderingContext);
   }

   @Override
   public boolean equals(Object other)
   {
      return other instanceof JavaAnnotationValue<?> annotationValue1 &&
             Objects.equals(getValue(), annotationValue1.getValue());
   }

   @Override
   public int hashCode()
   {
      return Objects.hash(getValue());
   }

   @Override
   public String toString()
   {
      return "AnnotationValueImpl{" +
             "explicitValue=" + explicitValue +
             ", value=" + valueOrDefault +
             '}';
   }
}
