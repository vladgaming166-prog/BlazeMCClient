package com.blazemc.client.mixin;

import com.blazemc.client.mods.impl.MinimalScoreboardMod;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerTabOverlay.class)
public class BossBarHudMixin {
    @Inject(method = "<init>", at = @At("RETURN"))
    private void blazemc$init(CallbackInfo ci) {
        MinimalScoreboardMod.onInit();
    }
}
