package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Mth;

public class SpeedHudElement extends HudElement {
    public SpeedHudElement() {
        super("speed", "Speed", 4, 256);
        width = 90;
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawBackground(graphics);
        Minecraft client = Minecraft.getInstance();
        if (client.player == null) {
            drawText(graphics, "Speed: 0");
            return;
        }
        double speed = Mth.sqrt((float) (client.player.getDeltaMovement().x * client.player.getDeltaMovement().x
                + client.player.getDeltaMovement().z * client.player.getDeltaMovement().z)) * 20.0;
        drawText(graphics, String.format("Speed: %.1f", speed));
    }
}
