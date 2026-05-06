package com.x310.clarity.utils.payload;

import net.minecraft.class_2540;
import net.minecraft.class_2960;
import net.minecraft.class_8710;
import net.minecraft.class_9139;

public record PaperCustomPayload(byte[] data) implements class_8710 {
   public static final class_9139<class_2540, PaperCustomPayload> CODEC = class_8710.method_56484(PaperCustomPayload::write, PaperCustomPayload::new);
   public static final class_8710.class_9154<PaperCustomPayload> ID = new class_8710.class_9154(class_2960.method_60655("paper", "issue"));

   public PaperCustomPayload(class_2540 buf) {
      this(buf.method_10795());
   }

   private void write(class_2540 buf) {
      buf.method_52983(this.data);
   }

   public class_8710.class_9154<? extends class_8710> method_56479() {
      return ID;
   }
}
