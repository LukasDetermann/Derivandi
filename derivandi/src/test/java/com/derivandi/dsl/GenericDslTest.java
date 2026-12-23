package com.derivandi.dsl;

import com.derivandi.api.dsl.VariableTypeRenderable;
import com.derivandi.api.dsl.generic.GenericRenderable;
import org.junit.jupiter.api.Test;

import static com.derivandi.api.dsl.JavaDsl.*;
import static com.derivandi.api.dsl.RenderingContext.createRenderingContext;
import static org.junit.jupiter.api.Assertions.assertEquals;

class GenericDslTest
{
   @Test
   void annotate()
   {
      assertEquals("@MyAnnotation1 @MyAnnotation2 T",
                   generic()
                          .annotate("MyAnnotation1")
                          .annotate(annotationUsage().type("MyAnnotation2"))
                          .name("T")
                          .renderDeclaration(createRenderingContext()));
   }

   @Test
   void extends_()
   {
      assertEquals("T extends MyClass & MyInterface & MyInterface2",
                   generic()
                          .name("T")
                          .extends_(class_().package_("org.example").name("MyClass"))
                          .extends_("MyInterface")
                          .extends_(interface_().package_("org.example").name("MyInterface2"))
                          .renderDeclaration(createRenderingContext()));
   }

   @Test
   void nested()
   {
      GenericRenderable bound = generic()
                                       .name("A")
                                       .extends_("MyClass");

      assertEquals("B extends A",
                   generic()
                          .name("B")
                          .extends_(bound)
                          .renderDeclaration(createRenderingContext()));
   }

   @Test
   void usage()
   {
      GenericRenderable generic = generic().name("T").extends_("MyClass");

      assertEquals("T t", parameter().type(generic).name("t").renderDeclaration(createRenderingContext()));
   }

   @Test
   void classDeclaration()
   {
      GenericRenderable generic = generic().name("T").extends_("Number");

      assertEquals("class MyClass <T extends Number> {\n}",
                   class_().noPackage().name("MyClass").genericDeclaration(generic).renderDeclaration(createRenderingContext()));
   }

   @Test
   void classDeclarationWithAnnotatedGeneric()
   {
      GenericRenderable generic = generic().annotate("MyAnnotation").name("T");

      assertEquals("class MyClass <@MyAnnotation T> {\n}",
                   class_().noPackage().name("MyClass").genericDeclaration(generic).renderDeclaration(createRenderingContext()));
   }

   @Test
   void classDeclarationWithIntersectionTypeBound()
   {
      GenericRenderable generic = generic().name("T").extends_("Number").extends_("java.io.Serializable");

      assertEquals("class MyClass <T extends Number & java.io.Serializable> {\n}",
                   class_().noPackage().name("MyClass").genericDeclaration(generic).renderDeclaration(createRenderingContext()));
   }

   @Test
   void interfaceDeclaration()
   {
      GenericRenderable generic = generic().name("T").extends_("Number");

      assertEquals("interface MyInterface <T extends Number> {\n}",
                   interface_().noPackage().name("MyInterface").genericDeclaration(generic).renderDeclaration(createRenderingContext()));
   }

   @Test
   void recordDeclaration()
   {
      GenericRenderable generic = generic().name("T").extends_("Number");

      assertEquals("record MyRecord() <T extends Number> {\n}",
                   record().noPackage().name("MyRecord").genericDeclaration(generic).renderDeclaration(createRenderingContext()));
   }

   @Test
   void methodDeclaration()
   {
      GenericRenderable generic = generic().name("T").extends_("Number");

      assertEquals("<T extends Number> void method() {}",
                   method().genericDeclaration(generic).resultType("void").name("method").renderDeclaration(createRenderingContext()));
   }

   @Test
   void constructorDeclaration()
   {
      GenericRenderable generic = generic().name("T").extends_("Number");

      assertEquals("<T extends Number> MyClass() {}",
                   constructor().genericDeclaration(generic).type("MyClass").renderDeclaration(createRenderingContext()));
   }

   @Test
   void interfaceDeclarationWithAnnotatedIntersectionTypeBound()
   {
      assertEquals("interface MyInterface <@MyAnnotation T extends Number & java.io.Serializable> {\n}",
                   interface_().noPackage()
                              .name("MyInterface")
                              .genericDeclaration(annotatedIntersectionGeneric())
                              .renderDeclaration(createRenderingContext()));
   }

   @Test
   void recordDeclarationWithAnnotatedIntersectionTypeBound()
   {
      assertEquals("record MyRecord() <@MyAnnotation T extends Number & java.io.Serializable> {\n}",
                   record().noPackage()
                         .name("MyRecord")
                         .genericDeclaration(annotatedIntersectionGeneric())
                         .renderDeclaration(createRenderingContext()));
   }

   @Test
   void methodDeclarationWithAnnotatedIntersectionTypeBound()
   {
      assertEquals("<@MyAnnotation T extends Number & java.io.Serializable> void method() {}",
                   method().genericDeclaration(annotatedIntersectionGeneric())
                          .resultType("void")
                          .name("method")
                          .renderDeclaration(createRenderingContext()));
   }

   @Test
   void constructorDeclarationWithAnnotatedIntersectionTypeBound()
   {
      assertEquals("<@MyAnnotation T extends Number & java.io.Serializable> MyClass() {}",
                   constructor().genericDeclaration(annotatedIntersectionGeneric())
                                .type("MyClass")
                                .renderDeclaration(createRenderingContext()));
   }

   @Test
   void classTypeUsage()
   {
      GenericRenderable generic = generic().name("T").extends_("Number");

      assertEquals("Box<T>", class_().noPackage().name("Box").genericUsage(generic).renderType(createRenderingContext()));
   }

   @Test
   void nestedClassTypeUsage()
   {
      assertEquals("Box<List<T>>",
                   class_().noPackage()
                           .name("Box")
                           .genericUsage(class_().noPackage().name("List").genericUsage("T"))
                           .renderType(createRenderingContext()));
   }

   @Test
   void deeplyNestedClassTypeUsage()
   {
      assertEquals("Box<List<Map<K, V>>>",
                   class_().noPackage().name("Box").genericUsage(nestedGenericType()).renderType(createRenderingContext()));
   }

   @Test
   void nestedWildcardTypeUsage()
   {
      assertEquals("Box<List<? extends Number>>",
                   class_().noPackage()
                           .name("Box")
                           .genericUsage(class_().noPackage().name("List").genericUsage("? extends Number"))
                           .renderType(createRenderingContext()));
   }

   @Test
   void nestedInterfaceTypeUsage()
   {
      assertEquals("Box<List<Map<K, V>>>",
                   interface_().noPackage().name("Box").genericUsage(nestedGenericType()).renderType(createRenderingContext()));
   }

   @Test
   void nestedRecordTypeUsage()
   {
      assertEquals("Box<List<Map<K, V>>>",
                   record().noPackage().name("Box").genericUsage(nestedGenericType()).renderType(createRenderingContext()));
   }

   @Test
   void nestedFieldType()
   {
      assertEquals("List<Map<K, V>> values;",
                   field().type(nestedGenericType()).name("values").renderDeclaration(createRenderingContext()));
   }

   @Test
   void nestedMethodResultType()
   {
      assertEquals("List<Map<K, V>> values() {}",
                   method().resultType(nestedGenericType()).name("values").renderDeclaration(createRenderingContext()));
   }

   @Test
   void nestedResultType()
   {
      assertEquals("List<Map<K, V>>", result().type(nestedGenericType()).renderDeclaration(createRenderingContext()));
   }

   @Test
   void nestedRecordComponentType()
   {
      assertEquals("List<Map<K, V>> values",
                   recordComponent().type(nestedGenericType()).name("values").renderDeclaration(createRenderingContext()));
   }

   @Test
   void nestedParameterType()
   {
      assertEquals("List<Map<K, V>> values",
                   parameter().type(nestedGenericType()).name("values").renderDeclaration(createRenderingContext()));
   }

   @Test
   void nestedMethodParameterType()
   {
      assertEquals("void method(List<Map<K, V>> values) {}",
                   method().resultType("void")
                          .name("method")
                          .parameter(parameter().type(nestedGenericType()).name("values"))
                          .renderDeclaration(createRenderingContext()));
   }

   @Test
   void nestedConstructorParameterType()
   {
      assertEquals("MyClass(List<Map<K, V>> values) {}",
                   constructor().type("MyClass")
                                .parameter(parameter().type(nestedGenericType()).name("values"))
                                .renderDeclaration(createRenderingContext()));
   }

   @Test
   void nestedClassExtendsTypeUsage()
   {
      assertEquals("class MyClass extends Base<List<Map<K, V>>> {\n}",
                   class_().noPackage()
                           .name("MyClass")
                           .extends_(class_().noPackage().name("Base").genericUsage(nestedGenericType()))
                           .renderDeclaration(createRenderingContext()));
   }

   @Test
   void nestedClassImplementsTypeUsage()
   {
      assertEquals("class MyClass implements SomeInterface<List<Map<K, V>>> {\n}",
                   class_().noPackage()
                           .name("MyClass")
                           .implements_(interface_().noPackage().name("SomeInterface").genericUsage(nestedGenericType()))
                           .renderDeclaration(createRenderingContext()));
   }

   @Test
   void nestedInterfaceExtendsTypeUsage()
   {
      assertEquals("interface MyInterface extends SomeInterface<List<Map<K, V>>> {\n}",
                   interface_().noPackage()
                            .name("MyInterface")
                            .extends_(interface_().noPackage().name("SomeInterface").genericUsage(nestedGenericType()))
                            .renderDeclaration(createRenderingContext()));
   }

   @Test
   void nestedRecordImplementsTypeUsage()
   {
      assertEquals("record MyRecord() implements SomeInterface<List<Map<K, V>>> {\n}",
                   record().noPackage()
                         .name("MyRecord")
                         .implements_(interface_().noPackage().name("SomeInterface").genericUsage(nestedGenericType()))
                         .renderDeclaration(createRenderingContext()));
   }

   @Test
   void nestedGenericBound()
   {
      assertEquals("T extends Comparable<List<T>>",
                   generic().name("T")
                           .extends_(interface_().noPackage()
                                                .name("Comparable")
                                                .genericUsage(class_().noPackage().name("List").genericUsage("T")))
                           .renderDeclaration(createRenderingContext()));
   }

   @Test
   void classExtendsGenericTypeUsage()
   {
      assertEquals("class MapProxyImpl <K, V> extends MapProxy<K, V> {\n}",
                   class_().noPackage()
                           .name("MapProxyImpl")
                           .genericDeclaration(generic("K"), generic("V"))
                           .extends_(class_().noPackage().name("MapProxy").genericUsage("K", "V"))
                           .renderDeclaration(createRenderingContext()));
   }

   @Test
   void interfaceTypeUsage()
   {
      GenericRenderable generic = generic().name("T").extends_("Number");

      assertEquals("Box<T>", interface_().noPackage().name("Box").genericUsage(generic).renderType(createRenderingContext()));
   }

   @Test
   void recordTypeUsage()
   {
      GenericRenderable generic = generic().name("T").extends_("Number");

      assertEquals("Box<T>", record().noPackage().name("Box").genericUsage(generic).renderType(createRenderingContext()));
   }

   @Test
   void fieldType()
   {
      GenericRenderable generic = generic().name("T").extends_("Number");

      assertEquals("T value;", field().type(generic).name("value").renderDeclaration(createRenderingContext()));
   }

   @Test
   void methodResultType()
   {
      GenericRenderable generic = generic().name("T").extends_("Number");

      assertEquals("T method() {}", method().resultType(generic).name("method").renderDeclaration(createRenderingContext()));
   }

   @Test
   void resultType()
   {
      GenericRenderable generic = generic().name("T").extends_("Number");

      assertEquals("T", result().type(generic).renderDeclaration(createRenderingContext()));
   }

   @Test
   void recordComponentType()
   {
      GenericRenderable generic = generic().name("T").extends_("Number");

      assertEquals("T value", recordComponent().type(generic).name("value").renderDeclaration(createRenderingContext()));
   }

   @Test
   void parameterType()
   {
      GenericRenderable generic = generic().name("T").extends_("Number");

      assertEquals("T value", parameter(generic, "value").renderDeclaration(createRenderingContext()));
   }

   @Test
   void methodThrowsType()
   {
      GenericRenderable generic = generic().name("T").extends_("Throwable");

      assertEquals("void method() throws T {}",
                   method().resultType("void").name("method").throws_(generic).renderDeclaration(createRenderingContext()));
   }

   @Test
   void constructorThrowsType()
   {
      GenericRenderable generic = generic().name("T").extends_("Throwable");

      assertEquals("MyClass() throws T {}",
                   constructor().type("MyClass").throws_(generic).renderDeclaration(createRenderingContext()));
   }

   @Test
   void api()
   {
      //@start region="api"
      assertEquals("T extends MyClass", generic().name("T").extends_("MyClass").renderDeclaration(createRenderingContext()));
      //@end
   }

   @Test
   void recursive()
   {
      //@start region="recursive"
      GenericRenderable a = generic().name("A");

      GenericRenderable b = generic().name("B").extends_(a);

      a = generic().name("A").extends_(b);

      assertEquals("A extends B, B extends A", a.renderDeclaration(createRenderingContext()) + ", " + b.renderDeclaration(createRenderingContext()));
      //@end
   }

   private static VariableTypeRenderable nestedGenericType()
   {
      return class_().noPackage()
                     .name("List")
                     .genericUsage(class_().noPackage().name("Map").genericUsage("K", "V"));
   }

   private static GenericRenderable annotatedIntersectionGeneric()
   {
      return generic().annotate("MyAnnotation")
                     .name("T")
                     .extends_("Number")
                     .extends_("java.io.Serializable");
   }
}
