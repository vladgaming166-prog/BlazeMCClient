package com.blazemc.client.mods.impl;

import com.blazemc.client.mods.ModCategory;
import com.blazemc.client.mods.ModModule;
import net.minecraft.client.Minecraft;

public final class DynamicFovMod extends ModModule {
    public DynamicFovMod() {
        super("dynamic_fov", "Dynamic FOV", "FOV changes while sprinting", ModCategory.VISUAL, true);
    }

    public static boolean isActive() {
        return ModManagerHelper.isEnabled("dynamic_fov");
    }

    public static float modifyFov(float base) {
        Minecraft client = Minecraft.getInstance();
        if (client.player != null && client.player.isSprinting()) {
            return base + 10.0F;
        }
        return base;
    }
}
