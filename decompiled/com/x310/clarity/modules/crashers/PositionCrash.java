package com.x310.clarity.modules.crashers;

import com.x310.clarity.Main;
import java.util.Random;
import meteordevelopment.meteorclient.events.game.GameLeftEvent;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_2828;

public class PositionCrash extends Module {
   private final SettingGroup sg;
   private final Setting<Boolean> disableOnLeave;

   public PositionCrash() {
      super(Main.CRASH_GROUP, "Position Spam", "Spams PlayerMoveC2SPackets.");
      this.sg = this.settings.createGroup("Position Spam");
      this.disableOnLeave = this.sg.add(((BoolSetting.Builder)((BoolSetting.Builder)((BoolSetting.Builder)(new BoolSetting.Builder()).name("disable-on-leave")).description("Disables spam when you leave a server.")).defaultValue(true)).build());
   }

   @EventHandler
   private void onGameLeft(GameLeftEvent event) {
      if ((Boolean)this.disableOnLeave.get()) {
         this.toggle();
      }

   }

   @EventHandler
   private void onTick(TickEvent.Post event) {
      if (this.mc.field_1724 != null && this.mc.method_1562() != null) {
         Random random = new Random();
         double x = this.mc.field_1724.method_23317() + random.nextDouble();
         double y = (double)-10000.0F + random.nextDouble();
         double z = this.mc.field_1724.method_23321() + random.nextDouble();
         float yaw = this.mc.field_1724.method_36454();
         float pitch = this.mc.field_1724.method_36455();
         this.mc.method_1562().method_52787(new class_2828.class_2830(x, y, z, yaw, pitch, true, false));
      }
   }
}
