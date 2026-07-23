package com.blazemc.client.mods.impl;

import com.blazemc.client.mods.ModCategory;
import com.blazemc.client.mods.ModModule;

public final class AnimationsMod extends ModModule {
    public AnimationsMod() {
        super("animations", "Animations", "Smooth hand/item animations", ModCategory.VISUAL, true);
    }

    public static void onHandTick() {
    }
}
