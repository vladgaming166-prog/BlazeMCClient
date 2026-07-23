package com.blazemc.client.performance;

import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.mods.ModManager;
import com.blazemc.client.mods.impl.FpsOptimizerMod;
import com.blazemc.client.mods.impl.MemoryOptimizerMod;
import com.blazemc.client.mods.impl.SmartVsyncMod;
import net.minecraft.client.Minecraft;

public final class PerformanceManager {
    private static int tickCounter;

    private PerformanceManager() {
    }

    public static void initialize() {
    }

    public static void tick() {
        tickCounter++;
        if (BlazeConfig.getBoolean("performance.fps_optimizer", true)) {
            FpsOptimizerMod.tickOptimizer();
        }
        if (BlazeConfig.getBoolean("performance.memory_optimizer", true) && tickCounter % 1200 == 0) {
            MemoryOptimizerMod.runCleanup();
        }
        if (BlazeConfig.getBoolean("performance.smart_vsync", false)) {
            SmartVsyncMod.tickVsync();
        }
    }
}
