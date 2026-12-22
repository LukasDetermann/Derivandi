package com.derivandi.dsl;

import com.derivandi.TestFactory;
import com.derivandi.api.dsl.JavaDsl;
import com.derivandi.api.dsl.annotation_value.AnnotationValueRenderable;
import com.derivandi.api.model.*;
import org.junit.jupiter.api.Test;

import java.lang.annotation.ElementType;

import static com.derivandi.api.dsl.RenderingContext.createRenderingContext;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AnnotationValueDslTest
{
   @Test
   void string()
   {
      assertEquals("\"value\"", JavaDsl.annotationValue("value").render(createRenderingContext()));
   }

   @Test
   void stringEscapesJavaSpecialCharacters()
   {
      assertEquals("\"\\\"\"", JavaDsl.annotationValue("\"").render(createRenderingContext()));
      assertEquals("\"\\\\\"", JavaDsl.annotationValue("\\").render(createRenderingContext()));
      assertEquals("\"\\n\"", JavaDsl.annotationValue("\n").render(createRenderingContext()));
      assertEquals("\"\\t\"", JavaDsl.annotationValue("\t").render(createRenderingContext()));
      assertEquals("\"\\b\"", JavaDsl.annotationValue("\b").render(createRenderingContext()));
      assertEquals("\"\\f\"", JavaDsl.annotationValue("\f").render(createRenderingContext()));
      assertEquals("\"\\r\"", JavaDsl.annotationValue("\r").render(createRenderingContext()));
   }

   @Test
   void stringNull()
   {
      assertThrows(NullPointerException.class, () -> JavaDsl.annotationValue((String) null).render(createRenderingContext()));
   }

   @Test
   void boolean_()
   {
      assertEquals("true", JavaDsl.annotationValue(true).render(createRenderingContext()));
   }

   @Test
   void byte_()
   {
      assertEquals("1", JavaDsl.annotationValue((byte) 1).render(createRenderingContext()));
   }

   @Test
   void short_()
   {
      assertEquals("2", JavaDsl.annotationValue((short) 2).render(createRenderingContext()));
   }

   @Test
   void int_()
   {
      assertEquals("3", JavaDsl.annotationValue(3).render(createRenderingContext()));
   }

   @Test
   void long_()
   {
      assertEquals("3L", JavaDsl.annotationValue(3L).render(createRenderingContext()));
   }

   @Test
   void char_()
   {
      assertEquals("'c'", JavaDsl.annotationValue('c').render(createRenderingContext()));
   }

   @Test
   void charEscapesJavaSpecialCharacters()
   {
      assertEquals("'\\''", JavaDsl.annotationValue('\'').render(createRenderingContext()));
      assertEquals("'\\\\'", JavaDsl.annotationValue('\\').render(createRenderingContext()));
      assertEquals("'\\n'", JavaDsl.annotationValue('\n').render(createRenderingContext()));
      assertEquals("'\\t'", JavaDsl.annotationValue('\t').render(createRenderingContext()));
      assertEquals("'\\b'", JavaDsl.annotationValue('\b').render(createRenderingContext()));
      assertEquals("'\\f'", JavaDsl.annotationValue('\f').render(createRenderingContext()));
      assertEquals("'\\r'", JavaDsl.annotationValue('\r').render(createRenderingContext()));
   }

   @Test
   void float_()
   {
      assertEquals("4.0F", JavaDsl.annotationValue(4F).render(createRenderingContext()));
   }

   @Test
   void floatRejectsNonFiniteValues()
   {
      assertEquals("Float.NaN", JavaDsl.annotationValue(Float.NaN).render(createRenderingContext()));
      assertEquals("Float.POSITIVE_INFINITY", JavaDsl.annotationValue(Float.POSITIVE_INFINITY).render(createRenderingContext()));
      assertEquals("Float.NEGATIVE_INFINITY", JavaDsl.annotationValue(Float.NEGATIVE_INFINITY).render(createRenderingContext()));
   }

   @Test
   void double_()
   {
      assertEquals("5.0D", JavaDsl.annotationValue(5D).render(createRenderingContext()));
   }

   @Test
   void doubleRejectsNonFiniteValues()
   {
      assertEquals("Double.NaN", JavaDsl.annotationValue(Double.NaN).render(createRenderingContext()));
      assertEquals("Double.POSITIVE_INFINITY", JavaDsl.annotationValue(Double.POSITIVE_INFINITY).render(createRenderingContext()));
      assertEquals("Double.NEGATIVE_INFINITY", JavaDsl.annotationValue(Double.NEGATIVE_INFINITY).render(createRenderingContext()));
   }

   @Test
   void c_enum_constant()
   {
      assertEquals("java.lang.annotation.ElementType.ANNOTATION_TYPE",
                   JavaDsl.annotationValue(TestFactory.create(JavaEnumConstant.class,
                                                              "renderDeclaration",
                                                              "java.lang.annotation.ElementType.ANNOTATION_TYPE"))
                          .render(createRenderingContext()));
   }

   @Test
   void c_enum_constant_null()
   {
      assertThrows(NullPointerException.class, () -> JavaDsl.annotationValue((JavaEnumConstant) null).render(createRenderingContext()));
   }

   @Test
   void enum_constant()
   {
      assertEquals("java.lang.annotation.ElementType.ANNOTATION_TYPE",
                   JavaDsl.annotationValue(ElementType.ANNOTATION_TYPE).render(createRenderingContext()));
   }

   @Test
   void nestedEnumConstant()
   {
      assertEquals("java.lang.Thread.State.NEW", JavaDsl.annotationValue(Thread.State.NEW).render(createRenderingContext()));
   }

   @Test
   void enum_constantNull()
   {
      assertThrows(NullPointerException.class, () -> JavaDsl.annotationValue(((Enum<?>) null)).render(createRenderingContext()));
   }

   @Test
   void class_()
   {
      assertEquals("java.lang.String.class", JavaDsl.annotationValue(String.class).render(createRenderingContext()));
   }

   @Test
   void nestedClass()
   {
      assertEquals("java.util.Map.Entry.class", JavaDsl.annotationValue(java.util.Map.Entry.class).render(createRenderingContext()));
   }

   @Test
   void classArrays()
   {
      assertEquals("java.lang.String[].class", JavaDsl.annotationValue(String[].class).render(createRenderingContext()));
      assertEquals("boolean[][].class", JavaDsl.annotationValue(boolean[][].class).render(createRenderingContext()));
   }

   @Test
   void anonymousClassRejected()
   {
      Object anonymous = new Object() {};

      assertThrows(IllegalArgumentException.class,
                   () -> JavaDsl.annotationValue(anonymous.getClass()).render(createRenderingContext()));
   }

   @Test
   void localClassRejected()
   {
      class LocalClass {}

      assertThrows(IllegalArgumentException.class,
                   () -> JavaDsl.annotationValue(LocalClass.class).render(createRenderingContext()));
   }

   @Test
   void classNull()
   {
      assertThrows(NullPointerException.class, () -> JavaDsl.annotationValue(((Class<?>) null)).render(createRenderingContext()));
   }

   @Test
   void c_typeArray()
   {
      assertEquals("boolean[].class", JavaDsl.annotationValue((TestFactory.create(JavaArray.class, "renderType", "boolean[]"))).render(createRenderingContext()));
   }

   @Test
   void c_typeDeclared()
   {
      assertEquals("org.example.MyType.class",
                   JavaDsl.annotationValue((TestFactory.create(JavaClass.class, "getQualifiedName", "org.example.MyType")))
                          .render(createRenderingContext()));
   }

   @Test
   void c_typeVoid()
   {
      assertEquals("void.class", JavaDsl.annotationValue((TestFactory.create(JavaVoid.class))).render(createRenderingContext()));
   }

   @Test
   void c_typePrimitive()
   {
      assertEquals("boolean.class", JavaDsl.annotationValue(TestFactory.create(JavaPrimitiveBoolean.class, "renderType", "boolean")).render(createRenderingContext()));
   }

   @Test
   void c_typeNull()
   {
      assertThrows(NullPointerException.class, () -> JavaDsl.annotationValue(((JavaType) null)).render(createRenderingContext()));
   }

   @Test
   void c_annotationUsage()
   {
      assertEquals("@org.example.MyAnnotation",
                   JavaDsl.annotationValue((TestFactory.create(JavaAnnotationUsage.class, "renderDeclaration", "@org.example.MyAnnotation")))
                          .render(createRenderingContext()));
   }

   @Test
   void c_annotationUsageNull()
   {
      assertThrows(NullPointerException.class, () -> JavaDsl.annotationValue(((JavaAnnotationUsage) null)).render(createRenderingContext()));
   }

   @Test
   void c_annotationValues()
   {
      assertEquals("{\"test\"}", JavaDsl.annotationValue((TestFactory.create(JavaAnnotationValue.StringValue.class, "\"test\""))).render(createRenderingContext()));
   }

   @Test
   void c_annotationValuesNull()
   {
      assertThrows(NullPointerException.class, () -> JavaDsl.annotationValue(((JavaAnnotationValue<Object>) null)).render(createRenderingContext()));
   }

   @Test
   void annotationValueRenderable()
   {
      assertEquals("{1, 1.0F}", JavaDsl.annotationValue(JavaDsl.annotationValue(1), JavaDsl.annotationValue(1F)).render(createRenderingContext()));
   }

   @Test
   void annotationValueRenderableNull()
   {
      assertThrows(NullPointerException.class, () -> JavaDsl.annotationValue(((AnnotationValueRenderable) null)).render(createRenderingContext()));
   }
}
