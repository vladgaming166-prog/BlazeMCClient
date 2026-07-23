package com.blazemc.client.mods.impl;

import com.blazemc.client.mods.ModCategory;
import com.blazemc.client.mods.ModModule;
import net.minecraft.client.Minecraft;

public final class SmartVsyncMod extends ModModule {
    public SmartVsyncMod() {
        super("smart_vsync", "Smart VSync", "Adaptive vsync management", ModCategory.PERFORMANCE, false);
    }

    public static void tickVsync() {
        if (!ModManagerHelper.isEnabled("smart_vsync")) {
            return;
        }
        Minecraft client = Minecraft.getInstance();
        int fps = client.getFps();
        boolean enableVsync = fps > 55;
        client.options.enableVsync().set(enableVsync);
    }
}
