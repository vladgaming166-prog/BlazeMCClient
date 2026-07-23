package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import com.blazemc.client.performance.RenderCache;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public final class PotionEffectsHudElement extends HudElement {
    public PotionEffectsHudElement(boolean defaultEnabled) {
        super("potions", "Potions", 6, 40, defaultEnabled);
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPill(graphics, RenderCache.get("hud:potions", () -> {
            var p = Minecraft.getInstance().player;
            if (p == null) return "0 fx";
            return p.getActiveEffects().size() + " fx";
        }));
    }
}
