package com.blazemc.client.render;

import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.gui.BlazeTheme;
import com.blazemc.client.util.ColorUtil;
import net.minecraft.client.gui.GuiGraphics;

public final class BlurRenderer {
    private BlurRenderer() {
    }

    public static void renderBackdrop(GuiGraphics graphics, int width, int height, float strength) {
        float opacity = (float) BlazeConfig.getDouble("graphics.glass_opacity", 0.65);
        int layers = Math.max(1, Math.round(strength));
        for (int i = layers; i >= 1; i--) {
            float layerAlpha = opacity * 0.06F * i;
            graphics.fill(0, 0, width, height, ColorUtil.withAlpha(BlazeTheme.DARKER, layerAlpha));
        }
        graphics.fillGradient(0, 0, width, height,
                ColorUtil.withAlpha(BlazeTheme.DARKER, 0.6F),
                ColorUtil.withAlpha(BlazeTheme.DARK, 0.82F));
    }

    public static void renderPanelBlur(GuiGraphics graphics, int x, int y, int w, int h, int radius) {
        for (int i = 2; i >= 1; i--) {
            RenderUtil.fillRounded(graphics, x - i, y - i, w + i * 2, h + i * 2, radius + i,
                    ColorUtil.withAlpha(BlazeTheme.DARKER, 0.08F * i));
        }
    }
}
