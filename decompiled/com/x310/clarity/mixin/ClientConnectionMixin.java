package com.x310.clarity.mixin;

import com.x310.clarity.netty.ClientPayloadPacketDecoder;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.socket.SocketChannel;
import net.minecraft.class_2535;
import net.minecraft.class_2598;
import net.minecraft.class_8762;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {class_2535.class},
   priority = 1001
)
public class ClientConnectionMixin {
   @Inject(
      method = {"addHandlers"},
      at = {@At("RETURN")}
   )
   private static void onAddHandlers(ChannelPipeline pipeline, class_2598 side, boolean local, class_8762 packetSizeLogger, CallbackInfo ci) {
      if (pipeline.channel() instanceof SocketChannel) {
         pipeline.addBefore("inbound_config", "clarity-decoder", new ClientPayloadPacketDecoder());
      }

   }
}
