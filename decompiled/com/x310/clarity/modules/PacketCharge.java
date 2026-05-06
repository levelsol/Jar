package com.x310.clarity.modules;

import com.x310.clarity.Main;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_2828;

public class PacketCharge extends Module {
   public PacketCharge() {
      super(Main.CATEGORY, "Packet Charge", "Charges your packets as long as you're not moving");
   }

   @EventHandler(
      priority = 201
   )
   public static void onSendPacket(PacketEvent.Send event) {
      if (event.packet instanceof class_2828.class_5911 || event.packet instanceof class_2828.class_2829) {
         event.cancel();
      }

   }
}
