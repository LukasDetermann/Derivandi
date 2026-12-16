package com.derivandi.api.model;

/// Relation between modules
sealed public interface JavaDirective
      permits JavaExports,
              JavaOpens,
              JavaProvides,
              JavaRequires,
              JavaUses
{
   JavaOrigin getOrigin();
}
