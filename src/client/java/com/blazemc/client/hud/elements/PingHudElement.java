package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import com.blazemc.client.performance.RenderCache;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public final class PingHudElement extends HudElement {
    public PingHudElement(boolean defaultEnabled) {
        super("ping", "Ping", 6, 6, defaultEnabled);
    }

    private int ping() {
            var c = Minecraft.getInstance();
            if (c.player == null || c.getConnection() == null) return 0;
            var i = c.getConnection().getPlayerInfo(c.player.getUUID());
            return i != null ? i.getLatency() : 0;
        }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPill(graphics, RenderCache.get("hud:ping", () -> ping() + "ms"));
    }
}
