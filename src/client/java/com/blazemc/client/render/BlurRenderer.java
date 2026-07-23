package com.blazemc.client.render;

import com.blazemc.client.gui.design.DesignTokens;
import com.blazemc.client.util.ColorUtil;
import net.minecraft.client.gui.GuiGraphics;

/** Lightweight backdrop — single gradient, no multi-pass blur. */
public final class BlurRenderer {
    private BlurRenderer() {}

    public static void renderBackdrop(GuiGraphics g, int w, int h, float strength) {
        g.fill(0, 0, w, h, DesignTokens.BG);
        float a = Math.min(1.0F, 0.5F + strength * 0.03F);
        g.fillGradient(0, 0, w, h,
                ColorUtil.withAlpha(DesignTokens.BG, a),
                ColorUtil.withAlpha(0xFF0A0A0B, a));
    }
}
