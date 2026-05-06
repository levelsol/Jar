package com.x310.clarity.mixin;

import com.x310.clarity.Main;
import meteordevelopment.meteorclient.utils.player.ChatUtils;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_746.class})
public abstract class ClientPlayerEntityMixin {
   @Inject(
      method = {"tick"},
      at = {@At("TAIL")}
   )
   public void tick(CallbackInfo ci) {
      Main.delayedMessages.forEach((x$0) -> ChatUtils.info(x$0, new Object[0]));
      Main.delayedMessages.clear();
   }
}
