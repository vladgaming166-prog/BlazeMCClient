package com.blazemc.client.mods.impl;

import com.blazemc.client.mods.ModCategory;
import com.blazemc.client.mods.ModModule;

public final class ToggleSneakMod extends ModModule {
    private static boolean toggled;

    public ToggleSneakMod() {
        super("toggle_sneak", "Toggle Sneak", "Toggle sneak without holding shift", ModCategory.MOVEMENT, false);
    }

    @Override
    public void onEnable() {
        toggled = false;
    }

    public static boolean isToggled() {
        return ModManagerHelper.isEnabled("toggle_sneak") && toggled;
    }

    public static void toggleSneak() {
        toggled = !toggled;
    }
}
