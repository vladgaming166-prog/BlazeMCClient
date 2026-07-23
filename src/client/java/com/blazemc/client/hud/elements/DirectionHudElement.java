package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import com.blazemc.client.performance.RenderCache;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public final class DirectionHudElement extends HudElement {
    public DirectionHudElement(boolean defaultEnabled) {
        super("direction", "Direction", 6, 6, defaultEnabled);
    }

    private String dir() {
            var p = Minecraft.getInstance().player;
            return p == null ? "—" : p.getDirection().name().substring(0,1);
        }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPill(graphics, RenderCache.get("hud:dir", this::dir));
    }
}
