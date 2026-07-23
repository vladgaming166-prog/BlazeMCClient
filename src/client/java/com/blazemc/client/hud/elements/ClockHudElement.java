package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public final class ClockHudElement extends HudElement {
    public ClockHudElement(boolean defaultEnabled) {
        super("clock", "Clock", 4, 180, defaultEnabled);
        width = 64;
        height = 16;
    }


    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPremiumCard(graphics);
        drawLabel(graphics, LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm")));
    }
}
