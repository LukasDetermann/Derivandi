package com.derivandi.dsl;

import com.derivandi.api.dsl.VariableTypeRenderable;
import org.junit.jupiter.api.Test;

import static com.derivandi.api.dsl.JavaDsl.*;
import static com.derivandi.api.dsl.RenderingContext.createRenderingContext;
import static org.junit.jupiter.api.Assertions.assertEquals;

class WildcardDslTest
{
   @Test
   void classTypeUsage()
   {
      assertEquals("Box<?>", class_().noPackage().name("Box").genericUsage("?").renderType(createRenderingContext()));
   }

   @Test
   void classTypeUsageWithExtendsWildcard()
   {
      assertEquals("Box<? extends Number>",
                   class_().noPackage().name("Box").genericUsage("? extends Number").renderType(createRenderingContext()));
   }

   @Test
   void classTypeUsageWithSuperWildcard()
   {
      assertEquals("Box<? super Number>",
                   class_().noPackage().name("Box").genericUsage("? super Number").renderType(createRenderingContext()));
   }

   @Test
   void interfaceTypeUsage()
   {
      assertEquals("Box<? extends Number>",
                   interface_().noPackage().name("Box").genericUsage("? extends Number").renderType(createRenderingContext()));
   }

   @Test
   void interfaceTypeUsageWithUnboundedWildcard()
   {
      assertEquals("Box<?>", interface_().noPackage().name("Box").genericUsage("?").renderType(createRenderingContext()));
   }

   @Test
   void interfaceTypeUsageWithSuperWildcard()
   {
      assertEquals("Box<? super Number>",
                   interface_().noPackage().name("Box").genericUsage("? super Number").renderType(createRenderingContext()));
   }

   @Test
   void recordTypeUsage()
   {
      assertEquals("Box<? super Number>",
                   record().noPackage().name("Box").genericUsage("? super Number").renderType(createRenderingContext()));
   }

   @Test
   void recordTypeUsageWithUnboundedWildcard()
   {
      assertEquals("Box<?>", record().noPackage().name("Box").genericUsage("?").renderType(createRenderingContext()));
   }

   @Test
   void recordTypeUsageWithExtendsWildcard()
   {
      assertEquals("Box<? extends Number>",
                   record().noPackage().name("Box").genericUsage("? extends Number").renderType(createRenderingContext()));
   }

   @Test
   void fieldType()
   {
      assertEquals("List<?> values;", field().type("List<?>").name("values").renderDeclaration(createRenderingContext()));
   }

   @Test
   void fieldTypeWithExtendsWildcard()
   {
      assertEquals("List<? extends Number> values;",
                   field().type(listWithWildcard("? extends Number")).name("values").renderDeclaration(createRenderingContext()));
   }

   @Test
   void fieldTypeWithSuperWildcard()
   {
      assertEquals("List<? super Number> values;",
                   field().type(listWithWildcard("? super Number")).name("values").renderDeclaration(createRenderingContext()));
   }

   @Test
   void methodResultType()
   {
      assertEquals("List<? extends Number> values() {}",
                   method().resultType("List<? extends Number>").name("values").renderDeclaration(createRenderingContext()));
   }

   @Test
   void methodResultTypeWithUnboundedWildcard()
   {
      assertEquals("List<?> values() {}",
                   method().resultType(listWithWildcard("?")).name("values").renderDeclaration(createRenderingContext()));
   }

   @Test
   void methodResultTypeWithSuperWildcard()
   {
      assertEquals("List<? super Number> values() {}",
                   method().resultType(listWithWildcard("? super Number")).name("values").renderDeclaration(createRenderingContext()));
   }

   @Test
   void resultType()
   {
      assertEquals("List<? super Number>", result().type("List<? super Number>").renderDeclaration(createRenderingContext()));
   }

   @Test
   void resultTypeWithUnboundedWildcard()
   {
      assertEquals("List<?>", result().type(listWithWildcard("?")).renderDeclaration(createRenderingContext()));
   }

   @Test
   void resultTypeWithExtendsWildcard()
   {
      assertEquals("List<? extends Number>",
                   result().type(listWithWildcard("? extends Number")).renderDeclaration(createRenderingContext()));
   }

   @Test
   void recordComponentType()
   {
      assertEquals("List<?> values", recordComponent().type("List<?>").name("values").renderDeclaration(createRenderingContext()));
   }

   @Test
   void recordComponentTypeWithExtendsWildcard()
   {
      assertEquals("List<? extends Number> values",
                   recordComponent().type(listWithWildcard("? extends Number"))
                                   .name("values")
                                   .renderDeclaration(createRenderingContext()));
   }

   @Test
   void recordComponentTypeWithSuperWildcard()
   {
      assertEquals("List<? super Number> values",
                   recordComponent().type(listWithWildcard("? super Number"))
                                   .name("values")
                                   .renderDeclaration(createRenderingContext()));
   }

   @Test
   void parameterType()
   {
      assertEquals("List<? extends Number> values",
                   parameter().type("List<? extends Number>").name("values").renderDeclaration(createRenderingContext()));
   }

   @Test
   void parameterTypeWithUnboundedWildcard()
   {
      assertEquals("List<?> values",
                   parameter().type(listWithWildcard("?")).name("values").renderDeclaration(createRenderingContext()));
   }

   @Test
   void parameterTypeWithSuperWildcard()
   {
      assertEquals("List<? super Number> values",
                   parameter().type(listWithWildcard("? super Number")).name("values").renderDeclaration(createRenderingContext()));
   }

   @Test
   void nestedSuperWildcardTypeUsage()
   {
      assertEquals("Box<List<? super Number>>",
                   class_().noPackage()
                           .name("Box")
                           .genericUsage(class_().noPackage().name("List").genericUsage("? super Number"))
                           .renderType(createRenderingContext()));
   }

   @Test
   void deeplyNestedWildcardTypeUsage()
   {
      assertEquals("Box<List<Map<String, ? extends Number>>>",
                   class_().noPackage()
                           .name("Box")
                           .genericUsage(nestedWildcardType("? extends Number"))
                           .renderType(createRenderingContext()));
   }

   @Test
   void nestedWildcardFieldType()
   {
      assertEquals("List<Map<String, ? extends Number>> values;",
                   field().type(nestedWildcardType("? extends Number"))
                          .name("values")
                          .renderDeclaration(createRenderingContext()));
   }

   @Test
   void nestedWildcardMethodResultType()
   {
      assertEquals("List<Map<String, ? super Number>> values() {}",
                   method().resultType(nestedWildcardType("? super Number"))
                          .name("values")
                          .renderDeclaration(createRenderingContext()));
   }

   @Test
   void nestedWildcardResultType()
   {
      assertEquals("List<Map<String, ?>>",
                   result().type(nestedWildcardType("?")).renderDeclaration(createRenderingContext()));
   }

   @Test
   void nestedWildcardRecordComponentType()
   {
      assertEquals("List<Map<String, ? extends Number>> values",
                   recordComponent().type(nestedWildcardType("? extends Number"))
                                   .name("values")
                                   .renderDeclaration(createRenderingContext()));
   }

   @Test
   void nestedWildcardParameterType()
   {
      assertEquals("List<Map<String, ? super Number>> values",
                   parameter().type(nestedWildcardType("? super Number"))
                              .name("values")
                              .renderDeclaration(createRenderingContext()));
   }

   private static VariableTypeRenderable listWithWildcard(String wildcard)
   {
      return class_().noPackage().name("List").genericUsage(wildcard);
   }

   private static VariableTypeRenderable nestedWildcardType(String wildcard)
   {
      return class_().noPackage()
                     .name("List")
                     .genericUsage(class_().noPackage().name("Map").genericUsage("String", wildcard));
   }
}