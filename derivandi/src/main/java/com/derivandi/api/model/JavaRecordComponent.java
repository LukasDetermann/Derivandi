package com.derivandi.api.model;

import com.derivandi.api.dsl.record_component.RecordComponentRenderable;

import java.util.Collection;

public interface JavaRecordComponent
      extends JavaAnnotationable,
              JavaNameable,
              JavaModuleEnclosed,
              RecordComponentRenderable
{
   /**
    * returns true if this can be cast to that.
    * This can be useful if you want to check if a type implements for example a
    * {@link Collection} {@snippet class = "com.derivandi.javadoc.GenericUsageTest" region = "GenericUsage.isSubtypeOf"}
    */
   boolean isSubtypeOf(JavaType type);

   /**
    * Equivalent to {@link #isSubtypeOf(JavaType)} except for primitives.
    * if one is a primitive and the other is not it tries to convert them
    */
   boolean isAssignableFrom(JavaType type);

   /**
    * returns the record this is a port of
    */
   JavaRecord getRecord();

   JavaType getType();

   JavaMethod getGetter();

   JavaOrigin getOrigin();
}
