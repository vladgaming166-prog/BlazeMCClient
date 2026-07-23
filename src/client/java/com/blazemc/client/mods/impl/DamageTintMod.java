package com.blazemc.client.mods.impl;

import com.blazemc.client.mods.ModCategory;
import com.blazemc.client.mods.ModModule;
import com.blazemc.client.util.ColorUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public final class DamageTintMod extends ModModule {
    private static float tintStrength;

    public DamageTintMod() {
        super("damage_tint", "Damage Tint", "Screen tint when damaged", ModCategory.VISUAL, true);
    }

    public static void render(GuiGraphics graphics) {
        if (!ModManagerHelper.isEnabled("damage_tint") || tintStrength <= 0.01F) {
            return;
        }
        Minecraft client = Minecraft.getInstance();
        int w = client.getWindow().getGuiScaledWidth();
        int h = client.getWindow().getGuiScaledHeight();
        int color = ColorUtil.withAlpha(0xFFFF3333, tintStrength * 0.35F);
        graphics.fill(0, 0, w, h, color);
        tintStrength *= 0.92F;
    }

    public static void onDamage() {
        tintStrength = 1.0F;
    }
}
