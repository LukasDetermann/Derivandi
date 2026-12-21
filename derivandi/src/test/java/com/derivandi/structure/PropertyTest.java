package com.derivandi.structure;

import com.derivandi.api.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.*;

class PropertyTest
{
   @Test
   void id()
   {
      processorTest().withCodeToCompile("Pojo", """
                                                class Pojo {
                                                   private Long id;
                                                   public Long getId() {return id;}
                                                   public void setId(Long id) {this.id = id;}
                                                }""")
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("Pojo").orElseThrow();
                                 List<JavaBeanProperty> properties = cClass.getProperties();

                                 assertEquals(2, properties.size());
                                 assertEquals("class", properties.get(0).getName());

                                 assertEquals("id", properties.get(1).getName());
                                 assertTrue(properties.get(1).isMutable());
                                 JavaNameable type = ((JavaNameable) properties.get(1).getType());
                                 assertEquals("Long", type.getName());
                                 JavaField field = properties.get(1).getField().orElseThrow();
                                 assertEquals("id", field.getName());
                                 JavaMethod getter = properties.get(1).getGetter();
                                 assertEquals("getId", getter.getName());
                                 JavaMethod setter = properties.get(1).getSetter().orElseThrow();
                                 assertEquals("setId", setter.getName());
                              })
                     .run();
   }

   @Test
   void isAndSet()
   {
      processorTest().withCodeToCompile("Pojo", """
                                                class Pojo {
                                                   public boolean isValid() {return false;}
                                                   public boolean getValid() {return false;}
                                                }""")
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("Pojo").orElseThrow();
                                 List<JavaBeanProperty> properties = cClass.getProperties();

                                 assertEquals(2, properties.size());
                                 assertEquals("class", properties.get(0).getName());

                                 assertEquals("valid", properties.get(1).getName());
                                 assertFalse(properties.get(1).isMutable());
                                 JavaNameable type = ((JavaNameable) properties.get(1).getType());
                                 assertEquals("boolean", type.getName());
                                 assertTrue(properties.get(1).getField().isEmpty());
                                 JavaMethod getter = properties.get(1).getGetter();
                                 assertEquals("isValid", getter.getName());
                                 assertTrue(properties.get(1).getSetter().isEmpty());
                              })
                     .run();
   }

   @Test
   void generic()
   {
      processorTest().withCodeToCompile("Pojo", """
                                                class Pojo {
                                                   private java.util.List<String> values;
                                                   public java.util.List<String> getValues() {return values;}
                                                   public void setValues(java.util.List<String> values) {this.values = values;}
                                                }""")
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("Pojo").orElseThrow();
                                 List<JavaBeanProperty> properties = cClass.getProperties();

                                 assertEquals(2, properties.size());
                                 assertEquals("class", properties.get(0).getName());

                                 assertEquals("values", properties.get(1).getName());
                                 assertTrue(properties.get(1).isMutable());
                                 JavaNameable type = ((JavaNameable) properties.get(1).getType());
                                 assertEquals("List", type.getName());
                                 JavaField field = properties.get(1).getField().orElseThrow();
                                 assertEquals("values", field.getName());
                                 JavaMethod getter = properties.get(1).getGetter();
                                 assertEquals("getValues", getter.getName());
                                 JavaMethod setter = properties.get(1).getSetter().orElseThrow();
                                 assertEquals("setValues", setter.getName());
                              })
                     .run();
   }

   @Test
   void sTrangeCase()
   {
      processorTest().withCodeToCompile("Pojo", """
                                                class Pojo {
                                                   private String sTrangeCase;
                                                   public String getsTrangeCase() {return sTrangeCase;}
                                                   public void setsTrangeCase(String sTrangeCase) {this.sTrangeCase = sTrangeCase;}
                                                }""")
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("Pojo").orElseThrow();
                                 List<JavaBeanProperty> properties = cClass.getProperties();

                                 assertEquals(2, properties.size());
                                 assertEquals("class", properties.get(0).getName());

                                 assertEquals("sTrangeCase", properties.get(1).getName());
                                 assertTrue(properties.get(1).isMutable());
                                 JavaNameable type = ((JavaNameable) properties.get(1).getType());
                                 assertEquals("String", type.getName());
                                 JavaField field = properties.get(1).getField().orElseThrow();
                                 assertEquals("sTrangeCase", field.getName());
                                 JavaMethod getter = properties.get(1).getGetter();
                                 assertEquals("getsTrangeCase", getter.getName());
                                 JavaMethod setter = properties.get(1).getSetter().orElseThrow();
                                 assertEquals("setsTrangeCase", setter.getName());
                              })
                     .run();
   }

   @Test
   void SCREAMING_SNAKE_CASE()
   {
      processorTest().withCodeToCompile("Pojo", """
                                                class Pojo {
                                                   private String NOT_A_CONSTANT;
                                                   public String getNOT_A_CONSTANT() {return NOT_A_CONSTANT;}
                                                   public void setNOT_A_CONSTANT(String NOT_A_CONSTANT) {this.NOT_A_CONSTANT = NOT_A_CONSTANT;}
                                                }""")
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("Pojo").orElseThrow();
                                 List<JavaBeanProperty> properties = cClass.getProperties();

                                 assertEquals(2, properties.size());
                                 assertEquals("class", properties.get(0).getName());

                                 assertEquals("NOT_A_CONSTANT", properties.get(1).getName());
                                 assertTrue(properties.get(1).isMutable());
                                 JavaNameable type = ((JavaNameable) properties.get(1).getType());
                                 assertEquals("String", type.getName());
                                 JavaField field = properties.get(1).getField().orElseThrow();
                                 assertEquals("NOT_A_CONSTANT", field.getName());
                                 JavaMethod getter = properties.get(1).getGetter();
                                 assertEquals("getNOT_A_CONSTANT", getter.getName());
                                 JavaMethod setter = properties.get(1).getSetter().orElseThrow();
                                 assertEquals("setNOT_A_CONSTANT", setter.getName());
                              })
                     .run();
   }

   @Test
   void voidMethod()
   {
      processorTest().withCodeToCompile("Pojo", """
                                                class Pojo {
                                                   public void foo() {}
                                                }""")
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("Pojo").orElseThrow();
                                 List<JavaBeanProperty> properties = cClass.getProperties();

                                 assertEquals(1, properties.size());
                                 assertEquals("class", properties.get(0).getName());
                              })
                     .run();
   }

   @Test
   void overwrittenAccessor()
   {
      processorTest().withCodeToCompile("Parent", "abstract class Parent{public abstract Long getId();}")
                     .withCodeToCompile("Child", "abstract class Child extends Parent{public abstract Long getId();}")
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("Child").orElseThrow();
                                 List<JavaBeanProperty> properties = cClass.getProperties();

                                 assertEquals(2, properties.size());
                                 assertEquals("id", properties.get(0).getName());
                                 assertEquals("class", properties.get(1).getName());

                                 JavaMethod getter = properties.get(0).getGetter();
                                 JavaDeclared cDeclared = getter.getSurrounding();
                                 assertEquals("Child", cDeclared.getName());
                              })
                     .run();
   }

   @Test
   void inheritedInterfaceAccessor()
   {
      processorTest().withCodeToCompile("PropertyContract", "interface PropertyContract { String getName(); }")
                     .withCodeToCompile("Pojo", "abstract class Pojo implements PropertyContract {}")
                     .process(context ->
                              {
                                 JavaClass pojo = context.getClass("Pojo").orElseThrow();

                                 assertTrue(pojo.getProperty("name").isPresent());
                              })
                     .run();
   }

   @Test
   void getterAndSetterFromSeparateInterfaces()
   {
      processorTest().withCodeToCompile("GetterContract", "interface GetterContract { String getName(); }")
                     .withCodeToCompile("SetterContract", "interface SetterContract { void setName(String name); }")
                     .withCodeToCompile("Pojo", "abstract class Pojo implements GetterContract, SetterContract {}")
                     .process(context ->
                              {
                                 JavaBeanProperty property = context.getClass("Pojo")
                                                                    .orElseThrow()
                                                                    .getProperty("name")
                                                                    .orElseThrow();

                                 assertTrue(property.isMutable());
                                 assertEquals("GetterContract", property.getGetter().getSurrounding().getName());
                                 assertEquals("SetterContract", property.getSetter().orElseThrow().getSurrounding().getName());
                              })
                     .run();
   }

   @Test
   void overloadedSetterWithMatchingType()
   {
      processorTest().withCodeToCompile("Pojo", """
                                                class Pojo {
                                                   public String getName() { return ""; }
                                                   public void setName(String name) {}
                                                   public void setName(Object name) {}
                                                }""")
                     .process(context ->
                              {
                                 JavaBeanProperty property = context.getClass("Pojo")
                                                                    .orElseThrow()
                                                                    .getProperty("name")
                                                                    .orElseThrow();

                                 assertTrue(property.isMutable());
                                 assertEquals("String", ((JavaNameable) property.getSetter().orElseThrow().getParameters()
                                                                                 .getFirst().getType()).getName());
                              })
                     .run();
   }

   @Test
   void setterSelection()
   {
      processorTest().withCodeToCompile("Pojo", """
                                                         interface TaskContract {}
                                                         class Task implements TaskContract {}
                                                         class Pojo {
                                                            public Number getAssignable() { return null; }
                                                            public void setAssignable(Integer value) {}

                                                            public String getSingleMismatch() { return ""; }
                                                            public void setSingleMismatch(Integer value) {}

                                                            public Number getOverloadedSubtype() { return null; }
                                                            public void setOverloadedSubtype(Integer value) {}
                                                            public void setOverloadedSubtype(String value) {}

                                                            public TaskContract getImplemented() { return null; }
                                                            public void setImplemented(Task value) {}
                                                            public void setImplemented(String value) {}

                                                            public Task getSingleImplemented() { return null; }
                                                            public void setSingleImplemented(TaskContract value) {}

                                                            public String getNoMatch() { return ""; }
                                                            public void setNoMatch(Integer value) {}
                                                            public void setNoMatch(Double value) {}

                                                            public String getReadOnly() { return ""; }
                                                         }""")
                              .process(context ->
                                       {
                                          JavaClass pojo = context.getClass("Pojo").orElseThrow();

                                          assertEquals("Integer", ((JavaNameable) pojo.getProperty("assignable")
                                                                                   .orElseThrow()
                                                                                   .getSetter()
                                                                                   .orElseThrow()
                                                                                   .getParameters()
                                                                                   .getFirst()
                                                                                   .getType()).getName());
                                          assertTrue(pojo.getProperty("singleMismatch").orElseThrow().getSetter().isEmpty());
                                          assertEquals("Integer", ((JavaNameable) pojo.getProperty("overloadedSubtype")
                                                                                          .orElseThrow()
                                                                                          .getSetter()
                                                                                          .orElseThrow()
                                                                                          .getParameters()
                                                                                          .getFirst()
                                                                                          .getType()).getName());
                                          assertEquals("Task", ((JavaNameable) pojo.getProperty("implemented")
                                                                                   .orElseThrow()
                                                                                   .getSetter()
                                                                                   .orElseThrow()
                                                                                   .getParameters()
                                                                                   .getFirst()
                                                                                   .getType()).getName());
                                          assertEquals("TaskContract", ((JavaNameable) pojo.getProperty("singleImplemented")
                                                                                          .orElseThrow()
                                                                                          .getSetter()
                                                                                          .orElseThrow()
                                                                                          .getParameters()
                                                                                          .getFirst()
                                                                                          .getType()).getName());
                                          assertTrue(pojo.getProperty("noMatch").orElseThrow().getSetter().isEmpty());
                                          assertTrue(pojo.getProperty("readOnly").orElseThrow().getSetter().isEmpty());
                                       })
                              .run();
   }

   @Test
   void duplicateInterfaceAccessors()
   {
      processorTest().withCodeToCompile("FirstContract", "interface FirstContract { String getName(); void setName(String name); }")
                     .withCodeToCompile("SecondContract", "interface SecondContract { String getName(); void setName(String name); }")
                     .withCodeToCompile("Pojo", "abstract class Pojo implements FirstContract, SecondContract {}")
                     .process(context ->
                              {
                                 JavaBeanProperty property = context.getClass("Pojo")
                                                                    .orElseThrow()
                                                                    .getProperty("name")
                                                                    .orElseThrow();

                                 assertTrue(property.isMutable());
                              })
                     .run();
   }

   @Test
   void covariantInterfaceAccessor()
   {
      processorTest().withCodeToCompile("FirstContract", "interface FirstContract { CharSequence getName(); }")
                     .withCodeToCompile("SecondContract", "interface SecondContract { String getName(); }")
                     .withCodeToCompile("Pojo", "abstract class Pojo implements FirstContract, SecondContract {}")
                     .process(context ->
                              {
                                 JavaBeanProperty property = context.getClass("Pojo")
                                                                    .orElseThrow()
                                                                    .getProperty("name")
                                                                    .orElseThrow();

                                 assertEquals("String", ((JavaNameable) property.getType()).getName());
                              })
                     .run();
   }

   @Test
   void wrappedBoolean()
   {
      processorTest().withCodeToCompile("Pojo", """
                                                class Pojo {
                                                   private Boolean flag;
                                                   public Boolean isFlag() {return flag;}
                                                   public void setFlag(Boolean id) {this.flag = flag;}
                                                }""")
                     .process(context ->
                              {
                                 JavaClass cClass = context.getClass("Pojo").orElseThrow();
                                 List<JavaBeanProperty> properties = cClass.getProperties();

                                 assertEquals(2, properties.size());
                                 assertEquals("class", properties.get(0).getName());
                                 assertEquals("flag", properties.get(1).getName());
                                 JavaField field = properties.get(1).getField().orElseThrow();
                                 assertEquals("flag", field.getName());
                                 JavaQualifiedNameable fieldType = (JavaQualifiedNameable) field.getType();
                                 assertEquals("java.lang.Boolean", fieldType.getQualifiedName());
                              })
                     .run();
   }
}
