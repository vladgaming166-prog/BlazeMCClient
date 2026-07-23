package com.blazemc.client.mods.impl;

import com.blazemc.client.gui.BlazeTheme;
import com.blazemc.client.mods.ModCategory;
import com.blazemc.client.mods.ModModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public final class CrosshairEditorMod extends ModModule {
    public CrosshairEditorMod() {
        super("crosshair_editor", "Crosshair Editor", "Customize crosshair appearance", ModCategory.HUD, true);
    }

    public static void render(GuiGraphics graphics) {
        if (!ModManagerHelper.isEnabled("crosshair_editor")) {
            return;
        }
        Minecraft client = Minecraft.getInstance();
        if (client.options.hideGui || client.screen != null) {
            return;
        }
        int cx = client.getWindow().getGuiScaledWidth() / 2;
        int cy = client.getWindow().getGuiScaledHeight() / 2;
        graphics.fill(cx - 4, cy, cx + 5, cy + 1, BlazeTheme.TEXT);
        graphics.fill(cx, cy - 4, cx + 1, cy + 5, BlazeTheme.TEXT);
    }
}
