package com.derivandi.structure;

import com.derivandi.api.model.JavaClass;
import com.derivandi.api.model.JavaPackage;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


class PackageTest
{
   @Test
   void testGetContent()
   {
      processorTest().withCodeToCompile("AnyClass.java", """
                                                         package com.derivandi.example.processed.test.packagee.not_empty;
                                                         
                                                         public class AnyClass {}""")
                     .process(context ->
                              {
                                 assertTrue(context.getPackage("asdkfh").isEmpty());

                                 JavaClass anyClass = context.getClass(
                                       "com.derivandi.example.processed.test.packagee.not_empty.AnyClass").orElseThrow();

                                 JavaPackage cPackage = context.getPackage("com.derivandi.example.processed.test.packagee.not_empty")
                                                               .get(0);

                                 assertEquals(List.of(anyClass), cPackage.getDeclared());
                              })
                     .run();
   }
}
