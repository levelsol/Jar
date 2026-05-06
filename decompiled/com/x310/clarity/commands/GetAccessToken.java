package com.x310.clarity.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import meteordevelopment.meteorclient.commands.Command;
import net.minecraft.class_2172;
import net.minecraft.class_2558;
import net.minecraft.class_2561;
import net.minecraft.class_2568;
import net.minecraft.class_2558.class_2559;
import net.minecraft.class_2568.class_5247;

public class GetAccessToken extends Command {
   public GetAccessToken() {
      super("getaccesstoken", "Get access token.", new String[0]);
   }

   public void build(LiteralArgumentBuilder<class_2172> builder) {
      builder.executes((context) -> {
         String accessToken = mc.method_1548().method_1674();
         class_2561 accessTokenText = class_2561.method_43470("Access Token: [Click here to copy]").method_10862(class_2561.method_43470("").method_10866().method_10958(new class_2558(class_2559.field_21462, accessToken)).method_10949(new class_2568(class_5247.field_24342, class_2561.method_43470("Copy to clipboard"))));
         this.info(accessTokenText);
         return 1;
      });
   }
}
