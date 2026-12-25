package com.derivandi.article.intro;

//tag::index-processor[]
import com.derivandi.api.model.JavaClass;
import com.derivandi.api.processor.DerivandiProcessor;
import com.derivandi.api.processor.ProcessorBuilder;
import com.derivandi.api.processor.ProcessorConfiguration;
import com.derivandi.api.processor.SimpleContext;

public final class MyProcessor extends DerivandiProcessor
{
   @Override
   public ProcessorConfiguration buildProcessor(ProcessorBuilder builder)
   {
      return builder.process(MyProcessor::process);
   }

   private static void process(SimpleContext context)
   {
      for (JavaClass annotated : context.getClassesAnnotatedWith(Deprecated.class.getName()))
      {
         context.logInfo("Found @Deprecated type: " + annotated.getQualifiedName());
      }
   }
}
//end::index-processor[]