package com.x310.clarity.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import meteordevelopment.meteorclient.commands.Command;
import net.minecraft.class_2172;
import net.minecraft.class_2827;
import net.minecraft.class_634;

public class SafeDisconnect extends Command {
   public SafeDisconnect() {
      super("safedisconnect", "Disconnect by sending a keepalive packet with -1 value", new String[0]);
   }

   public void build(LiteralArgumentBuilder<class_2172> builder) {
      builder.executes((context) -> {
         class_634 handler = mc.method_1562();

         assert handler != null;

         handler.method_52787(new class_2827(-1L));
         return 1;
      });
   }
}
