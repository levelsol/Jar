package com.x310.clarity.hud;

import com.x310.clarity.Main;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.hud.HudElement;
import meteordevelopment.meteorclient.systems.hud.HudElementInfo;
import meteordevelopment.meteorclient.systems.hud.HudRenderer;
import meteordevelopment.meteorclient.utils.render.color.Color;
import net.minecraft.class_2960;

public class Logo extends HudElement {
   private final class_2960 TEXTURE = class_2960.method_60655("clarity", "textures/icon.png");
   private final SettingGroup sgGeneral;
   private final Setting<Integer> size;
   public static final HudElementInfo<Logo> INFO;

   public Logo() {
      super(INFO);
      this.sgGeneral = this.settings.getDefaultGroup();
      this.size = this.sgGeneral.add(((IntSetting.Builder)((IntSetting.Builder)((IntSetting.Builder)(new IntSetting.Builder()).name("Size")).description("size in ohio \ud83d\udc80\ud83d\udc80\ud83d\udc80")).defaultValue(100)).min(1).max(256).sliderMax(256).build());
   }

   public void render(HudRenderer renderer) {
      this.setSize(renderer.textWidth("Test"), (double)60.0F);
      renderer.texture(this.TEXTURE, (double)this.x, (double)this.y, (double)(Integer)this.size.get(), (double)(Integer)this.size.get(), Color.WHITE);
      renderer.text("clarity.gay", (double)this.x + (double)(Integer)this.size.get() / (double)2.0F - renderer.textWidth("clarity.gay") / (double)2.0F, (double)(this.y + (Integer)this.size.get()), Color.WHITE, true);
   }

   static {
      INFO = new HudElementInfo(Main.HUD_GROUP, "Logo", "Renders the Clarity logo", Logo::new);
   }
}
