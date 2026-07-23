package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class CoordinatesHudElement extends HudElement {
    public CoordinatesHudElement() {
        super("coords", "Coordinates", 4, 70);
        width = 140;
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawBackground(graphics);
        Minecraft client = Minecraft.getInstance();
        if (client.player == null) {
            drawText(graphics, "XYZ: —");
            return;
        }
        var p = client.player.blockPosition();
        drawText(graphics, String.format("XYZ: %d %d %d", p.getX(), p.getY(), p.getZ()));
    }
}
