package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import com.blazemc.client.performance.RenderCache;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public final class ReachDisplayHudElement extends HudElement {
    public ReachDisplayHudElement(boolean defaultEnabled) {
        super("reach", "Reach", 6, 40, defaultEnabled);
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPill(graphics, RenderCache.get("hud:reach", () -> {
            var p = Minecraft.getInstance().player;
            double r = p != null ? p.blockInteractionRange() : 3.0;
            return String.format("%.1f", r);
        }));
    }
}
