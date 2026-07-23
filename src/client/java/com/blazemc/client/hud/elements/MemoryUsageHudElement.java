package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import net.minecraft.client.gui.GuiGraphics;

public class MemoryUsageHudElement extends HudElement {
    public MemoryUsageHudElement(boolean defaultEnabled) {
        super("memory", "RAM", 4, 340, defaultEnabled);
        width = 120;
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPremiumCard(graphics);
        Runtime rt = Runtime.getRuntime();
        long used = (rt.totalMemory() - rt.freeMemory()) / (1024 * 1024);
        long max = rt.maxMemory() / (1024 * 1024);
        drawLabel(graphics, "RAM: " + used + "/" + max + "MB");
    }
}
