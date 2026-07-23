package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public final class FpsHudElement extends HudElement {
    public FpsHudElement(boolean defaultEnabled) {
        super("fps", "FPS", 4, 100, defaultEnabled);
        width = 64;
        height = 16;
    }


    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPremiumCard(graphics);
        drawLabel(graphics, "FPS " + Minecraft.getInstance().getFps());
    }
}
