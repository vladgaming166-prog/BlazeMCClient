package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import com.blazemc.client.performance.RenderCache;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import com.blazemc.client.util.SessionTracker;

public final class ComboCounterHudElement extends HudElement {
    public ComboCounterHudElement(boolean defaultEnabled) {
        super("combo", "Combo", 6, 6, defaultEnabled);
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPill(graphics, RenderCache.get("hud:combo", () -> String.valueOf(SessionTracker.getCombo())));
    }
}
