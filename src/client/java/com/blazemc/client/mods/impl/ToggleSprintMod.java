package com.blazemc.client.mods.impl;

import com.blazemc.client.mods.ModCategory;
import com.blazemc.client.mods.ModModule;

public final class ToggleSprintMod extends ModModule {
    public ToggleSprintMod() {
        super("toggle_sprint", "Toggle Sprint", "Hold sprint toggle for easier movement", ModCategory.MOVEMENT, false);
    }

    public static boolean shouldSprintToggle() {
        return ModManagerHelper.isEnabled("toggle_sprint");
    }
}
