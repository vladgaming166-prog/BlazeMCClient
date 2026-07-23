package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class ReachDisplayHudElement extends HudElement {
    public ReachDisplayHudElement() {
        super("reach", "Reach Display", 4, 300);
        width = 100;
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawBackground(graphics);
        Minecraft client = Minecraft.getInstance();
        double reach = client.player != null ? client.player.blockInteractionRange() : 3.0;
        drawText(graphics, String.format("Reach: %.1f", reach));
    }
}
