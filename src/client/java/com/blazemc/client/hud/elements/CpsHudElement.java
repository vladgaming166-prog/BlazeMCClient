package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import com.blazemc.client.performance.RenderCache;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import com.blazemc.client.util.CpsTracker;

public final class CpsHudElement extends HudElement {
    public CpsHudElement(boolean defaultEnabled) {
        super("cps", "Cps", 6, 6, defaultEnabled);
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPill(graphics, RenderCache.get("hud:cps", () -> String.valueOf(CpsTracker.getTotalCps())));
    }
}
