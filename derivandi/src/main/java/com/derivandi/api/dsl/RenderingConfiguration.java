package com.derivandi.api.dsl;

import com.derivandi.internal.dsl.RenderingConfigurationBuilderImpl;

/// a [RenderingConfiguration] can be used to create [RenderingContext]s
///
/// @see RenderingContext#createRenderingContext(RenderingConfiguration)
public interface RenderingConfiguration
{
   /// Default [RenderingConfiguration]. As new features are added this will be updated.
   RenderingConfiguration DEFAULT_CONFIGURATION = renderingConfigurationBuilder().withIndentation(3).build();

   /// creates a new [RenderingConfiguration]
   static RenderingConfigurationBuilder renderingConfigurationBuilder()
   {
      return new RenderingConfigurationBuilderImpl();
   }

   /// creates a copy of the supplied [RenderingConfiguration]
   static RenderingConfigurationBuilder renderingConfigurationBuilder(RenderingConfiguration configuration)
   {
      return new RenderingConfigurationBuilderImpl(configuration);
   }

   /// @see RenderingContext#getLineIndentation()
   int getIndentation();

   boolean isAutoImportEnabled();
}