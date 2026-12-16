package com.derivandi.api.model;

import java.util.List;
import java.util.Optional;

sealed public interface JavaExecutable
      extends JavaAnnotationable,
              JavaNameable,
              JavaModifiable,
              JavaModuleEnclosed,
              JavaDocumented
      permits JavaConstructor,
              JavaMethod
{
   /**
    * {@snippet :
    *  public MyObject(String param){}//@highlight substring="String param"
    * }
    * Returns the formal parameters, meaning everything but the Receiver.
    * <p>
    * there is a bug in {@link java.lang.reflect.Executable#getParameters()} for {@link java.lang.reflect.Constructor}s. For
    * {@link JavaConstructor}s with more than one {@link JavaParameter} of the {@link #getReceiverType()} a Receiver will be returned.
    */
   List<JavaParameter> getParameters();

   default Optional<JavaParameter> getParameter(String name)
   {
      return getParameters().stream().filter(parameter -> parameter.getName().equals(name)).findAny();
   }

   default JavaParameter getParameterOrThrow(String name)
   {
      return getParameter(name).orElseThrow();
   }

   List<JavaType> getParameterTypes();

   List<JavaClass> getThrows();

   /**
    * {@link List#of(Object[])}
    */
   boolean isVarArgs();

   boolean isDeprecated();

   boolean isSubsignatureOf(JavaExecutable method);

   boolean isSubsignatureFor(JavaExecutable method);

   JavaOrigin getOrigin();

   /**
    * returns the {@link JavaDeclared} that surrounds this {@link JavaExecutable}
    */
   JavaDeclared getSurrounding();

   /**
    * {@snippet class = "com.derivandi.javadoc.GenericUsageTest" region = "GenericUsage.getGenerics"}
    */
   List<JavaGeneric> getGenericDeclarations();

   /**
    * The receiver represents the instance the method is called on. This language feature is barely used, it makes it possible to annotate "this".
    * {@snippet class = "com.derivandi.javadoc.ReceiverUsageTest" region = "ReceiverUsageTest.method"}
    */
   Optional<JavaDeclared> getReceiverType();

   /**
    * The receiver represents the instance the method is called on. This language feature is barely used, it makes it possible to annotate "this".
    * {@snippet class = "com.derivandi.javadoc.ReceiverUsageTest" region = "ReceiverUsageTest.method"}
    */
   Optional<JavaReceiver> getReceiver();

   /**
    * The receiver represents the instance the method is called on. This language feature is barely used, it makes it possible to annotate "this".
    * {@snippet class = "com.derivandi.javadoc.ReceiverUsageTest" region = "ReceiverUsageTest.method"}
    */
   default JavaReceiver getReceiverOrThrow()
   {
      return getReceiver().orElseThrow();
   }
}
