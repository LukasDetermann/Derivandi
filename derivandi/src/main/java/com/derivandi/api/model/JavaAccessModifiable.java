package com.derivandi.api.model;

import static com.derivandi.api.model.JavaModifier.*;

public interface JavaAccessModifiable
      extends JavaModifiable
{
   default boolean isPublic()
   {
      return hasModifier(PUBLIC);
   }

   default boolean isPackagePrivate()
   {
      return hasModifier(PACKAGE_PRIVATE);
   }

   default boolean isProtected()
   {
      return hasModifier(PROTECTED);
   }

   default boolean isPrivate()
   {
      return hasModifier(PRIVATE);
   }
}
