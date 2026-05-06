package com.x310.clarity.mixin;

import com.x310.clarity.modules.ClarityNametags;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.class_10017;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_897;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_897.class})
public abstract class EntityRendererMixin<T extends class_1297, S extends class_10017> {
   @Inject(
      method = {"getDisplayName"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onRenderLabel(T entity, CallbackInfoReturnable<class_2561> cir) {
      ClarityNametags nametags = (ClarityNametags)Modules.get().get(ClarityNametags.class);
      if (nametags.isActive()) {
         cir.setReturnValue((Object)null);
      }

   }
}
