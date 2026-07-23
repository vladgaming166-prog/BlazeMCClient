package com.blazemc.client.mods.impl;

import com.blazemc.client.mods.ModCategory;
import com.blazemc.client.mods.ModModule;
import net.minecraft.client.Minecraft;

public final class FpsOptimizerMod extends ModModule {
    public FpsOptimizerMod() {
        super("fps_optimizer", "FPS Optimizer", "Reduce unnecessary rendering", ModCategory.PERFORMANCE, true);
    }

    public static void tickOptimizer() {
        if (!ModManagerHelper.isEnabled("fps_optimizer")) {
            return;
        }
        Minecraft client = Minecraft.getInstance();
        if (client.level != null && client.isPaused()) {
            client.level.tickRateManager().setFrozen(true);
        }
    }
}
