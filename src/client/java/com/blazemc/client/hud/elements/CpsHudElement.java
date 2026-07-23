package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import com.blazemc.client.util.CpsTracker;

public final class CpsHudElement extends HudElement {
    public CpsHudElement(boolean defaultEnabled) {
        super("cps", "CPS", 4, 120, defaultEnabled);
        width = 64;
        height = 16;
    }


    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPremiumCard(graphics);
        drawLabel(graphics, "CPS " + CpsTracker.getTotalCps());
    }
}
