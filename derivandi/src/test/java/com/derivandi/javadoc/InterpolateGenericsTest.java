package com.derivandi.javadoc;

import com.derivandi.api.model.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static com.derivandi.api.test.ProcessorTest.processorTest;

public class InterpolateGenericsTest
{
   @Test
   void interpolateGenerics()
   {
      processorTest().withCodeToCompile("MyClass.java",
                                        //@start region="InterpolateGenerics.interpolateGenerics.code"
                                        "public class MyClass<A extends Comparable<B>, B extends Comparable<A>> {}"
                                        //@end
                                       )
                     .process(context ->
                              {
                                 //@start region="InterpolateGenerics.interpolateGenerics"
                                 JavaClass myClass = context.getClass("MyClass").orElseThrow();
                                 JavaDeclared string = context.getDeclared("java.lang.String").orElseThrow();

                                 JavaClass withGenerics = myClass.withGenerics(string,
                                                                               //the unboundWildcard will be replaced with the result
                                                                               context.getConstants().getUnboundWildcard());

                                 JavaClass capture = withGenerics.capture();

                                 JavaType stringRep = Optional.of(capture.getGenericUsages().get(1))
                                                              .map(JavaGeneric.class::cast)
                                                              .map(JavaGeneric::getBound)
                                                              .map(JavaInterface.class::cast)
                                                              .map(JavaInterface::getGenericUsages)
                                                              .map(types -> types.get(0))
                                                              .orElseThrow();

                                 Assertions.assertEquals(string, stringRep);
                                 //@end
                              })
                     .run();
   }
}
