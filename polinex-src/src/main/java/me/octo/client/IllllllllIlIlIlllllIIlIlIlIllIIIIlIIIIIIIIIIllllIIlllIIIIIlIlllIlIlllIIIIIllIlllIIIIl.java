package me.octo.client;

import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public final class IllllllllIlIlIlllllIIlIlIlIllIIIIlIIIIIIIIIIllllIIlllIIIIIlIlllIlIlllIIIIIllIlllIIIIl {
   @NotNull
   public static IllllllllIlIlIlllllIIlIlIlIllIIIIlIIIIIIIIIIllllIIlllIIIIIlIlllIlIlllIIIIIllIlllIIIIl IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   @NotNull
   private static Map<String, String> lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   @NotNull
   private static List<String> IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;

   private IllllllllIlIlIlllllIIlIlIlIllIIIIlIIIIIIIIIIllllIIlllIIIIIlIlllIlIlllIIIIIllIlllIIIIl() {
   }

   @NotNull
   public final Map<String, String> a() {
      return lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   }

   @NotNull
   public final List<String> b() {
      return IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   }

   static {
      IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new IllllllllIlIlIlllllIIlIlIlIllIIIIlIIIIIIIIIIllllIIlllIIIIIlIlllIlIlllIIIIIllIlllIIIIl();
      Map<String, String> messages = new java.util.LinkedHashMap<>();
      List<String> names = new java.util.ArrayList<>();
      try {
         java.io.InputStream input = me.octo.client.utils.lIlIlIlIIIlIIIIIllIlIIIIllllIIIlllIIlllIllIlllllIIIllIIlllIllIlIlllIllIlIIlIIllllIlll.a("misc/sea_creatures.json");
         com.google.gson.Gson gson = new com.google.gson.Gson();
         kotlin.jvm.internal.Intrinsics.checkNotNull(input);
         com.google.gson.JsonObject root = gson.fromJson(
            new java.io.InputStreamReader(input, kotlin.text.Charsets.UTF_8), com.google.gson.JsonObject.class
         );
         input.close();
         for (Map.Entry<String, com.google.gson.JsonElement> region : root.entrySet()) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(region);
            com.google.gson.JsonObject group = region.getValue().getAsJsonObject();
            com.google.gson.JsonObject creatures = group.getAsJsonObject("sea_creatures");
            for (Map.Entry<String, com.google.gson.JsonElement> entry : creatures.entrySet()) {
               kotlin.jvm.internal.Intrinsics.checkNotNull(entry);
               String name = entry.getKey();
               com.google.gson.JsonObject creature = entry.getValue().getAsJsonObject();
               kotlin.jvm.internal.Intrinsics.checkNotNull(name);
               names.add(name);
               com.google.gson.JsonElement primary = creature.get("chat_message");
               String text = primary == null ? null : primary.getAsString();
               String message = text == null ? null : me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(text);
               if (message != null && message.length() != 0) {
                  messages.put(message, name);
               }
               if (creature.has("alternate_messages")) {
                  com.google.gson.JsonArray alternatives = creature.getAsJsonArray("alternate_messages");
                  kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(alternatives, "getAsJsonArray(...)");
                  for (com.google.gson.JsonElement alternate : alternatives) {
                     me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll cleaner = me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
                     String raw = alternate.getAsString();
                     kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(raw, "getAsString(...)");
                     String cleaned = cleaner.a(raw);
                     if (cleaned.length() > 0) {
                        messages.put(cleaned, name);
                     }
                  }
               }
            }
         }
      } catch (Exception failure) {
         failure.printStackTrace();
      }
      lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = messages;
      IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = names;
   }

   private static Exception a(Exception var0) {
      return var0;
   }
}
