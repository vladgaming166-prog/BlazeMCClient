package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.Direction;

public class DirectionHudElement extends HudElement {
    public DirectionHudElement() {
        super("direction", "Direction", 4, 92);
        width = 60;
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawBackground(graphics);
        Minecraft client = Minecraft.getInstance();
        if (client.player == null) {
            drawText(graphics, "—");
            return;
        }
        Direction dir = client.player.getDirection();
        drawText(graphics, dir.name().substring(0, 1));
    }
}
