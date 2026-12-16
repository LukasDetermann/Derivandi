package com.derivandi.javadoc;

import com.derivandi.api.model.JavaClass;
import com.derivandi.api.model.JavaWildcard;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static com.derivandi.api.test.ProcessorTest.processorTest;

public class WildcardTest
{
   @Test
   void contains()
   {
      processorTest().process(context ->
                              {
                                 //@start region="Wildcard.contains"
                                 JavaClass number = context.getClass("java.lang.Number").orElseThrow();
                                 JavaWildcard wildcard = number.asExtendsWildcard();
                                 Assertions.assertTrue(wildcard.contains(context.getClass("java.lang.Long").orElseThrow()));//@highlight substring="contains"
                                 //@end
                              })
                     .run();
   }
}