package com.x310.clarity.hud;

import com.x310.clarity.Main;
import java.util.List;
import java.util.Objects;
import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.hud.Hud;
import meteordevelopment.meteorclient.systems.hud.HudElement;
import meteordevelopment.meteorclient.systems.hud.HudElementInfo;
import meteordevelopment.meteorclient.systems.hud.HudRenderer;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.meteorclient.utils.render.color.Color;
import net.minecraft.class_640;

public class Arraylist extends HudElement {
   private final SettingGroup sgScale;
   private final SettingGroup sgColor;
   private final SettingGroup sgGeneral;
   private final Setting<Boolean> outlines;
   SettingGroup var10001;
   Setting<Boolean> var10003;
   DoubleSetting.Builder var5;
   private final Setting<Double> scale;
   private final Setting<Boolean> customScale;
   public static final HudElementInfo<Arraylist> INFO;

   private static int ping() {
      if (MeteorClient.mc.method_1562() != null && MeteorClient.mc.field_1724 != null) {
         class_640 playerListEntry = MeteorClient.mc.method_1562().method_2871(MeteorClient.mc.field_1724.method_5667());
         return playerListEntry != null ? playerListEntry.method_2959() : 0;
      } else {
         return 0;
      }
   }

   public Arraylist() {
      super(INFO);
      this.sgScale = this.settings.createGroup("Scale");
      this.sgColor = this.settings.createGroup("Color");
      this.sgGeneral = this.settings.getDefaultGroup();
      this.outlines = this.sgGeneral.add(((BoolSetting.Builder)((BoolSetting.Builder)((BoolSetting.Builder)(new BoolSetting.Builder()).name("outlines")).description("Yes/no render outlines")).defaultValue(false)).build());
      this.var10001 = this.sgGeneral;
      this.var10003 = this.outlines;
      this.var5 = (DoubleSetting.Builder)((DoubleSetting.Builder)(new DoubleSetting.Builder()).name("scale")).description("Custom scale.");
      SettingGroup var10001x = this.var10001;
      DoubleSetting.Builder var10002 = this.var5;
      Setting var10003x = this.var10003;
      Objects.requireNonNull(var10003x);
      this.scale = var10001x.add(((DoubleSetting.Builder)var10002.visible(var10003x::get)).defaultValue((double)1.0F).min((double)0.5F).sliderRange((double)0.5F, (double)3.0F).build());
      this.customScale = this.sgScale.add(((BoolSetting.Builder)((BoolSetting.Builder)((BoolSetting.Builder)(new BoolSetting.Builder()).name("custom-scale")).description("scale shit ts ts pmo icl")).defaultValue(false)).build());
   }

   private double getScale() {
      return (Boolean)this.customScale.get() ? (Double)this.scale.get() : Hud.get().getTextScale();
   }

   public void render(HudRenderer renderer) {
      int paddingX = 6;
      int paddingY = 3;
      List<Module> activeModules = Modules.get().getActive();
      activeModules.sort((module1, module2) -> Integer.compare(module2.title.length(), module1.title.length()));
      float totalHeight = 0.0F;

      for(int i = 0; i < activeModules.size(); ++i) {
         String moduleName = ((Module)activeModules.get(i)).title;
         float moduleWidth = (float)renderer.textWidth(moduleName);
         totalHeight += (float)renderer.textHeight(true, this.getScale());
         float fadeFactor = (float)(System.currentTimeMillis() % 1000L) / 1000.0F;
         int red = (int)((double)177.0F + (double)-60.0F * Math.sin((double)fadeFactor * Math.PI * (double)2.0F));
         int green = (int)((double)205.0F + (double)-37.0F * Math.sin((double)fadeFactor * Math.PI * (double)2.0F));
         int blue = (int)((double)255.0F * Math.sin((double)fadeFactor * Math.PI * (double)2.0F));
         Color moduleColor = new Color(red, green, blue, 255);
         float xPos = (float)(this.x + this.getWidth()) - moduleWidth - (float)paddingX;
         renderer.text(moduleName, (double)xPos, (double)(this.y + paddingY + i * 15), moduleColor, true);
      }

      this.setSize(renderer.textWidth("Test"), (double)totalHeight);
   }

   static {
      INFO = new HudElementInfo(Main.HUD_GROUP, "Arraylist", "Arraylist", Arraylist::new);
   }
}
