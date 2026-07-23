package com.blazemc.client.mixin;

import com.blazemc.client.mods.impl.AnimationsMod;
import net.minecraft.client.renderer.ItemInHandRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemInHandRenderer.class)
public class HeldItemRendererMixin {
    @Inject(method = "tick", at = @At("TAIL"))
    private void blazemc$tick(CallbackInfo ci) {
        AnimationsMod.onHandTick();
    }
}
