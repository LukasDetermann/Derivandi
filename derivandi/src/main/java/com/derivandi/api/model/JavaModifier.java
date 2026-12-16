package com.derivandi.api.model;


import com.derivandi.api.dsl.RenderingContext;

public enum JavaModifier
{
   PUBLIC("public"),
   PROTECTED("protected"),
   PRIVATE("private"),
   ABSTRACT("abstract"),
   PACKAGE_PRIVATE(""),
   DEFAULT("default"),
   STATIC("static"),
   SEALED("sealed"),
   NON_SEALED("non-sealed"),
   FINAL("final"),
   TRANSIENT("transient"),
   VOLATILE("volatile"),
   SYNCHRONIZED("synchronized"),
   NATIVE("native"),
   STRICTFP("strictfp");

   private final String rendered;

   JavaModifier(String rendered)
   {
      this.rendered = rendered;
   }

   public String render(RenderingContext renderingContext)
   {
      return rendered;
   }
}
