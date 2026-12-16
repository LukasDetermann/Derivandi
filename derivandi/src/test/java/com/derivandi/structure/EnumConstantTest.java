package com.derivandi.structure;

import com.derivandi.api.model.*;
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
                                 JavaEnum retentionPolicy = context.getEnumOrThrow("java.lang.annotation.RetentionPolicy");
                                 JavaEnumConstant source = retentionPolicy.getEnumConstantOrThrow("SOURCE");
                                 Assertions.assertEquals(retentionPolicy, source.getSurrounding());
                              })
                     .run();
   }

   @Test
   void getConstantValue()
   {
      processorTest().process(context ->
                              {
                                 JavaAnnotation retention = context.getAnnotationOrThrow("java.lang.annotation.Retention");
                                 JavaAnnotationUsage retentionUsage = retention.getFirstUsageOfOrThrow(retention);
                                 RetentionPolicy value = Enum.valueOf(RetentionPolicy.class,
                                                                      ((JavaNestedAnnotationValue.EnumValue) retentionUsage
                                                                            .getValueOrThrow("value")).getValue().getName());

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
                                 JavaAnnotation retention = context.getAnnotationOrThrow("MyAnnotation");
                                 JavaAnnotationUsage retentionUsage = retention.getFirstUsageOfOrThrow(retention);
                                 JavaEnumConstant
                                       value = ((JavaNestedAnnotationValue.EnumValue) retentionUsage.getValueOrThrow("value")).getValue();

                                 Assertions.assertEquals("A", value.getName());
                              })
                     .run();
   }
}
