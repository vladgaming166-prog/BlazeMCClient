package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class ReachDisplayHudElement extends HudElement {
    public ReachDisplayHudElement(boolean defaultEnabled) {
        super("reach", "Reach", 4, 280, defaultEnabled);
        width = 100;
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPremiumCard(graphics);
        Minecraft client = Minecraft.getInstance();
        double reach = client.player != null ? client.player.blockInteractionRange() : 3.0;
        drawLabel(graphics, String.format("Reach: %.1f", reach));
    }
}
