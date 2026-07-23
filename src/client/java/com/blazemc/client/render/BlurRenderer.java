package com.blazemc.client.render;

import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.util.ColorUtil;
import net.minecraft.client.gui.GuiGraphics;

public final class BlurRenderer {
    private BlurRenderer() {
    }

    public static void renderBackdrop(GuiGraphics graphics, int width, int height, float strength) {
        float opacity = (float) BlazeConfig.getDouble("graphics.glass_opacity", 0.65);
        int layers = Math.max(1, Math.round(strength));
        for (int i = layers; i >= 1; i--) {
            float layerAlpha = opacity * 0.08F * i;
            int color = ColorUtil.withAlpha(ColorUtil.DARKER, layerAlpha);
            graphics.fill(0, 0, width, height, color);
        }
        graphics.fillGradient(0, 0, width, height,
                ColorUtil.withAlpha(ColorUtil.DARKER, 0.55F),
                ColorUtil.withAlpha(ColorUtil.DARK, 0.75F));
    }
}
