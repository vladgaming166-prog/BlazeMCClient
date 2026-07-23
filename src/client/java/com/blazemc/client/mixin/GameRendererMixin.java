package com.blazemc.client.mixin;

import com.blazemc.client.mods.impl.ZoomMod;
import com.blazemc.client.mods.impl.DynamicFovMod;
import com.blazemc.client.mods.impl.MotionBlurMod;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void blazemc$modifyFov(net.minecraft.client.Camera camera, float tickDelta, boolean changingFov, CallbackInfoReturnable<Float> cir) {
        float fov = cir.getReturnValue();
        if (ZoomMod.isZooming()) {
            cir.setReturnValue(ZoomMod.getZoomFov(fov));
        } else if (DynamicFovMod.isActive()) {
            cir.setReturnValue(DynamicFovMod.modifyFov(fov));
        }
    }

    @Inject(method = "render", at = @At("TAIL"))
    private void blazemc$motionBlur(net.minecraft.client.DeltaTracker tickCounter, boolean tick, CallbackInfo ci) {
        MotionBlurMod.onRender();
    }
}
