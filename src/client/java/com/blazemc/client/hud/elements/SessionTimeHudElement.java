package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import com.blazemc.client.util.SessionTracker;
import net.minecraft.client.gui.GuiGraphics;

public class SessionTimeHudElement extends HudElement {
    public SessionTimeHudElement() {
        super("session", "Session Time", 4, 344);
        width = 100;
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawBackground(graphics);
        drawText(graphics, SessionTracker.getFormattedSessionTime());
    }
}
