package com.x310.clarity.modules;

import com.x310.clarity.Main;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.ChatUtils;
import meteordevelopment.orbit.EventHandler;

public class PacketLogger extends Module {
   private final SettingGroup sgGeneral;
   private final Setting<Boolean> incoming;
   private final Setting<Boolean> outgoing;

   public PacketLogger() {
      super(Main.CATEGORY, "Packet Logger", "Logs incoming and outgoing packets.");
      this.sgGeneral = this.settings.createGroup("General");
      this.incoming = this.sgGeneral.add(((BoolSetting.Builder)((BoolSetting.Builder)((BoolSetting.Builder)(new BoolSetting.Builder()).name("incoming")).description("Logs incoming packets.")).defaultValue(true)).build());
      this.outgoing = this.sgGeneral.add(((BoolSetting.Builder)((BoolSetting.Builder)((BoolSetting.Builder)(new BoolSetting.Builder()).name("outgoing")).description("Logs outgoing packets.")).defaultValue(true)).build());
   }

   @EventHandler
   private void onReceive(PacketEvent.Receive event) {
      if ((Boolean)this.incoming.get()) {
         ChatUtils.info("[Incoming] " + String.valueOf(event.packet), new Object[0]);
      }

   }

   @EventHandler
   private void onSend(PacketEvent.Send event) {
      if ((Boolean)this.outgoing.get()) {
         ChatUtils.info("[Outgoing] " + String.valueOf(event.packet), new Object[0]);
      }

   }
}
