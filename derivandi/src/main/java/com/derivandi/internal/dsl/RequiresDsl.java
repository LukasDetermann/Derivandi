package com.derivandi.internal.dsl;


import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.dsl.module.ModuleRenderable;
import com.derivandi.api.dsl.requires.RequiresModifierStep;
import com.derivandi.api.dsl.requires.RequiresRenderable;

import static com.derivandi.internal.dsl.DslSupport.setType;
import static com.derivandi.internal.dsl.DslSupport.setTypeRenderer;

public class RequiresDsl
      implements RequiresModifierStep,
                 RequiresRenderable
{
   private boolean isStatic;
   private boolean isTransitive;
   private Renderable dependency;

   public RequiresDsl() {}

   private RequiresDsl(RequiresDsl other)
   {
      this.isStatic = other.isStatic;
      this.isTransitive = other.isTransitive;
      this.dependency = other.dependency;
   }

   @Override
   public RequiresModifierStep transitive()
   {
      return setType(new RequiresDsl(this), "transitive", (requiresDsl, s) -> requiresDsl.isTransitive = true);
   }

   @Override
   public RequiresModifierStep static_()
   {
      return setType(new RequiresDsl(this), "static", (requiresDsl, s) -> requiresDsl.isStatic = true);
   }

   @Override
   public RequiresRenderable dependency(String dependency)
   {
      return setType(new RequiresDsl(this), dependency, (requiresDsl, s) -> requiresDsl.dependency = renderingContext -> s);
   }

   @Override
   public RequiresRenderable dependency(ModuleRenderable dependency)
   {
      return setTypeRenderer(new RequiresDsl(this),
                             dependency,
                             (renderingContext, renderable) -> renderable.renderQualifiedName(renderingContext),
                             (requiresDsl, s) -> requiresDsl.dependency = s);
   }

   @Override
   public String renderDeclaration(RenderingContext renderingContext)
   {
      StringBuilder sb = new StringBuilder();
      sb.append("requires ");
      if (isTransitive)
      {
         sb.append("transitive ");
      }
      if (isStatic)
      {
         sb.append("static ");
      }
      sb.append(dependency.render(renderingContext));
      sb.append(';');

      return sb.toString();
   }
}
