package com.derivandi.internal.processor;

import com.derivandi.api.processor.DiagnosticContext;
import com.derivandi.api.processor.SimpleContext;

import java.time.Instant;

public record DiagnosticContextImpl(SimpleContext context,
                                    String processorName,
                                    int processingRound,
                                    Instant start,
                                    Instant end)
      implements DiagnosticContext
{
   @Override
   public SimpleContext getContext()
   {
      return context();
   }

   @Override
   public String getProcessorName()
   {
      return processorName();
   }

   @Override
   public int getProcessingRound()
   {
      return processingRound();
   }

   @Override
   public Instant getStart()
   {
      return start();
   }

   @Override
   public Instant getEnd()
   {
      return end();
   }
}
