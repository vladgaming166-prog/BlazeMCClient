package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import com.blazemc.client.performance.RenderCache;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public final class FpsHudElement extends HudElement {
    public FpsHudElement(boolean defaultEnabled) {
        super("fps", "Fps", 6, 6, defaultEnabled);
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPill(graphics, RenderCache.get("hud:fps", () -> RenderCache.get("fps", () -> String.valueOf(Minecraft.getInstance().getFps()))));
    }
}
