package com.derivandi.internal.test;

import com.derivandi.api.test.JavaClassFile;
import com.derivandi.api.test.JavaSourceFile;
import com.derivandi.api.test.OtherFile;

import java.util.function.Supplier;

class JavaFileImpl
{
   private final String name;
   private final Supplier<String> content;
   private final Supplier<byte[]> bytes;

   JavaFileImpl(String name, Supplier<String> content, Supplier<byte[]> bytes)
   {
      this.name = name;
      this.content = content;
      this.bytes = bytes;
   }

   public String getName()
   {
      return name;
   }

   public String getContent()
   {
      return content.get();
   }

   public byte[] getBytes()
   {
      return bytes.get();
   }

   static class Source
         extends JavaFileImpl
         implements JavaSourceFile
   {
      Source(String name, Supplier<String> content, Supplier<byte[]> bytes)
      {
         super(name, content, bytes);
      }
   }

   static class Class
         extends JavaFileImpl
         implements JavaClassFile
   {
      Class(String name, Supplier<String> content, Supplier<byte[]> bytes)
      {
         super(name, content, bytes);
      }
   }

   static class Other
         extends JavaFileImpl
         implements OtherFile
   {
      Other(String name, Supplier<String> content, Supplier<byte[]> bytes)
      {
         super(name, content, bytes);
      }
   }
}
