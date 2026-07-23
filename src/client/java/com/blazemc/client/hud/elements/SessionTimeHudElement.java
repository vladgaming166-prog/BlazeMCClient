package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import com.blazemc.client.util.SessionTracker;

public final class SessionTimeHudElement extends HudElement {
    public SessionTimeHudElement(boolean defaultEnabled) {
        super("session", "Session", 4, 300, defaultEnabled);
        width = 64;
        height = 16;
    }


    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPremiumCard(graphics);
        drawLabel(graphics, SessionTracker.getFormattedSessionTime());
    }
}
