package me.octo.client.events.impl.base;

import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

public enum EventPriority {
   HIGHEST,
   HIGH,
   NORMAL,
   LOW,
   LOWEST;
   private static EnumEntries<EventPriority> $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());


   @NotNull
   public static EnumEntries<EventPriority> getEntries() {
      return $ENTRIES;
   }
}
