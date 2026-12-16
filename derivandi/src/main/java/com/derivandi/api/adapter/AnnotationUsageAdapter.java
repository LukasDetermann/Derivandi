package com.derivandi.api.adapter;

import com.derivandi.api.model.JavaAnnotationUsage;
import com.derivandi.internal.annotationvalue.AnnotationUsageImpl;

import javax.lang.model.element.AnnotationMirror;

public class AnnotationUsageAdapter
{
   private final JavaAnnotationUsage annotationUsage;

   AnnotationUsageAdapter(JavaAnnotationUsage annotationUsage)
   {
      this.annotationUsage = annotationUsage;
   }

   public AnnotationMirror toAnnotationMirror()
   {
      return ((AnnotationUsageImpl) annotationUsage).getAnnotationMirror();
   }
}