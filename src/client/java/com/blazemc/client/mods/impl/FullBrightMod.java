package com.blazemc.client.mods.impl;

import com.blazemc.client.mods.ModCategory;
import com.blazemc.client.mods.ModModule;
import net.minecraft.client.Minecraft;

public final class FullBrightMod extends ModModule {
    private static Double savedGamma;

    public FullBrightMod() {
        super("fullbright", "FullBright", "Maximum gamma brightness", ModCategory.VISUAL, false);
    }

    @Override
    public void onEnable() {
        Minecraft client = Minecraft.getInstance();
        savedGamma = client.options.gamma().get();
        client.options.gamma().set(16.0);
    }

    @Override
    public void onDisable() {
        if (savedGamma != null) {
            Minecraft.getInstance().options.gamma().set(savedGamma);
            savedGamma = null;
        }
    }

    public static void apply() {
        if (ModManagerHelper.isEnabled("fullbright")) {
            Minecraft.getInstance().options.gamma().set(16.0);
        }
    }
}
