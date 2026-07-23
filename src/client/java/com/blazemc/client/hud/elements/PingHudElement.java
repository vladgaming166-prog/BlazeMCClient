package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public final class PingHudElement extends HudElement {
    public PingHudElement(boolean defaultEnabled) {
        super("ping", "Ping", 4, 4, defaultEnabled);
        width = 64;
        height = 16;
    }

    private int getPing() {
        Minecraft c = Minecraft.getInstance();
        if (c.player == null || c.getConnection() == null) return 0;
        var info = c.getConnection().getPlayerInfo(c.player.getUUID());
        return info != null ? info.getLatency() : 0;
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPremiumCard(graphics);
        drawLabel(graphics, "Ping " + getPing() + "ms");
    }
}
