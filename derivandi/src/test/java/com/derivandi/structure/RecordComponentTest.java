package com.derivandi.structure;

import com.derivandi.api.model.JavaClass;
import com.derivandi.api.model.JavaRecord;
import com.derivandi.api.model.JavaRecordComponent;
import org.junit.jupiter.api.Test;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RecordComponentTest
{
   @Test
   void isSubtype()
   {
      processorTest().withCodeToCompile("RecordComponentExample.java", "public record RecordComponentExample(Long id){}")
                     .process(context ->
                              {
                                 JavaClass number = context.getClassOrThrow("java.lang.Number");
                                 JavaRecord example = context.getRecordOrThrow("RecordComponentExample");
                                 JavaRecordComponent id = example.getRecordComponentOrThrow("id");
                                 assertTrue(id.isSubtypeOf(number));
                              })
                     .run();
   }

   @Test
   void isAssignableFrom()
   {
      processorTest().withCodeToCompile("RecordComponentExample.java", "public record RecordComponentExample(Long id){}")
                     .process(context ->
                              {
                                 JavaRecord example = context.getRecordOrThrow("RecordComponentExample");
                                 JavaRecordComponent id = example.getRecordComponentOrThrow("id");
                                 assertTrue(id.isAssignableFrom(context.getConstants().getPrimitiveLong()));
                              })
                     .run();
   }

   @Test
   void getRecord()
   {
      processorTest().withCodeToCompile("RecordComponentExample.java", "public record RecordComponentExample(Long id){}")
                     .process(context ->
                              {
                                 JavaRecord example = context.getRecordOrThrow("RecordComponentExample");
                                 JavaRecordComponent id = example.getRecordComponentOrThrow("id");
                                 assertEquals(example, id.getRecord());
                              })
                     .run();
   }

   @Test
   void getType()
   {
      processorTest().withCodeToCompile("RecordComponentExample.java", "public record RecordComponentExample(Long id){}")
                     .process(context ->
                              {
                                 JavaClass cLong = context.getClassOrThrow("java.lang.Long");

                                 JavaRecord example = context.getRecordOrThrow("RecordComponentExample");
                                 JavaRecordComponent id = example.getRecordComponentOrThrow("id");
                                 assertEquals(cLong, id.getType());
                              })
                     .run();
   }
}
