package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.PlayerInfo;

public class PingHudElement extends HudElement {
    public PingHudElement() {
        super("ping", "Ping", 4, 48);
        width = 80;
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawBackground(graphics);
        int ping = 0;
        Minecraft client = Minecraft.getInstance();
        if (client.player != null && client.getConnection() != null) {
            PlayerInfo info = client.getConnection().getPlayerInfo(client.player.getUUID());
            if (info != null) ping = info.getLatency();
        }
        drawText(graphics, "Ping: " + ping + "ms");
    }
}
