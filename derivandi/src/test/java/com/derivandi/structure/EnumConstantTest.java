package com.derivandi.structure;

import com.derivandi.api.model.JavaAnnotation;
import com.derivandi.api.model.JavaAnnotationUsage;
import com.derivandi.api.model.JavaEnum;
import com.derivandi.api.model.JavaEnumConstant;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.lang.annotation.RetentionPolicy;

import static com.derivandi.api.test.ProcessorTest.processorTest;

class EnumConstantTest
{
   @Test
   void getSurrounding()
   {
      processorTest().process(context ->
                              {
                                 JavaEnum retentionPolicy = context.getEnum("java.lang.annotation.RetentionPolicy").orElseThrow();
                                 JavaEnumConstant source = retentionPolicy.getEnumConstant("SOURCE").orElseThrow();
                                 Assertions.assertEquals(retentionPolicy, source.getSurrounding());
                              })
                     .run();
   }

   @Test
   void getConstantValue()
   {
      processorTest().process(context ->
                              {
                                 JavaAnnotation retention = context.getAnnotation("java.lang.annotation.Retention").orElseThrow();
                                 JavaAnnotationUsage retentionUsage = retention.getFirstUsageOf(retention).orElseThrow();
                                 RetentionPolicy value = Enum.valueOf(RetentionPolicy.class,
                                                                      (retentionUsage.getValue("value")
                                                                                     .orElseThrow()
                                                                                     .asEnumConstant()
                                                                                     .getName()));

                                 Assertions.assertEquals(RetentionPolicy.RUNTIME, value);
                              })
                     .run();
   }


   @Test
   void getConstantValueSameCompilationUnit()
   {
      processorTest().withCodeToCompile("MyEnum.java", """
                                                       public enum MyEnum {
                                                           A,
                                                           B;
                                                       }
                                                       """)
                     .withCodeToCompile("MyAnnotation.java", """
                                                             @MyAnnotation(MyEnum.A)
                                                             public @interface MyAnnotation {
                                                                 MyEnum value();
                                                             }""")
                     .process(context ->
                              {
                                 JavaAnnotation retention = context.getAnnotation("MyAnnotation").orElseThrow();
                                 JavaAnnotationUsage retentionUsage = retention.getFirstUsageOf(retention).orElseThrow();
                                 JavaEnumConstant
                                       value = retentionUsage.getValue("value").orElseThrow().asEnumConstant();

                                 Assertions.assertEquals("A", value.getName());
                              })
                     .run();
   }
}
