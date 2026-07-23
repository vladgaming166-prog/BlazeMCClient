package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import com.blazemc.client.util.SessionTracker;

public final class ServerIpHudElement extends HudElement {
    public ServerIpHudElement(boolean defaultEnabled) {
        super("server_ip", "Server", 4, 320, defaultEnabled);
        width = 64;
        height = 16;
    }


    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPremiumCard(graphics);
        drawLabel(graphics, SessionTracker.getServerIp());
    }
}
