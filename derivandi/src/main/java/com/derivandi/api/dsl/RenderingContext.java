package com.derivandi.api.dsl;

import com.derivandi.api.dsl.import_.ImportRenderable;
import com.derivandi.internal.dsl.RenderingContextImpl;
import org.jetbrains.annotations.Nullable;

import java.util.Deque;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

import static com.derivandi.api.dsl.RenderingConfiguration.DEFAULT_CONFIGURATION;

/// Mutable Context that contains all information needed for rendering.
/// Each call to any `#render()` method should get a new instance of this context
///
/// @see #createRenderingContext()
public interface RenderingContext
{
   /// creates a [RenderingContext] with [RenderingConfiguration#DEFAULT_CONFIGURATION]
   static RenderingContext createRenderingContext()
   {
      return createRenderingContext(DEFAULT_CONFIGURATION);
   }

   /// creates a [RenderingContext] using the [RenderingConfiguration]
   static RenderingContext createRenderingContext(RenderingConfiguration configuration)
   {
      return new RenderingContextImpl(configuration);
   }

   /// Returns the objects surrounding the one being currently rendered
   Deque<Object> getSurrounding();

   <T> T withSurrounding(Object surrounding, Function<RenderingContext, T> withSurrounding);

   /// [#getLineIndentation()] = " ".repeat(indentationLevel * [RenderingConfiguration#getIndentation()])
   ///
   /// @see RenderingConfiguration#getIndentation()
   String getLineIndentation();

   void withIndentation(Consumer<RenderingContext> withIndented);

   List<ImportRenderable> getImports();

   /// Renders a type name supplied by the caller.
   /// String parameters are not validated. The compiler validates the generated source code.
   ///
   /// @see RenderingConfigurationBuilder#withoutAutomaticImports()
   /// @see #getImports()
   /// @see #renderName(String)
   String renderName(@Nullable String packageName, String typeName);

   /// Renders a qualified type name supplied by the caller.
   /// The string parameter is not validated. The compiler validates the generated source code.
   ///
   /// @see RenderingConfigurationBuilder#withoutAutomaticImports()
   /// @see #getImports()
   /// @see #renderName(String, String)
   String renderName(String qualifiedName);

   /// Sets the current package name. For types of this package no imports will be rendered.
   /// A `null` package name indicates that the current type is in the unnamed package.
   void setCurrentPackageName(@Nullable String currentPackageName);

   /// Registers a type name declared in the current compilation unit for automatic import resolution.
   /// The string parameter is not validated. The compiler validates the generated source code.
   void setCurrentTypeName(@Nullable String currentTypeName);
}