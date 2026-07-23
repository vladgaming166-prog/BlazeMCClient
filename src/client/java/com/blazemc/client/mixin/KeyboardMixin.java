package com.blazemc.client.mixin;

import com.blazemc.client.mods.impl.ZoomMod;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardHandler.class)
public class KeyboardMixin {
    @Inject(method = "keyPress", at = @At("HEAD"))
    private void blazemc$keyPress(long window, int action, KeyEvent keyEvent, CallbackInfo ci) {
        int key = keyEvent.key();
        if (key == GLFW.GLFW_KEY_C && action == GLFW.GLFW_PRESS) {
            ZoomMod.setZooming(true);
        }
        if (key == GLFW.GLFW_KEY_C && action == GLFW.GLFW_RELEASE) {
            ZoomMod.setZooming(false);
        }
    }
}
