package com.blazemc.client.mixin;

import com.blazemc.client.mods.impl.BlockOutlineMod;
import com.blazemc.client.mods.impl.FullBrightMod;
import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
public class WorldRendererMixin {
    @Inject(method = "renderLevel", at = @At("HEAD"))
    private void blazemc$renderLevel(CallbackInfo ci) {
        FullBrightMod.apply();
        BlockOutlineMod.onRender();
    }
}
