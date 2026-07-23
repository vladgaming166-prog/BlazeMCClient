package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public final class CoordinatesHudElement extends HudElement {
    public CoordinatesHudElement(boolean defaultEnabled) {
        super("coords", "Coords", 4, 140, defaultEnabled);
        width = 64;
        height = 16;
    }

    private String formatCoords() {
        var p = Minecraft.getInstance().player;
        if (p == null) return "—";
        var pos = p.blockPosition();
        return pos.getX() + " " + pos.getY() + " " + pos.getZ();
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPremiumCard(graphics);
        drawLabel(graphics, formatCoords());
    }
}
