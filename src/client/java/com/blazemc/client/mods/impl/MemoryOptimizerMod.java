package com.blazemc.client.mods.impl;

import com.blazemc.client.mods.ModCategory;
import com.blazemc.client.mods.ModModule;

public final class MemoryOptimizerMod extends ModModule {
    public MemoryOptimizerMod() {
        super("memory_optimizer", "Memory Optimizer", "Periodic memory cleanup", ModCategory.PERFORMANCE, true);
    }

    public static void runCleanup() {
        if (!ModManagerHelper.isEnabled("memory_optimizer")) {
            return;
        }
        System.gc();
    }
}
