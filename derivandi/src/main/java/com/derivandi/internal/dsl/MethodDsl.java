package com.derivandi.internal.dsl;


import com.derivandi.api.dsl.JavaDsl;
import com.derivandi.api.dsl.RenderingContext;
import com.derivandi.api.dsl.ThrownTypeRenderable;
import com.derivandi.api.dsl.TypeRenderable;
import com.derivandi.api.dsl.annotation.AnnotationRenderable;
import com.derivandi.api.dsl.annotation_usage.AnnotationUsageRenderable;
import com.derivandi.api.dsl.class_.ClassRenderable;
import com.derivandi.api.dsl.enum_.EnumRenderable;
import com.derivandi.api.dsl.generic.GenericRenderable;
import com.derivandi.api.dsl.interface_.InterfaceRenderable;
import com.derivandi.api.dsl.method.*;
import com.derivandi.api.dsl.parameter.ParameterRenderable;
import com.derivandi.api.dsl.receiver.ReceiverRenderable;
import com.derivandi.api.dsl.record.RecordRenderable;
import com.derivandi.api.dsl.result.ResultRenderable;
import com.derivandi.api.model.JavaModifier;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

import static com.derivandi.internal.dsl.DslSupport.*;

public class MethodDsl
      implements MethodJavaDocStep,
                 MethodNameStep,
                 MethodReceiverStep
{
   private Renderable javadoc;
   private final List<Renderable> annotations = new ArrayList<>();
   private final List<Renderable> modifiers = new ArrayList<>();
   private final List<Renderable> generics = new ArrayList<>();
   private Renderable result;
   private String name;
   private Renderable receiver;
   private final List<Renderable> parameters = new ArrayList<>();
   private final List<Renderable> exceptions = new ArrayList<>();
   private boolean isNative = false;
   private boolean isAbstract = false;
   private boolean isDefault = false;
   private boolean isPrivate = false;
   private boolean isStatic = false;
   private Renderable body;

   public MethodDsl() {}

   private MethodDsl(MethodDsl other)
   {
      this.javadoc = other.javadoc;
      this.annotations.addAll(other.annotations);
      this.modifiers.addAll(other.modifiers);
      this.generics.addAll(other.generics);
      this.result = other.result;
      this.name = other.name;
      this.receiver = other.receiver;
      this.parameters.addAll(other.parameters);
      this.exceptions.addAll(other.exceptions);
      this.isNative = other.isNative;
      this.isAbstract = other.isAbstract;
      this.isDefault = other.isDefault;
      this.isPrivate = other.isPrivate;
      this.isStatic = other.isStatic;
      this.body = other.body;
   }

   @Override
   public MethodAnnotateStep javadoc(String javadoc)
   {
      return setTypeRenderer(new MethodDsl(this), javadoc, DslSupport::indent, (methodDsl, function) -> methodDsl.javadoc = function);
   }

   @Override
   public MethodReceiverStep name(String name)
   {
      return setType(new MethodDsl(this), name, (methodDsl, s) -> methodDsl.name = s);
   }

   @Override
   public MethodParameterStep receiver(String receiver)
   {
      return setType(new MethodDsl(this), receiver, (methodDsl, string) -> methodDsl.receiver = renderingContext -> string);
   }

   @Override
   public MethodParameterStep receiver(ReceiverRenderable receiver)
   {
      return setTypeRenderer(new MethodDsl(this),
                             receiver,
                             (renderingContext, renderable) -> renderable.renderDeclaration(renderingContext),
                             (methodDsl, receiverRenderable) -> methodDsl.receiver = receiverRenderable);
   }

   @Override
   public MethodParameterStep parameter(String... parameter)
   {
      return addArray2(new MethodDsl(this), parameter, (methodDsl, string) -> methodDsl.parameters.add(renderingContext -> string));
   }

   @Override
   public MethodParameterStep parameter(List<? extends ParameterRenderable> parameter)
   {
      return addArrayRenderer(new MethodDsl(this),
                              parameter,
                              (renderingContext, renderable) -> renderable.renderDeclaration(renderingContext),
                              methodDsl -> methodDsl.parameters::add);
   }

   @Override
   public MethodThrowsStep throws_(String... exception)
   {
      return addArray2(new MethodDsl(this),
                       exception,
                       (methodDsl, string) -> methodDsl.exceptions.add(context -> context.renderName(string)));
   }

   @Override
   public MethodThrowsStep throws_(ThrownTypeRenderable... exception)
   {
      return addArrayRenderer(new MethodDsl(this),
                              exception,
                              (renderingContext, thrownTypeRenderable) -> thrownTypeRenderable.renderName(renderingContext),
                              methodDsl -> methodDsl.exceptions::add);
   }

   @Override
   public MethodThrowsStep throws_(List<? extends ThrownTypeRenderable> exception)
   {
      return addArrayRenderer(new MethodDsl(this),
                              exception,
                              (renderingContext, thrownTypeRenderable) -> thrownTypeRenderable.renderName(renderingContext),
                              methodDsl -> methodDsl.exceptions::add);
   }

   @Override
   public MethodRenderable body(String body)
   {
      return setType(new MethodDsl(this), body, (methodDsl, s) -> methodDsl.body = context -> indent(context, s));
   }

   @Override
   public MethodAnnotateStep annotate(String... annotation)
   {
      return addArrayRenderer(new MethodDsl(this),
                              annotation,
                              (context, string) -> indent(context, '@' + context.renderName(string)),
                              methodDsl -> methodDsl.annotations::add);
   }

   @Override
   public MethodAnnotateStep annotate(List<? extends AnnotationUsageRenderable> annotation)
   {
      return addArrayRenderer(new MethodDsl(this),
                              annotation,
                              (renderingContext, renderable) -> renderable.renderDeclaration(renderingContext),
                              methodDsl -> methodDsl.annotations::add);
   }

   @Override
   public MethodModifierStep modifier(String... modifiers)
   {
      return addArrayRenderer(new MethodDsl(this), modifiers, methodDsl -> {
         methodDsl.isAbstract = methodDsl.isAbstract || Arrays.stream(modifiers).anyMatch(s -> s.contains("abstract"));
         methodDsl.isDefault = methodDsl.isDefault || Arrays.stream(modifiers).anyMatch(s -> s.contains("default"));
         methodDsl.isNative = methodDsl.isNative || Arrays.stream(modifiers).anyMatch(s -> s.contains("native"));
         methodDsl.isPrivate = methodDsl.isPrivate || Arrays.stream(modifiers).anyMatch(s -> s.contains("private"));
         methodDsl.isStatic = methodDsl.isStatic || Arrays.stream(modifiers).anyMatch(s -> s.contains("static"));
         return methodDsl.modifiers::add;
      });
   }

   @Override
   public MethodModifierStep modifier(Set<JavaModifier> modifiers)
   {
      return addArray2(new MethodDsl(this),
                       modifiers,
                       (methodDsl, modifier) -> {
                          methodDsl.modifiers.add(modifier::render);
                          methodDsl.isAbstract = methodDsl.isAbstract || modifiers.contains(JavaModifier.ABSTRACT);
                          methodDsl.isDefault = methodDsl.isDefault || modifiers.contains(JavaModifier.DEFAULT);
                          methodDsl.isNative = methodDsl.isNative || modifiers.contains(JavaModifier.NATIVE);
                          methodDsl.isPrivate = methodDsl.isPrivate || modifiers.contains(JavaModifier.PRIVATE);
                          methodDsl.isStatic = methodDsl.isStatic || modifiers.contains(JavaModifier.STATIC);
                       });
   }

   @Override
   public MethodModifierStep abstract_()
   {
      return setType(new MethodDsl(this),
                     JavaModifier.ABSTRACT,
                     (methodDsl, modifier) -> {
                        methodDsl.modifiers.add(modifier::render);
                        methodDsl.isAbstract = true;
                     });
   }

   @Override
   public MethodModifierStep public_()
   {
      return setType(new MethodDsl(this),
                     JavaModifier.PUBLIC,
                     (methodDsl, modifier) -> methodDsl.modifiers.add(modifier::render));
   }

   @Override
   public MethodModifierStep protected_()
   {
      return setType(new MethodDsl(this),
                     JavaModifier.PROTECTED,
                     (methodDsl, modifier) -> methodDsl.modifiers.add(modifier::render));
   }

   @Override
   public MethodModifierStep private_()
   {
      return setType(new MethodDsl(this),
                     JavaModifier.PRIVATE,
                     (methodDsl, modifier) -> {
                        methodDsl.isPrivate = true;
                        methodDsl.modifiers.add(modifier::render);
                     });
   }

   @Override
   public MethodModifierStep default_()
   {
      return setType(new MethodDsl(this),
                     JavaModifier.DEFAULT,
                     (methodDsl, modifier) -> {
                        methodDsl.isDefault = true;
                         methodDsl.modifiers.add(modifier::render);
                     });
   }

   @Override
   public MethodModifierStep final_()
   {
      return setType(new MethodDsl(this),
                     JavaModifier.FINAL,
                     (methodDsl, modifier) -> methodDsl.modifiers.add(modifier::render));
   }

   @Override
   public MethodModifierStep native_()
   {
      return setType(new MethodDsl(this),
                     JavaModifier.NATIVE,
                     (methodDsl, modifier) -> {
                        methodDsl.isNative = true;
                        methodDsl.modifiers.add(modifier::render);
                     });
   }

   @Override
   public MethodModifierStep static_()
   {
      return setType(new MethodDsl(this),
                     JavaModifier.STATIC,
                     (methodDsl, modifier) -> {
                        methodDsl.isStatic = true;
                        methodDsl.modifiers.add(modifier::render);
                     });
   }

   @Override
   public MethodModifierStep strictfp_()
   {
      return setType(new MethodDsl(this),
                     JavaModifier.STRICTFP,
                     (methodDsl, modifier) -> methodDsl.modifiers.add(modifier::render));
   }

   @Override
   public MethodGenericStep genericDeclaration(String... genericDeclarations)
   {
      return addArray2(new MethodDsl(this), genericDeclarations, (methodDsl, string) -> methodDsl.generics.add(renderingContext -> string));
   }

   @Override
   public MethodGenericStep genericDeclaration(List<? extends GenericRenderable> genericDeclarations)
   {
      return addArrayRenderer(new MethodDsl(this),
                              genericDeclarations,
                              (renderingContext, genericRenderable) -> genericRenderable.renderDeclaration(renderingContext),
                              methodDsl -> methodDsl.generics::add);
   }

   @Override
   public MethodNameStep result(String result)
   {
      return setType(new MethodDsl(this), result, (methodDsl, string) -> methodDsl.result = renderingContext -> result);
   }

   @Override
   public MethodNameStep result(ResultRenderable result)
   {
      return setTypeRenderer(new MethodDsl(this),
                             result,
                             (renderingContext, renderable) -> renderable.renderDeclaration(renderingContext),
                             (methodDsl, resultRenderable) -> methodDsl.result = resultRenderable);
   }

   @Override
   public MethodNameStep resultType(String resultType)
   {
      return setType(new MethodDsl(this),
                     resultType,
                     (methodDsl, string) -> methodDsl.result = JavaDsl.result().type(string)::renderDeclaration);
   }

   @Override
   public MethodNameStep resultType(TypeRenderable resultType)
   {
      return setType(new MethodDsl(this),
                     resultType,
                     (methodDsl, typeNameRenderable) -> methodDsl.result = JavaDsl.result().type(typeNameRenderable)::renderDeclaration);
   }

   @Override
   public MethodNameStep surroundingResultType()
   {
      return setType(new MethodDsl(this),
                     (Renderable) renderingContext -> renderingContext
                           .getSurrounding()
                           .stream()
                           .filter(TypeRenderable.class::isInstance)
                           .map(TypeRenderable.class::cast)
                           .map(typeRenderable -> typeRenderable.renderType(renderingContext))
                           .findFirst()
                           .orElseThrow(() -> new IllegalStateException("Result needs to be contained in a TypeRenderable")),
                     (resultDsl, renderable) -> resultDsl.result = renderable);
   }

   @Override
   public String renderDeclaration(RenderingContext renderingContext)
   {
      return renderingContext.withSurrounding(this, context ->
      {
         StringBuilder sb = new StringBuilder();
         if (javadoc != null)
         {
            sb.append(javadoc.render(context));
            sb.append("\n");
         }

         renderElement(sb, annotations, context, "\n", new Padding(null, context.getLineIndentation(), null, "\n"));
         sb.append(context.getLineIndentation());
         renderElement(sb, modifiers, " ", context, " ");
         renderElement(sb, "<", generics, "> ", context, ", ");

         sb.append(result.render(context))
           .append(' ')
           .append(name)
           .append('(');

         if (receiver != null)
         {
            sb.append(receiver.render(context));
            if (!parameters.isEmpty())
            {
               sb.append(", ");
            }
         }

         renderElement(sb, parameters, context, ", ");
         sb.append(')');

         renderElement(sb, " throws ", exceptions, context, ", ");

         return switch (renderingContext.getSurrounding().peekFirst()) {
            case AnnotationRenderable ignored -> sb.toString();
            case ClassRenderable ignored -> {
               if (isAbstract || isNative) {
                  yield sb.append(';').toString();
               }
               yield renderDefaultMethodBody(context, sb);
            }
            case RecordRenderable ignored -> {
               if (isNative) {
                  yield sb.append(';').toString();
               }
               yield renderDefaultMethodBody(context, sb);
            }
            case InterfaceRenderable ignored -> {
               if (isDefault || isPrivate || isStatic) {
                  yield renderDefaultMethodBody(renderingContext, sb);
               }
               yield sb.append(';').toString();
            }
            case EnumRenderable ignored -> {
               if (isAbstract || isNative) {
                  yield sb.append(';').toString();
               }
               yield renderDefaultMethodBody(context, sb);
            }
            case null, default -> renderDefaultMethodBody(context, sb);
         };
      });
   }

   private String renderDefaultMethodBody(RenderingContext context, StringBuilder sb) {
      sb.append(" {");
      if (body != null)
      {
         context.withIndentation(indented -> sb.append('\n')
                 .append(body.render(indented))
                 .append('\n'));
      }
      if (body != null) {
         sb.append(context.getLineIndentation());
      }
      sb.append("}");
      return sb.toString();
   }

   @Override
   public String renderName(RenderingContext renderingContext)
   {
      return name;
   }
}
