package com.derivandi.dsl;

import com.derivandi.api.dsl.JavaDsl;
import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.dsl.class_.ClassImportStep;
import com.derivandi.api.model.JavaModifier;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ClassDslTest
{
   private static final ClassImportStep CLASS = JavaDsl.class_().package_("org.example");

   @Test
   void javadoc()
   {
      assertEquals("""
                   package org.example;
                   
                   /// some java doc
                   class MyClass {
                   }""",
                   CLASS.javadoc("/// some java doc")
                        .name("MyClass")
                        .renderDeclaration(RenderingContext.createRenderingContext()));
   }

   @Test
   void annotate()
   {
      assertEquals("""
                   package org.example;
                   
                   @MyAnnotation
                   @MyAnnotation
                   class MyClass {
                   }""",
                   CLASS.annotate("MyAnnotation")
                      .annotate(JavaDsl.annotationUsage().type("MyAnnotation"))
                      .name("MyClass")
                      .renderDeclaration(RenderingContext.createRenderingContext()));
   }

   @Test
   void modifier()
   {
      assertEquals("""
                   package org.example;
                   
                   public dings abstract public protected private final sealed non-sealed static strictfp class MyClass {
                   }""",
                   CLASS.modifier(JavaModifier.PUBLIC)
                      .modifier("dings")
                      .abstract_()
                      .public_()
                      .protected_()
                      .private_()
                      .final_()
                      .sealed()
                      .nonSealed()
                      .static_()
                      .strictfp_()
                      .name("MyClass")
                      .renderDeclaration(RenderingContext.createRenderingContext()));
   }

   @Test
   void genericDeclaration()
   {
      assertEquals("""
                   package org.example;
                   
                   class MyClass <T, V> {
                   }""",
                   CLASS.name("MyClass")
                      .genericDeclaration("T")
                      .genericDeclaration(JavaDsl.generic("V"))
                      .renderDeclaration(RenderingContext.createRenderingContext()));
   }

   @Test
   void extends_()
   {
      assertEquals("""
                   package org.example;
                   
                   class MyClass extends SomeOther {
                   }""",
                   CLASS.name("MyClass")
                        .extends_("SomeOther")
                        .renderDeclaration(RenderingContext.createRenderingContext()));

      assertEquals("""
                   package org.example;
                   
                   class MyClass extends Parent {
                   }""",
                   JavaDsl.class_()
                          .package_("org.example")
                          .name("MyClass")
                          .extends_(JavaDsl.class_().package_("org.example").name("Parent"))
                          .renderDeclaration(RenderingContext.createRenderingContext()));
   }

   @Test
   void implements_()
   {
      assertEquals("""
                   package org.example;
                   
                   class MyClass implements SomeInterface, Another {
                   }""",
                   CLASS.name("MyClass")
                        .implements_("SomeInterface")
                        .implements_(JavaDsl.interface_().package_("org.example").name("Another"))
                        .renderDeclaration(RenderingContext.createRenderingContext()));
   }

   @Test
   void implementsGenericInterface()
   {
      assertEquals("""
                   package org.example;

                   class MyClass implements SomeInterface<T> {
                   }""",
                   CLASS.name("MyClass")
                        .implements_(JavaDsl.interface_().noPackage().name("SomeInterface").genericUsage("T"))
                        .renderDeclaration(RenderingContext.createRenderingContext()));
   }

   @Test
   void permits()
   {
      assertEquals("""
                   package org.example;
                   
                   class MyClass permits Some, Thing {
                   }""",
                   CLASS.name("MyClass")
                        .permits("Some")
                        .permits(CLASS.name("Thing"))
                        .renderDeclaration(RenderingContext.createRenderingContext()));
   }

   @Test
   void body()
   {
      assertEquals("""
                   package org.example;
                   
                   class MyClass {
                      // some content
                   }""",
                   CLASS.name("MyClass")
                        .body("// some content")
                        .renderDeclaration(RenderingContext.createRenderingContext()));
   }

   @Test
   void field()
   {
      assertEquals("""
                   package org.example;
                   
                   class MyClass {
                   
                      String s;
                      private int i;
                   }""",
                   CLASS.name("MyClass")
                        .field("String s;")
                        .field(JavaDsl.field().private_().type("int").name("i"))
                        .renderDeclaration(RenderingContext.createRenderingContext()));
   }

   @Test
   void method()
   {
      assertEquals("""
                   package org.example;
                   
                   class MyClass {
                      abstract void foo() {}
                      
                      String myMethod() {}
                   
                   }""",
                   CLASS.name("MyClass")
                        .method("abstract void foo() {}")
                        .method(JavaDsl.method().result("String").name("myMethod"))
                        .renderDeclaration(RenderingContext.createRenderingContext()));
   }

   @Test
   void abstractMethod()
   {
      assertEquals("""
                   package org.example;
                   
                   abstract class MyClass {
                      abstract void foo();
                   
                   }""",
                   CLASS.abstract_()
                        .name("MyClass")
                        .method(JavaDsl.method().abstract_().result("void").name("foo"))
                        .renderDeclaration(RenderingContext.createRenderingContext()));
   }

   @Test
   void abstractModifierOverloads()
   {
      String expected = """
                      package org.example;

                      abstract class MyClass {
                         abstract void foo();

                      }""";

      assertEquals(expected,
                   CLASS.abstract_()
                        .name("MyClass")
                        .method(JavaDsl.method().modifier("abstract").result("void").name("foo"))
                        .renderDeclaration(RenderingContext.createRenderingContext()));
      assertEquals(expected,
                   CLASS.abstract_()
                        .name("MyClass")
                        .method(JavaDsl.method().modifier(JavaModifier.ABSTRACT).result("void").name("foo"))
                        .renderDeclaration(RenderingContext.createRenderingContext()));
   }

   @Test
   void nativeMethod()
   {
      assertEquals("""
                   package org.example;

                   class MyClass {
                      native void foo();

                   }""",
                   CLASS.name("MyClass")
                        .method(JavaDsl.method().native_().result("void").name("foo"))
                        .renderDeclaration(RenderingContext.createRenderingContext()));
   }

   @Test
   void nativeModifierOverloads()
   {
      String expected = """
                      package org.example;

                      class MyClass {
                         native void foo();

                      }""";

      assertEquals(expected,
                   CLASS.name("MyClass")
                        .method(JavaDsl.method().modifier("native").result("void").name("foo"))
                        .renderDeclaration(RenderingContext.createRenderingContext()));
      assertEquals(expected,
                   CLASS.name("MyClass")
                        .method(JavaDsl.method().modifier(JavaModifier.NATIVE).result("void").name("foo"))
                        .renderDeclaration(RenderingContext.createRenderingContext()));
   }

   @Test
   void inner()
   {
      assertEquals("""
                   package org.example;
                   
                   class MyClass {
                      class Inner {}
                      
                      class Inner2 {
                      }
                   
                   }""",
                   CLASS.name("MyClass")
                        .inner("class Inner {}")
                        .inner(JavaDsl.innerClass().outer(JavaDsl.class_().noPackage().name("Outer")).name("Inner2"))
                        .renderDeclaration(RenderingContext.createRenderingContext()));
   }

   @Test
   void instanceInitializer()
   {
      assertEquals("""
                      package org.example;
                      
                      class MyClass {
                         {
                            // something
                         }
                      }""",
                   CLASS.name("MyClass")
                        .instanceInitializer("// something\n")
                        .renderDeclaration(RenderingContext.createRenderingContext()));
   }

   @Test
   void staticInitializer()
   {
      assertEquals("""
                      package org.example;
                      
                      class MyClass {
                         static {
                            // something
                         }
                      }""",
                   CLASS.name("MyClass")
                        .staticInitializer("""
                                           // something
                                           """)
                        .renderDeclaration(RenderingContext.createRenderingContext()));
   }

   @Test
   void constructor()
   {
      assertEquals("""
                   package org.example;
                   
                   class MyClass {
                      MyClass() {}
                      
                      MyClass2() {}
                   
                   }""",
                   CLASS.name("MyClass")
                      .constructor("MyClass() {}")
                      .constructor(JavaDsl.constructor().type("MyClass2"))
                      .renderDeclaration(RenderingContext.createRenderingContext()));
   }

   @Test
   void copyright()
   {
      assertEquals("""
                   // some copyright
                   package org.example;
                   
                   /// some javadoc
                   class MyClass {
                   }""",
                   JavaDsl.class_()
                          .copyright("// some copyright")
                          .package_(JavaDsl.packageInfo().name("org.example"))
                          .javadoc("/// some javadoc")
                          .name("MyClass")
                          .renderDeclaration(RenderingContext.createRenderingContext()));
   }

   @Test
   void package_()
   {
      assertEquals("""
                   package org.example;
                   
                   class MyClass {
                   }""",
                   CLASS.name("MyClass")
                        .renderDeclaration(RenderingContext.createRenderingContext()));
   }

   @Test
   void import_()
   {
      assertEquals("""
                   package org.example;
                   
                   import some.thing;
                   import Dings;
                   import other.package.*;
                   import static foo.package.MyType.*;
                   import static org.example.MyInterface2.*;
                   
                   class MyClass {
                   }""",
                   CLASS.import_("some.thing")
                        .import_(JavaDsl.import_("Dings"))
                        .import_(JavaDsl.import_().package_(JavaDsl.packageInfo().name("other.package")))
                        .import_(JavaDsl.import_().static_().declared("foo.package.MyType"))
                        .import_(JavaDsl.import_().static_().declared(JavaDsl.annotation().package_("org.example").name("MyInterface2")))
                        .name("MyClass")
                        .renderDeclaration(RenderingContext.createRenderingContext()));
   }

   @Test
   void renderType()
   {
      assertEquals("MyClass<T, S>",
                   CLASS.name("MyClass")
                        .genericUsage("T")
                        .genericUsage("S")
                        .renderType(RenderingContext.createRenderingContext()));
   }

   @Test
   void renderQualifiedName()
   {
      assertEquals("org.example.MyClass",
                   CLASS.name("MyClass")
                        .renderQualifiedName(RenderingContext.createRenderingContext()));
   }

   @Test
   void renderQualifiedNameWithoutPackage()
   {
      assertEquals("MyClass",
                   JavaDsl.class_()
                          .noPackage()
                          .name("MyClass")
                          .renderQualifiedName(RenderingContext.createRenderingContext()));
   }

   @Test
   void renderQualifiedNameOfInnerClass()
   {
      assertEquals("org.example.Outer.Inner",
                   JavaDsl.innerClass()
                          .outer(JavaDsl.class_().package_("org.example").name("Outer"))
                          .name("Inner")
                          .renderQualifiedName(RenderingContext.createRenderingContext()));
   }

   @Test
   void renderQualifiedNameIncludesPackageWhenItIsTheCurrentPackage()
   {
      RenderingContext context = RenderingContext.createRenderingContext();
      context.setCurrentPackageName("org.example");

      assertEquals("org.example.MyClass", CLASS.name("MyClass").renderQualifiedName(context));
   }
}
