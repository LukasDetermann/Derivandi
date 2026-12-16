package com.derivandi.api.processor;

import com.derivandi.internal.processor.ContextImpl;
import com.derivandi.internal.processor.ProcessorBuilderImpl;
import com.derivandi.internal.processor.ProcessorConfigurationImpl;
import org.jetbrains.annotations.UnknownNullability;

import javax.annotation.processing.Completion;
import javax.annotation.processing.ProcessingEnvironment;
import javax.annotation.processing.Processor;
import javax.annotation.processing.RoundEnvironment;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.AnnotationMirror;
import javax.lang.model.element.Element;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.TypeElement;
import java.time.Instant;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;

public abstract class DerivandiProcessor
      implements Processor
{
   @UnknownNullability
   private ProcessorConfigurationImpl<Object> configuration;
   @UnknownNullability
   private ProcessingEnvironment processingEnv;

   private int processingRound = 0;

   private synchronized void ensureInitialized()
   {
      if (configuration == null || processingEnv == null)
      {
         throw new IllegalStateException("not initialised");
      }
   }

   @Override
   public final synchronized void init(ProcessingEnvironment processingEnv)
   {
      //noinspection
      ProcessorConfiguration processorConfiguration = buildProcessor(new ProcessorBuilderImpl());
      //noinspection unchecked
      configuration = (ProcessorConfigurationImpl<Object>) Objects.requireNonNull(processorConfiguration);
      this.processingEnv = processingEnv;
   }

   public abstract ProcessorConfiguration buildProcessor(ProcessorBuilder processorBuilder);

   @Override
   public final Set<String> getSupportedAnnotationTypes()
   {
      return Set.of("*");
   }

   @Override
   public final Set<String> getSupportedOptions()
   {
      ensureInitialized();
      return configuration.getSupportedOptions();
   }

   /**
    * Needs to be at least the version of the compiled code. otherwise the processor will be ignored
    */
   @Override
   public final SourceVersion getSupportedSourceVersion()
   {
      ensureInitialized();
      return configuration.getSourceVersion();
   }

   /**
    * Intercepts the process call and initializes the {@link SimpleContext}.
    */
   @Override
   public final boolean process(Set<? extends TypeElement> annotations, RoundEnvironment roundEnv)
   {
      ensureInitialized();
      Instant start = Instant.now();
      Context<?> context = new ContextImpl(processingEnv, roundEnv, processingRound, configuration.getOptionsMapper().orElse(null));
      try
      {
         configuration.getProcessingCallable().process(context);
      }
      //the compiler can crash when an uncaught exception is thrown. so they are handled here. the default handler Logs and raises an error
      catch (Exception t)
      {
         configuration.getExceptionHandler().accept(context, t);
      }
      finally
      {
         String processorName = getClass().isAnonymousClass() ? "anonymousProcessor" : getClass().getSimpleName();
         configuration.getDiagnosticHandler()
                      .accept(context, new DiagnosticContext(context, processorName, processingRound++, start, Instant.now()));
      }

      //claiming annotations is kinda useless
      return false;
   }

   @Override
   public final Iterable<? extends Completion> getCompletions(Element element,
                                                              AnnotationMirror annotation,
                                                              ExecutableElement member,
                                                              String userText)
   {
      return Collections.emptyList();
   }
}
