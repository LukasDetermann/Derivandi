package com.derivandi.article.intro.validation;

//@formatter:off
//tag::content[]
import com.derivandi.api.model.*;
import com.derivandi.api.processor.DerivandiProcessor;
import com.derivandi.api.processor.ProcessorBuilder;
import com.derivandi.api.processor.ProcessorConfiguration;
import com.derivandi.api.processor.SimpleContext;

import java.util.List;
import java.util.function.Predicate;

public class ValidationProcessor extends DerivandiProcessor {

   @Override
   public ProcessorConfiguration buildProcessor(ProcessorBuilder processorBuilder) {
      return processorBuilder.process(ValidationProcessor::process);
   }

   private static void process(SimpleContext context) {

      JavaAnnotation staticInterface = context.getAnnotation(StaticInterface.class.getName()).orElseThrow();

      for (JavaDeclared annotated : context.getDeclaredAnnotatedWith(staticInterface)) {

         JavaAnnotationUsage staticInterfaceUsage = annotated.getFirstUsageOf(staticInterface).orElseThrow();
         JavaAnnotationValue value = staticInterfaceUsage.getValue("value").orElseThrow();
         JavaType usedType = ((JavaAnnotationValue.TypeValue) value).getValue();

         if (!(usedType instanceof JavaInterface interfaceToImplement)) {
            context.logAndRaiseErrorAt(annotated, "Not an Interface");
            continue;
         }

         for (JavaMethod mandatoryMethod : interfaceToImplement.getMethods()) {
            if (mandatoryMethod.isStatic()) {
               continue;
            }
            if (doesNotOverwrite(annotated.getMethods(), mandatoryMethod)) {

               String msg = "Does not staticly overwrite: " + mandatoryMethod.getName();
               context.logAndRaiseErrorAt(annotated, msg);
            }
         }
      }
   }

   private static boolean doesNotOverwrite(List<JavaMethod> methods, JavaMethod mandatory) {
      return methods.stream()
                    .filter(JavaStaticModifiable::isStatic)
                    .filter(Predicate.not(JavaAccessModifiable::isPrivate))
                    .filter(method -> method.getName().equals(mandatory.getName()))
                    .noneMatch(method -> method.getParameterTypes().equals(mandatory.getParameterTypes()));
   }
}
//end::content[]
//@formatter:on