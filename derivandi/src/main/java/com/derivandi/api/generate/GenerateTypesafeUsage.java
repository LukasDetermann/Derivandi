package com.derivandi.api.generate;

import com.derivandi.api.model.JavaAnnotationUsage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/// A Typesafe [JavaAnnotationUsage] will be generated for listed Annotations.
@Retention(RetentionPolicy.SOURCE)
@Target(ElementType.TYPE)
public @interface GenerateTypesafeUsage
{
   /// Annotations a Typesafe [JavaAnnotationUsage] should be generated for
   /// @see GenerateTypesafeUsage
   Class<?>[] value();
}