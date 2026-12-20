package com.derivandi.internal.dsl;

import org.jetbrains.annotations.Nullable;

public record QualifiedName(@Nullable String packageName,
                            String typeName)
{
   String qualifiedName()
   {
      return packageName == null ? typeName : packageName + '.' + typeName;
   }

   String simpleName()
   {
      int dotIndex = typeName.indexOf('.');
      return dotIndex == -1 ? typeName : typeName.substring(0, dotIndex);
   }


   String importableName()
   {
      int dotIndex = typeName.indexOf('.');
      if (dotIndex == -1)
      {
         return qualifiedName();
      }
      String outerTypeName = typeName.substring(0, dotIndex);
      return packageName == null ? outerTypeName : packageName + '.' + outerTypeName;
   }
}