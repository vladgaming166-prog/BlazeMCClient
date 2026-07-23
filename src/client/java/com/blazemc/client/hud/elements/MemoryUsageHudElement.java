package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import com.blazemc.client.performance.RenderCache;
import net.minecraft.client.gui.GuiGraphics;

public final class MemoryUsageHudElement extends HudElement {
    public MemoryUsageHudElement(boolean defaultEnabled) {
        super("memory", "RAM", 6, 40, defaultEnabled);
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPill(graphics, RenderCache.get("hud:ram", () -> {
            Runtime rt = Runtime.getRuntime();
            long used = (rt.totalMemory() - rt.freeMemory()) / (1024 * 1024);
            return used + "M";
        }));
    }
}
