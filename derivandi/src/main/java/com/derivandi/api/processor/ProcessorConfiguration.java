package com.derivandi.api.processor;

import javax.lang.model.SourceVersion;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Function;

public interface ProcessorConfiguration
{
   Set<String> getSupportedOptions();

   Optional<Function<Map<String, String>, Object>> getOptionsMapper();

   SourceVersion getSourceVersion();

   ProcessingCallback<SimpleContext> getProcessingCallable();

   BiConsumer<SimpleContext, Throwable> getExceptionHandler();

   BiConsumer<SimpleContext, DiagnosticContext> getDiagnosticHandler();
}
