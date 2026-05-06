package com.x310.clarity.hud;

import com.x310.clarity.Main;
import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.mixin.MinecraftClientAccessor;
import meteordevelopment.meteorclient.settings.ColorSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.hud.HudElement;
import meteordevelopment.meteorclient.systems.hud.HudElementInfo;
import meteordevelopment.meteorclient.systems.hud.HudRenderer;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.meteorclient.utils.world.TickRate;
import net.minecraft.class_640;

public class Watermark extends HudElement {
   private final SettingGroup sgGeneral;
   public static final HudElementInfo<Watermark> INFO;
   private final Setting<SettingColor> lineColor;
   private final Setting<SettingColor> textColor;

   private static int ping() {
      if (MeteorClient.mc.method_1562() != null && MeteorClient.mc.field_1724 != null) {
         class_640 playerListEntry = MeteorClient.mc.method_1562().method_2871(MeteorClient.mc.field_1724.method_5667());
         return playerListEntry != null ? playerListEntry.method_2959() : 0;
      } else {
         return 0;
      }
   }

   public Watermark() {
      super(INFO);
      this.sgGeneral = this.settings.createGroup("General");
      this.lineColor = this.sgGeneral.add(((ColorSetting.Builder)((ColorSetting.Builder)(new ColorSetting.Builder()).name("line color")).description("color wow")).defaultValue(new SettingColor()).build());
      this.textColor = this.sgGeneral.add(((ColorSetting.Builder)((ColorSetting.Builder)(new ColorSetting.Builder()).name("text color")).description("color wow")).defaultValue(new SettingColor()).build());
   }

   public void render(HudRenderer renderer) {
      int fps = MinecraftClientAccessor.getFps();
      int tps = (int)TickRate.INSTANCE.getTickRate();
      int ping = ping();
      String text = String.format("clarity.gay | 0.3.3 / %d FPS / %d TPS / %d ms", fps, tps, ping);
      int textWidth = (int)renderer.textWidth(text, true);
      int textHeight = (int)renderer.textHeight(true);
      int paddingX = 6;
      int paddingY = 3;
      int underlineHeight = 2;
      Color lcolor = (Color)this.lineColor.get();
      Color tcolor = (Color)this.textColor.get();
      int outerWidth = textWidth + paddingX * 2;
      int outerHeight = textHeight + paddingY * 2;
      this.setSize((double)outerWidth, (double)outerHeight);
      renderer.quad((double)this.x, (double)this.y, (double)outerWidth, (double)outerHeight, new Color(0, 0, 0, 255));
      renderer.quad((double)this.x, (double)(this.y - underlineHeight), (double)outerWidth, (double)underlineHeight, lcolor);
      renderer.text(text, (double)(this.x + paddingX), (double)(this.y + paddingY), tcolor, true);
      renderer.text("clarity.gay", (double)(this.x + paddingX), (double)(this.y + paddingY), tcolor, true);
   }

   static {
      INFO = new HudElementInfo(Main.HUD_GROUP, "Watermark", "Watermark", Watermark::new);
   }
}
