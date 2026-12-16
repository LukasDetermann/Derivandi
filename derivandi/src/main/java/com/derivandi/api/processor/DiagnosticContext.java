package com.derivandi.api.processor;

import java.time.Instant;

public interface DiagnosticContext
{
   SimpleContext getContext();

   String getProcessorName();

   int getProcessingRound();

   Instant getStart();

   Instant getEnd();
}
