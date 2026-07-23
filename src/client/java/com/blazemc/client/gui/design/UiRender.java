package com.blazemc.client.gui.design;

import com.blazemc.client.render.RenderUtil;
import com.blazemc.client.util.ColorUtil;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Optimized UI drawing — minimal draw calls, no glow, thin borders only.
 */
public final class UiRender {
    private static int lastBlurFrame = -1;
    private static boolean blurDrawnThisFrame;

    private UiRender() {
    }

    public static void beginFrame(int frameId) {
        if (frameId != lastBlurFrame) {
            lastBlurFrame = frameId;
            blurDrawnThisFrame = false;
        }
    }

    public static void fillBackdrop(GuiGraphics g, int w, int h) {
        g.fill(0, 0, w, h, DesignTokens.BG);
        g.fillGradient(0, 0, w, h,
                ColorUtil.withAlpha(DesignTokens.BG, 0.92F),
                ColorUtil.withAlpha(0xFF0A0A0B, 0.98F));
    }

    public static void fillGlass(GuiGraphics g, int x, int y, int w, int h, int radius, float alpha) {
        RenderUtil.fillRounded(g, x, y, w, h, radius, DesignTokens.card(alpha * 0.88F));
        drawThinBorder(g, x, y, w, h, radius, DesignTokens.border(alpha * 0.9F));
    }

    public static void fillCard(GuiGraphics g, int x, int y, int w, int h, int radius, float alpha) {
        RenderUtil.fillRounded(g, x, y, w, h, radius, DesignTokens.card(alpha));
        drawThinBorder(g, x, y, w, h, radius, DesignTokens.border(alpha * 0.85F));
    }

    public static void fillHudPill(GuiGraphics g, int x, int y, int w, int h, float alpha) {
        RenderUtil.fillRounded(g, x, y, w, h, DesignTokens.HUD_RADIUS, DesignTokens.card(alpha * 0.72F));
        drawThinBorder(g, x, y, w, h, DesignTokens.HUD_RADIUS, DesignTokens.border(alpha * 0.55F));
    }

    public static void drawThinBorder(GuiGraphics g, int x, int y, int w, int h, int radius, int color) {
        RenderUtil.drawRoundedBorder(g, x, y, w, h, radius, color);
    }

    public static void fillSidebarItem(GuiGraphics g, int x, int y, int w, int h, boolean selected, float hover) {
        int bg = selected
                ? ColorUtil.withAlpha(DesignTokens.BORDER, 0.95F)
                : ColorUtil.withAlpha(DesignTokens.CARD, 0.4F + hover * 0.35F);
        RenderUtil.fillRounded(g, x, y, w, h, DesignTokens.RADIUS_SM, bg);
        if (selected) {
            g.fill(x, y + 2, x + 2, y + h - 2, DesignTokens.ACCENT);
        }
    }
}
