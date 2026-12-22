package com.derivandi.structure;

import com.derivandi.api.model.JavaClass;
import com.derivandi.api.model.JavaRecord;
import com.derivandi.api.model.JavaRecordComponent;
import org.junit.jupiter.api.Test;

import static com.derivandi.api.dsl.RenderingContext.createRenderingContext;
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
                                 JavaClass number = context.getClass("java.lang.Number").orElseThrow();
                                 JavaRecord example = context.getRecord("RecordComponentExample").orElseThrow();
                                 JavaRecordComponent id = example.getRecordComponent("id").orElseThrow();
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
                                 JavaRecord example = context.getRecord("RecordComponentExample").orElseThrow();
                                 JavaRecordComponent id = example.getRecordComponent("id").orElseThrow();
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
                                 JavaRecord example = context.getRecord("RecordComponentExample").orElseThrow();
                                 JavaRecordComponent id = example.getRecordComponent("id").orElseThrow();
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
                                 JavaClass cLong = context.getClass("java.lang.Long").orElseThrow();

                                 JavaRecord example = context.getRecord("RecordComponentExample").orElseThrow();
                                 JavaRecordComponent id = example.getRecordComponent("id").orElseThrow();
                                 assertEquals(cLong, id.getType());
                              })
                     .run();
   }

   @Test
   void renderParameterizedType()
   {
      processorTest().withCodeToCompile("RecordComponentExample.java",
                                        "public record RecordComponentExample(java.util.List<String> values) {}")
                     .process(context ->
                              {
                                 JavaRecord example = context.getRecord("RecordComponentExample").orElseThrow();
                                 JavaRecordComponent values = example.getRecordComponent("values").orElseThrow();

                                 assertTrue(values.renderDeclaration(createRenderingContext()).contains("String"));
                              })
                     .run();
   }

   @Test
   void genericUsageRespectsRecordComponentTypes()
   {
      processorTest().withCodeToCompile("GenericRecordUsage.java",
                                        """
                                        record GenericRecord<T>(T value) {}
                                        class GenericRecordUsage {
                                           GenericRecord<String> record;
                                        }
                                        """)
                     .process(context ->
                              {
                                 JavaClass string = context.getClass("java.lang.String").orElseThrow();
                                 JavaRecord record = (JavaRecord) context.getClass("GenericRecordUsage")
                                                                         .orElseThrow()
                                                                         .getField("record")
                                                                         .orElseThrow()
                                                                         .getType();
                                 JavaRecordComponent component = record.getRecordComponent("value").orElseThrow();

                                 assertEquals(string, component.getType());
                                 assertEquals(string, component.getGetter().getResultType());
                              })
                     .run();
   }
}
