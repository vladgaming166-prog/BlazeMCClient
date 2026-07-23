package com.blazemc.client.mods.impl;

import com.blazemc.client.mods.ModCategory;
import com.blazemc.client.mods.ModModule;

public final class MotionBlurMod extends ModModule {
    public MotionBlurMod() {
        super("motion_blur", "Motion Blur", "Subtle motion blur effect", ModCategory.VISUAL, false);
    }

    public static void onRender() {
    }
}
