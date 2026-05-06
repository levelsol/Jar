package com.x310.clarity.modules;

import com.x310.clarity.Main;
import meteordevelopment.meteorclient.events.game.SendMessageEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_634;

public class ChatBypass extends Module {
   private final SettingGroup sgGeneral;
   private final Setting<Boolean> unicodeBypass;
   private final Setting<Boolean> meBypass;
   private final Setting<Boolean> skillBypass;

   public ChatBypass() {
      super(Main.CATEGORY, "Chat Bypass", "Bypass chat blocking plugins.");
      this.sgGeneral = this.settings.createGroup("Chat Bypass");
      this.unicodeBypass = this.sgGeneral.add(((BoolSetting.Builder)((BoolSetting.Builder)((BoolSetting.Builder)(new BoolSetting.Builder()).name("Unicode Bypass")).description("Replaces letters with Unicode lookalikes.")).defaultValue(false)).build());
      this.meBypass = this.sgGeneral.add(((BoolSetting.Builder)((BoolSetting.Builder)((BoolSetting.Builder)(new BoolSetting.Builder()).name("Me Bypass")).description("Adds /m:me before your message.")).defaultValue(false)).build());
      this.skillBypass = this.sgGeneral.add(((BoolSetting.Builder)((BoolSetting.Builder)((BoolSetting.Builder)(new BoolSetting.Builder()).name("Skill Bypass")).description("Adds /skill before your message which bypasses spam limit.")).defaultValue(false)).build());
   }

   @EventHandler
   public void onSendMessage(SendMessageEvent event) {
      String message = event.message;
      if ((Boolean)this.unicodeBypass.get() && !message.startsWith("/")) {
         message = this.replaceWithUnicode(message);
      }

      if ((Boolean)this.meBypass.get() && !message.startsWith("/")) {
         message = "/minecraft:me " + message;
      }

      if ((Boolean)this.skillBypass.get() && !message.startsWith("/")) {
         message = "/skill " + message;
      }

      event.message = message;
      if (!event.message.startsWith("/skill") && event.message.startsWith("/")) {
         class_634 handler = this.mc.method_1562();
         handler.method_45730(message.substring(1));
         event.cancel();
      }

   }

   private String replaceWithUnicode(String input) {
      return input.replace('a', 'а').replace('c', 'с').replace('e', 'е').replace('i', 'і').replace('j', 'ј').replace('o', 'о').replace('p', 'р').replace('s', 'ѕ').replace('x', 'х').replace('y', 'у').replace('A', 'А').replace('B', 'В').replace('C', 'С').replace('E', 'Е').replace('H', 'Н').replace('I', 'І').replace('K', 'Κ').replace('M', 'М').replace('N', 'Ν').replace('O', 'О').replace('P', 'Р').replace('S', 'Ѕ').replace('T', 'Т').replace('X', 'Х').replace('Y', 'Υ').replace('Z', 'Ζ');
   }
}
