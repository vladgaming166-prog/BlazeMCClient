package com.blazemc.client.mods.impl;

import com.blazemc.client.mods.ModCategory;
import com.blazemc.client.mods.ModModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;

public final class FreeLookMod extends ModModule {
    private static boolean active;

    public FreeLookMod() {
        super("freelook", "FreeLook", "Look around without turning", ModCategory.VISUAL, false);
    }

    public static void tick(LocalPlayer player) {
        if (!ModManagerHelper.isEnabled("freelook")) {
            active = false;
        }
    }

    public static boolean isActive() {
        return active;
    }

    public static void setActive(boolean value) {
        active = value;
    }
}
