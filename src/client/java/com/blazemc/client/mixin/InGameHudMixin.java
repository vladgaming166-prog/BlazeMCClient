package com.blazemc.client.mixin;

import com.blazemc.client.crosshair.CrosshairManager;
import com.blazemc.client.crosshair.CrosshairRenderer;
import com.blazemc.client.mods.impl.DamageTintMod;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public class InGameHudMixin {
    @Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true)
    private void blazemc$replaceCrosshair(GuiGraphics graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        if (CrosshairManager.isEnabled()) {
            CrosshairRenderer.render(graphics);
            ci.cancel();
        }
    }

    @Inject(method = "render", at = @At("TAIL"))
    private void blazemc$afterHud(GuiGraphics graphics, DeltaTracker tickCounter, CallbackInfo ci) {
        DamageTintMod.render(graphics);
    }
}
