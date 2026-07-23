package com.blazemc.client.render;

import com.blazemc.client.util.ColorUtil;
import com.blazemc.client.util.MathUtil;
import net.minecraft.client.gui.GuiGraphics;

public final class RenderUtil {
    private RenderUtil() {
    }

    public static void fillRounded(GuiGraphics graphics, int x, int y, int width, int height, int radius, int color) {
        if (radius <= 0) {
            graphics.fill(x, y, x + width, y + height, color);
            return;
        }
        radius = Math.min(radius, Math.min(width, height) / 2);
        graphics.fill(x + radius, y, x + width - radius, y + height, color);
        graphics.fill(x, y + radius, x + width, y + height - radius, color);
        fillCircleQuarter(graphics, x + radius, y + radius, radius, color, 2);
        fillCircleQuarter(graphics, x + width - radius, y + radius, radius, color, 1);
        fillCircleQuarter(graphics, x + radius, y + height - radius, radius, color, 3);
        fillCircleQuarter(graphics, x + width - radius, y + height - radius, radius, color, 0);
    }

    private static void fillCircleQuarter(GuiGraphics graphics, int cx, int cy, int radius, int color, int quadrant) {
        for (int dy = 0; dy <= radius; dy++) {
            int dx = (int) Math.sqrt(radius * radius - dy * dy);
            switch (quadrant) {
                case 0 -> graphics.fill(cx, cy - dy, cx + dx, cy - dy + 1, color);
                case 1 -> graphics.fill(cx - dx, cy - dy, cx, cy - dy + 1, color);
                case 2 -> graphics.fill(cx, cy + dy, cx + dx, cy + dy + 1, color);
                case 3 -> graphics.fill(cx - dx, cy + dy, cx, cy + dy + 1, color);
            }
        }
    }

    public static void drawGlassPanel(GuiGraphics graphics, int x, int y, int width, int height, int radius, float opacity) {
        int bg = ColorUtil.withAlpha(ColorUtil.DARK, opacity * 0.85F);
        int border = ColorUtil.withAlpha(ColorUtil.ACCENT, opacity * 0.25F);
        fillRounded(graphics, x, y, width, height, radius, bg);
        drawRoundedBorder(graphics, x, y, width, height, radius, border);
    }

    public static void drawRoundedBorder(GuiGraphics graphics, int x, int y, int width, int height, int radius, int color) {
        graphics.fill(x + radius, y, x + width - radius, y + 1, color);
        graphics.fill(x + radius, y + height - 1, x + width - radius, y + height, color);
        graphics.fill(x, y + radius, x + 1, y + height - radius, color);
        graphics.fill(x + width - 1, y + radius, x + width, y + height - radius, color);
    }

    public static void drawGlow(GuiGraphics graphics, int x, int y, int width, int height, int radius, int color, float intensity) {
        for (int i = 3; i >= 1; i--) {
            int glowColor = ColorUtil.withAlpha(color, intensity * 0.08F * i);
            fillRounded(graphics, x - i, y - i, width + i * 2, height + i * 2, radius + i, glowColor);
        }
    }

    public static void drawShadow(GuiGraphics graphics, int x, int y, int width, int height, int radius) {
        fillRounded(graphics, x + 2, y + 3, width, height, radius, ColorUtil.withAlpha(0x000000, 0.35F));
    }

    public static void scissor(GuiGraphics graphics, int x, int y, int width, int height, Runnable draw) {
        graphics.enableScissor(x, y, x + width, y + height);
        draw.run();
        graphics.disableScissor();
    }

    public static int centeredX(int containerWidth, int elementWidth) {
        return (containerWidth - elementWidth) / 2;
    }

    public static float smoothStep(float edge0, float edge1, float x) {
        float t = MathUtil.clamp((x - edge0) / (edge1 - edge0), 0.0F, 1.0F);
        return t * t * (3.0F - 2.0F * t);
    }
}
