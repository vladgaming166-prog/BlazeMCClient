package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public final class DirectionHudElement extends HudElement {
    public DirectionHudElement(boolean defaultEnabled) {
        super("direction", "Dir", 4, 160, defaultEnabled);
        width = 64;
        height = 16;
    }

    private String getDir() {
        var p = Minecraft.getInstance().player;
        return p == null ? "—" : p.getDirection().name().substring(0, 1);
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPremiumCard(graphics);
        drawLabel(graphics, getDir());
    }
}
