package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import com.blazemc.client.util.SessionTracker;
import net.minecraft.client.gui.GuiGraphics;

public class ServerIpHudElement extends HudElement {
    public ServerIpHudElement() {
        super("server_ip", "Server IP", 4, 366);
        width = 160;
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawBackground(graphics);
        drawText(graphics, SessionTracker.getServerIp());
    }
}
