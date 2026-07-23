package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class FpsHudElement extends HudElement {
    public FpsHudElement() {
        super("fps", "FPS", 4, 4);
        width = 70;
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawBackground(graphics);
        drawText(graphics, "FPS: " + Minecraft.getInstance().getFps());
    }
}
