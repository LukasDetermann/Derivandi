package com.derivandi.structure;

import com.derivandi.api.model.JavaClass;
import com.derivandi.api.model.JavaConstructor;
import com.derivandi.api.model.JavaParameter;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static java.util.Collections.emptyList;
import static org.junit.jupiter.api.Assertions.*;

class ConstructorTest
{
   @Test
   void getEmptyParameters()
   {
      processorTest().withCodeToCompile("DefaultConstructorExample.java", "public class DefaultConstructorExample{}")
                     .process(context ->
                              {
                                 JavaClass example = context.getClassOrThrow("DefaultConstructorExample");
                                 JavaConstructor constructor = example.getConstructors().get(0);

                                 assertEquals(0, constructor.getParameters().size());
                              })
                     .run();
   }

   @Test
   void getParameters()
   {
      processorTest().withCodeToCompile("ConstructorExample.java", "public class ConstructorExample {public ConstructorExample(Long id) {}}")
                     .process(context ->
                              {
                                 JavaClass example = context.getClassOrThrow("ConstructorExample");
                                 JavaClass aLong = context.getClassOrThrow("java.lang.Long");
                                 JavaConstructor constructor = example.getConstructors().get(0);
                                 List<JavaParameter> parameters = constructor.getParameters();

                                 assertEquals(1, parameters.size());
                                 assertEquals(aLong, parameters.get(0).getType());
                              })
                     .run();
   }

   @Test
   void getParameterTypes()
   {
      processorTest().withCodeToCompile("ConstructorExample.java", "public class ConstructorExample {public ConstructorExample(Long id) {}}")
                     .process(context ->
                              {
                                 JavaClass aLong = context.getClassOrThrow("java.lang.Long");
                                 JavaClass example = context.getClassOrThrow("ConstructorExample");
                                 JavaConstructor constructor = example.getConstructors().get(0);

                                 assertEquals(List.of(aLong), constructor.getParameterTypes());
                              })
                     .run();
   }

   @Test
   void getThrows()
   {
      processorTest().withCodeToCompile("ConstructorExample.java", """
                                                                   import java.io.IOException;
                                                                   
                                                                   public class ConstructorExample {
                                                                      public ConstructorExample(Long id) {}
                                                                      public ConstructorExample(String name) throws IOException {}
                                                                   }
                                                                   """)
                     .process(context ->
                              {
                                 JavaClass ioException = context.getClassOrThrow("java.io.IOException");
                                 JavaClass example = context.getClassOrThrow("ConstructorExample");
                                 List<JavaConstructor> constructors = example.getConstructors();

                                 assertEquals(emptyList(), constructors.get(0).getThrows());
                                 assertEquals(List.of(ioException), constructors.get(1).getThrows());
                              })
                     .run();
   }

   @Test
   void isVarArgs()
   {
      processorTest().withCodeToCompile("ConstructorExample.java", """
                                                                   import java.io.IOException;
                                                                   
                                                                   public class ConstructorExample {
                                                                      public ConstructorExample(Long id) {}
                                                                      public ConstructorExample(String... names) {}
                                                                   }
                                                                   """)
                     .process(context ->
                              {
                                 JavaClass example = context.getClassOrThrow("ConstructorExample");
                                 List<JavaConstructor> constructors = example.getConstructors();
                                 assertFalse(constructors.get(0).isVarArgs());
                                 assertTrue(constructors.get(1).isVarArgs());
                              })
                     .run();
   }

   @Test
   void getSurrounding()
   {
      processorTest().withCodeToCompile("ConstructorExample.java", """
                                                                   import java.io.IOException;
                                                                   
                                                                   public class ConstructorExample {
                                                                      public ConstructorExample(Long id) {}
                                                                      public ConstructorExample(String name) throws IOException {}
                                                                      public ConstructorExample(String... names) {}
                                                                   }
                                                                   """)
                     .process(context ->
                              {
                                 JavaClass example = context.getClassOrThrow("ConstructorExample");
                                 JavaConstructor constructor = example.getConstructors().get(0);
                                 assertEquals(example, constructor.getSurrounding());
                              })
                     .run();
   }

   @Test
   void getReceiverType()
   {
      processorTest().withCodeToCompile("DefaultConstructorExample.java", "public class DefaultConstructorExample{}")
                     .withCodeToCompile("ReceiverExample.java", """
                                                                public class ReceiverExample {
                                                                   public class Inner {
                                                                      public Inner(ReceiverExample ReceiverExample.this) {}
                                                                   }
                                                                }
                                                                """)
                     .process(context ->
                              {
                                 JavaClass defaultConstructorExample = context.getClassOrThrow("DefaultConstructorExample");
                                 JavaConstructor defaultConstructor = defaultConstructorExample.getConstructors().get(0);
                                 assertTrue(defaultConstructor.getReceiverType().isEmpty());

                                 JavaClass example = context.getClassOrThrow("ReceiverExample");
                                 JavaClass inner = context.getClassOrThrow("ReceiverExample.Inner");
                                 JavaConstructor constructor = inner.getConstructors().get(0);
                                 assertEquals(example, constructor.getReceiverType().orElseThrow());
                              })
                     .run();
   }
}
