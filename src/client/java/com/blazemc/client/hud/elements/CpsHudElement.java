package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import com.blazemc.client.util.CpsTracker;
import net.minecraft.client.gui.GuiGraphics;

public class CpsHudElement extends HudElement {
    public CpsHudElement() {
        super("cps", "CPS", 4, 26);
        width = 90;
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawBackground(graphics);
        drawText(graphics, "CPS: " + CpsTracker.getTotalCps());
    }
}
