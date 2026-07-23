package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import com.blazemc.client.performance.RenderCache;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Mth;

public final class SpeedHudElement extends HudElement {
    public SpeedHudElement(boolean defaultEnabled) {
        super("speed", "Speed", 6, 40, defaultEnabled);
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPill(graphics, RenderCache.get("hud:speed", () -> {
            var p = Minecraft.getInstance().player;
            if (p == null) return "0.0";
            double s = Mth.sqrt((float) (p.getDeltaMovement().x * p.getDeltaMovement().x
                    + p.getDeltaMovement().z * p.getDeltaMovement().z)) * 20.0;
            return String.format("%.1f", s);
        }));
    }
}
