package com.blazemc.client.mods.impl;

import com.blazemc.client.mods.ModCategory;
import com.blazemc.client.mods.ModModule;

/** Legacy module — crosshair is handled by {@link com.blazemc.client.crosshair.CrosshairManager}. */
public final class CrosshairEditorMod extends ModModule {
    public CrosshairEditorMod() {
        super("crosshair_editor", "Crosshair Editor", "Use Crosshair tab in client menu", ModCategory.HUD, false);
    }
}
