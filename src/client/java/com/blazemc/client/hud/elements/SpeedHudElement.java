package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Mth;

public class SpeedHudElement extends HudElement {
    public SpeedHudElement(boolean defaultEnabled) {
        super("speed", "Speed", 4, 240, defaultEnabled);
        width = 90;
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPremiumCard(graphics);
        Minecraft client = Minecraft.getInstance();
        if (client.player == null) {
            drawLabel(graphics, "Speed: 0");
            return;
        }
        double speed = Mth.sqrt((float) (client.player.getDeltaMovement().x * client.player.getDeltaMovement().x
                + client.player.getDeltaMovement().z * client.player.getDeltaMovement().z)) * 20.0;
        drawLabel(graphics, String.format("Speed: %.1f", speed));
    }
}
