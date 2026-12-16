package com.derivandi.api.model;

/// Relation between modules
public sealed interface JavaDirective
      permits JavaExports,
              JavaOpens,
              JavaProvides,
              JavaRequires,
              JavaUses
{
   JavaOrigin getOrigin();
}
