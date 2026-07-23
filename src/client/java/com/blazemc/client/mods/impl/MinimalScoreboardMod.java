package com.blazemc.client.mods.impl;

import com.blazemc.client.mods.ModCategory;
import com.blazemc.client.mods.ModModule;

public final class MinimalScoreboardMod extends ModModule {
    public MinimalScoreboardMod() {
        super("minimal_scoreboard", "Minimal Scoreboard", "Cleaner scoreboard display", ModCategory.HUD, true);
    }

    public static void onInit() {
    }
}
