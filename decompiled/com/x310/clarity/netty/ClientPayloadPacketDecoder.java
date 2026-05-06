package com.x310.clarity.netty;

import com.x310.clarity.Main;
import com.x310.clarity.modules.ChannelFetch;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Objects;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.class_2540;

public class ClientPayloadPacketDecoder extends MessageToMessageDecoder<ByteBuf> {
   protected void decode(ChannelHandlerContext ctx, ByteBuf in, List<Object> out) throws Exception {
      if (((ChannelFetch)Modules.get().get(ChannelFetch.class)).isActive()) {
         class_2540 b = new class_2540(ctx.alloc().buffer().writeBytes(in));
         if (b.method_10816() == 25) {
            this.decodePayload(b);
         }
      }

      out.add(in.resetReaderIndex().retain());
   }

   public void decodePayload(class_2540 b) {
      String channel = b.method_19772();
      byte[] data = new byte[b.readableBytes()];
      b.method_52979(data);
      if (!Objects.equals(channel, "REGISTER") && !Objects.equals(channel, "minecraft:register")) {
         Main.delayedMessages.add("Channel: " + channel + " | Data: " + new String(data, Charset.defaultCharset()));
      } else {
         String channels = new String(data, Charset.defaultCharset());
         String[] channelArray = channels.split("\u0000");

         for(String s : channelArray) {
            Main.delayedMessages.add("Register: " + s);
         }

      }
   }
}
