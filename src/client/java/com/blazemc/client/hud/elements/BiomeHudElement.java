package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import com.blazemc.client.performance.RenderCache;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public final class BiomeHudElement extends HudElement {
    public BiomeHudElement(boolean defaultEnabled) {
        super("biome", "Biome", 6, 40, defaultEnabled);
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPill(graphics, RenderCache.get("hud:biome", () -> {
            var c = Minecraft.getInstance();
            if (c.player == null || c.level == null) return "—";
            return c.level.getBiome(c.player.blockPosition()).unwrapKey()
                    .map(k -> k.identifier().getPath()).orElse("?");
        }));
    }
}
