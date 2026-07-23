package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import com.blazemc.client.performance.RenderCache;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public final class CoordinatesHudElement extends HudElement {
    public CoordinatesHudElement(boolean defaultEnabled) {
        super("coordinates", "Coordinates", 6, 6, defaultEnabled);
    }

    private String coords() {
            var p = Minecraft.getInstance().player;
            if (p == null) return "—";
            var b = p.blockPosition();
            return b.getX()+" "+b.getY()+" "+b.getZ();
        }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPill(graphics, RenderCache.get("hud:coords", this::coords));
    }
}
