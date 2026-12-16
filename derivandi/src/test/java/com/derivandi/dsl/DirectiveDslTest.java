package com.derivandi.dsl;

import com.derivandi.TestFactory;
import com.derivandi.api.dsl.JavaDsl;
import com.derivandi.api.model.JavaClass;
import com.derivandi.api.model.JavaModule;
import com.derivandi.api.model.JavaPackage;
import org.junit.jupiter.api.Test;

import static com.derivandi.api.dsl.RenderingContext.createRenderingContext;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DirectiveDslTest
{
   @Test
   void exports()
   {
      //@start region="exports-api-simple-string"
      assertEquals("exports org.example;", JavaDsl.exports("org.example").renderDeclaration(createRenderingContext()));
      //@end

      assertEquals("exports org.example to module;", JavaDsl.exports().package_("org.example").to("module").renderDeclaration(createRenderingContext()));

      JavaPackage aPackage = TestFactory.create(JavaPackage.class, "renderQualifiedName", "org.example");
      JavaModule module = TestFactory.create(JavaModule.class, "renderQualifiedName", "andAnotherOne");

      //@start region="exports-api-simple-type"
      assertEquals("exports org.example;", JavaDsl.exports(aPackage).renderDeclaration(createRenderingContext()));
      //@end

      //@start region="exports-api"
      assertEquals("""
                   exports org.example to
                   anotherOne,
                   andAnotherOne;""",
                   JavaDsl.exports().package_(aPackage)
                          .to("anotherOne")
                          .to(module)
                          .renderDeclaration(createRenderingContext()));
      //@end
   }

   @Test
   void uses()
   {
      //@start region="uses-api-string"
      assertEquals("uses org.example.MySpi;", JavaDsl.uses("org.example.MySpi").renderDeclaration(createRenderingContext()));
      //@end

      JavaClass service = TestFactory.create(JavaClass.class, "getQualifiedName", "org.example.MySpi");

      //@start region="uses-api-type"
      assertEquals("uses org.example.MySpi;", JavaDsl.uses(service).renderDeclaration(createRenderingContext()));
      //@end
   }

   @Test
   void opens()
   {
      //@start region="opens-api-simple-string"
      assertEquals("opens org.example;", JavaDsl.opens("org.example").renderDeclaration(createRenderingContext()));
      //@end

      assertEquals("opens org.example to module;", JavaDsl.opens().package_("org.example").to("module").renderDeclaration(createRenderingContext()));

      JavaPackage aPackage = TestFactory.create(JavaPackage.class, "renderQualifiedName", "org.example");
      JavaModule module = TestFactory.create(JavaModule.class, "renderQualifiedName", "andAnotherOne");

      //@start region="opens-api-simple-type"
      assertEquals("opens org.example;", JavaDsl.opens(aPackage).renderDeclaration(createRenderingContext()));
      //@end

      //@start region="opens-api"
      assertEquals("""
                   opens org.example to
                   anotherOne,
                   andAnotherOne;""",
                   JavaDsl.opens().package_(aPackage)
                          .to("anotherOne")
                          .to(module)
                          .renderDeclaration(createRenderingContext()));
      //@end
   }

   @Test
   void requires()
   {
      //@start region="requires-api"
      assertEquals("requires transitive org.example;",
                   JavaDsl.requires()
                          .transitive()
                          .dependency("org.example")
                          .renderDeclaration(createRenderingContext()));
      //@end
   }

   @Test
   void provides()
   {
      //@start region="provides-api"
      assertEquals("""
                   provides org.example.Spi with
                   org.example.Implementation1,
                   org.example.Implementation2;""",
                   JavaDsl.provides()
                          .service("org.example.Spi")
                          .with("org.example.Implementation1")
                          .with("org.example.Implementation2")
                          .renderDeclaration(createRenderingContext()));
      //@end
   }
}
