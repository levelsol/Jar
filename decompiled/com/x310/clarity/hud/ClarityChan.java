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

public class ClarityChan extends HudElement {
   private final class_2960 TEXTURE = class_2960.method_60655("clarity", "textures/clarity-chan.png");
   private final SettingGroup sgGeneral;
   private final Setting<Integer> size;
   public static final HudElementInfo<ClarityChan> INFO;

   public ClarityChan() {
      super(INFO);
      this.sgGeneral = this.settings.getDefaultGroup();
      this.size = this.sgGeneral.add(((IntSetting.Builder)((IntSetting.Builder)((IntSetting.Builder)(new IntSetting.Builder()).name("Size")).description("size in ohio \ud83d\udc80\ud83d\udc80\ud83d\udc80")).defaultValue(100)).min(1).max(800).sliderMax(800).build());
   }

   public void render(HudRenderer renderer) {
      this.setSize(renderer.textWidth("Test"), (double)60.0F);
      renderer.texture(this.TEXTURE, (double)this.x, (double)this.y, (double)(Integer)this.size.get() * (double)1.5F, (double)(Integer)this.size.get(), Color.WHITE);
   }

   static {
      INFO = new HudElementInfo(Main.HUD_GROUP, "ClarityChan", "Renders clarity-chan", ClarityChan::new);
   }
}
