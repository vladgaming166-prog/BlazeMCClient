package com.blazemc.client.mixin;

import com.blazemc.client.hud.HudManager;
import com.blazemc.client.util.CpsTracker;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public class MouseMixin {
    @Inject(method = "onButton", at = @At("HEAD"))
    private void blazemc$onButton(long window, net.minecraft.client.input.MouseButtonInfo info, int action, CallbackInfo ci) {
        if (action == GLFW.GLFW_PRESS) {
            if (info.button() == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                CpsTracker.registerLeftClick();
            }
            if (info.button() == GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
                CpsTracker.registerRightClick();
            }
            if (HudManager.isEditorMode()) {
                Minecraft client = Minecraft.getInstance();
                double mx = client.mouseHandler.xpos() * client.getWindow().getGuiScaledWidth() / client.getWindow().getScreenWidth();
                double my = client.mouseHandler.ypos() * client.getWindow().getGuiScaledHeight() / client.getWindow().getScreenHeight();
                HudManager.handleMouseClick(mx, my, info.button());
            }
        }
        if (action == GLFW.GLFW_RELEASE) {
            HudManager.handleMouseRelease();
        }
    }

    @Inject(method = "onMove", at = @At("HEAD"))
    private void blazemc$onMove(long window, double x, double y, CallbackInfo ci) {
        if (HudManager.isEditorMode()) {
            Minecraft client = Minecraft.getInstance();
            double mx = x * client.getWindow().getGuiScaledWidth() / client.getWindow().getScreenWidth();
            double my = y * client.getWindow().getGuiScaledHeight() / client.getWindow().getScreenHeight();
            HudManager.handleMouseDrag(mx, my);
        }
    }
}
