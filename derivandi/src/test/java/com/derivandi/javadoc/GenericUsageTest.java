package com.derivandi.javadoc;

import com.derivandi.api.model.JavaInterface;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static com.derivandi.api.test.ProcessorTest.processorTest;

public class GenericUsageTest
{
   @Test
   void isSubtypeOf()
   {
      processorTest().process(context ->
                              {
                                 //@start region="GenericUsage.isSubtypeOf"
                                 JavaInterface interfaceToTest = context.getInterface("java.util.List").orElseThrow();
                                 JavaInterface erasure = interfaceToTest.erasure();
                                 JavaInterface erasedCollection = context.getInterface("java.util.Collection").orElseThrow().erasure();
                                 Assertions.assertTrue(erasure.isSubtypeOf(erasedCollection));//@highlight substring="isSubtypeOf"
                                 //@end
                              })
                     .run();
   }

   <T> void getGenerics()
   {
      //@start region="GenericUsage.getGenerics"
      List<T>//@highlight substring="T"
            //@end
            test = new ArrayList<>();
   }

   void getGenericTypes()
   {
      //@start region="GenericUsage.getGenericTypes"
      List<String>//@highlight substring="String"
            //@end
            test = new ArrayList<>();
   }
}
