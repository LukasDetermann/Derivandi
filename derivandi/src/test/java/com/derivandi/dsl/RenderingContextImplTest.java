package com.derivandi.dsl;

import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.internal.dsl.QualifiedName;
import org.junit.jupiter.api.Test;

import static com.derivandi.internal.dsl.RenderingContextImpl.splitName;
import static org.junit.jupiter.api.Assertions.*;

class RenderingContextImplTest
{
   @Test
   void lowercaseType()
   {
      assertEquals(new QualifiedName("org.example", "myType"), splitName("org.example.myType"));
   }

   @Test
   void innerTypeNoPackage()
   {
      assertEquals(new QualifiedName(null, "Outer.Inner"), splitName("Outer.Inner"));
   }

   @Test
   void noPackage()
   {
      assertEquals(new QualifiedName(null, "MyType"), splitName("MyType"));
   }

   @Test
   void packageLessInnerTypeRendering()
   {
      RenderingContext context = RenderingContext.createRenderingContext();
      assertEquals("Outer.Inner", context.renderName(null, "Outer.Inner"));
      assertTrue(context.getImports().isEmpty());
   }

   @Test
   void qualifiedNameUsesCurrentPackageBeforeSplitting()
   {
      RenderingContext context = RenderingContext.createRenderingContext();
      context.setCurrentPackageName("lowercase");

      assertEquals("outer.inner", context.renderName("lowercase.outer.inner"));
      assertTrue(context.getImports().isEmpty());
   }

   @Test
   void currentTypeNameIsRegisteredForAutomaticImports()
   {
      RenderingContext context = RenderingContext.createRenderingContext();
      context.setCurrentPackageName("org.example");
      context.setCurrentTypeName("String");

      assertEquals("java.lang.String", context.renderName("java.lang", "String"));
   }

   @Test
   void innerType()
   {
      assertEquals(new QualifiedName("org.example", "Outer.Inner"), splitName("org.example.Outer.Inner"));
   }

   @Test
   void simpleType()
   {
      assertEquals(new QualifiedName("org.example", "MyType"), splitName("org.example.MyType"));
   }

   @Test
   void multiDot()
   {
      assertDoesNotThrow(() -> splitName("..org.example...MyType.."));
   }

   @Test
   void illegal()
   {
      assertThrows(IllegalArgumentException.class, () -> splitName(""));
      assertThrows(IllegalArgumentException.class, () -> splitName("..."));
      assertThrows(NullPointerException.class, () -> splitName(null));
   }

   @Test
   void withSurroundingRestoresStateAfterException()
   {
      RenderingContext context = RenderingContext.createRenderingContext();

      assertThrows(IllegalStateException.class,
                   () -> context.withSurrounding("scope", ignored -> {
                      throw new IllegalStateException();
                   }));

      assertTrue(context.getSurrounding().isEmpty());
   }
}