package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import com.blazemc.client.util.SessionTracker;
import net.minecraft.client.gui.GuiGraphics;

public class ComboCounterHudElement extends HudElement {
    public ComboCounterHudElement() {
        super("combo", "Combo Counter", 4, 322);
        width = 90;
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawBackground(graphics);
        drawText(graphics, "Combo: " + SessionTracker.getCombo());
    }
}
