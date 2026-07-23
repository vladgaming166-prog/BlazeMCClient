package com.blazemc.client.mods.impl;

import com.blazemc.client.mods.ModCategory;
import com.blazemc.client.mods.ModModule;

public final class ZoomMod extends ModModule {
    public ZoomMod() {
        super("zoom", "Zoom", "Optifine-style zoom key", ModCategory.VISUAL, false);
    }

    private static boolean zooming;

    public static boolean isZooming() {
        return zooming;
    }

    public static void setZooming(boolean value) {
        zooming = value;
    }

    public static float getZoomFov(float base) {
        return zooming ? base / 4.0F : base;
    }
}
