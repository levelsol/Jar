package com.x310.clarity;

import com.mojang.logging.LogUtils;
import com.x310.clarity.commands.ChangeUsername;
import com.x310.clarity.commands.GetAccessToken;
import com.x310.clarity.commands.SafeDisconnect;
import com.x310.clarity.hud.Arraylist;
import com.x310.clarity.hud.ClarityChan;
import com.x310.clarity.hud.Logo;
import com.x310.clarity.hud.Watermark;
import com.x310.clarity.modules.BungeeGuard;
import com.x310.clarity.modules.ChannelFetch;
import com.x310.clarity.modules.ChatBypass;
import com.x310.clarity.modules.ClarityNametags;
import com.x310.clarity.modules.PacketCharge;
import com.x310.clarity.modules.PacketLogger;
import com.x310.clarity.modules.crashers.OhioCrash;
import com.x310.clarity.modules.crashers.PaperOOMCrash;
import com.x310.clarity.modules.crashers.PositionCrash;
import com.x310.clarity.modules.crashers.RecipeCrash;
import com.x310.clarity.modules.crashers.SkillCrash;
import com.x310.clarity.modules.crashers.SkillCrash2;
import com.x310.clarity.modules.crashers.VelocityCrash;
import com.x310.clarity.utils.payload.PaperCustomPayload;
import java.util.ArrayList;
import meteordevelopment.meteorclient.addons.GithubRepo;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.commands.Commands;
import meteordevelopment.meteorclient.systems.hud.Hud;
import meteordevelopment.meteorclient.systems.hud.HudGroup;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import org.slf4j.Logger;

public class Main extends MeteorAddon {
   public static final Logger LOG = LogUtils.getLogger();
   public static final Category CATEGORY = new Category("Clarity Addon");
   public static final Category CRASH_GROUP = new Category("Clarity Crash");
   public static final HudGroup HUD_GROUP = new HudGroup("Clarity");
   public static final ArrayList<String> delayedMessages = new ArrayList();

   public void onInitialize() {
      LOG.info("Initializing Clarity");
      Modules.get().add(new ClarityNametags());
      Modules.get().add(new PacketCharge());
      Modules.get().add(new OhioCrash());
      Modules.get().add(new RecipeCrash());
      Modules.get().add(new PaperOOMCrash());
      Modules.get().add(new PositionCrash());
      Modules.get().add(new SkillCrash());
      Modules.get().add(new VelocityCrash());
      Modules.get().add(new ChatBypass());
      Modules.get().add(new ChannelFetch());
      Modules.get().add(new PacketLogger());
      Modules.get().add(new SkillCrash2());
      Modules.get().add(new BungeeGuard());
      Commands.add(new GetAccessToken());
      Commands.add(new ChangeUsername());
      Commands.add(new SafeDisconnect());
      Hud.get().register(Watermark.INFO);
      Hud.get().register(Arraylist.INFO);
      Hud.get().register(Logo.INFO);
      Hud.get().register(ClarityChan.INFO);
      PayloadTypeRegistry.playC2S().register(PaperCustomPayload.ID, PaperCustomPayload.CODEC);
   }

   public void onRegisterCategories() {
      Modules.registerCategory(CATEGORY);
      Modules.registerCategory(CRASH_GROUP);
   }

   public String getPackage() {
      return "com.x310.clarity";
   }

   public GithubRepo getRepo() {
      return new GithubRepo("ck-clarity", "addon");
   }
}
