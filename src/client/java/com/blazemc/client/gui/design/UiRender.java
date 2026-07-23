package com.blazemc.client.gui.design;

import com.blazemc.client.render.BlurRenderer;
import com.blazemc.client.render.RenderUtil;
import com.blazemc.client.util.ColorUtil;
import net.minecraft.client.gui.GuiGraphics;

public final class UiRender {
    private static int frame;

    private UiRender() {}

    public static void beginFrame(int f) {
        frame = f;
    }

    public static int frame() {
        return frame;
    }

    public static void fillBackdrop(GuiGraphics g, int w, int h) {
        BlurRenderer.renderBackdrop(g, w, h, 1.0F);
    }

    public static void dimWorld(GuiGraphics g, int w, int h, float strength) {
        g.fill(0, 0, w, h, ColorUtil.withAlpha(0xFF000000, strength * 0.45F));
    }

    public static void glassPanel(GuiGraphics g, int x, int y, int w, int h, float alpha) {
        RenderUtil.fillRounded(g, x, y, w, h, DesignTokens.RADIUS, DesignTokens.panel(alpha * 0.82F));
        thinBorder(g, x, y, w, h, DesignTokens.RADIUS, DesignTokens.border(alpha * 0.9F));
    }

    public static void fillGlass(GuiGraphics g, int x, int y, int w, int h, int radius, float alpha) {
        RenderUtil.fillRounded(g, x, y, w, h, radius, DesignTokens.panel(alpha * 0.82F));
        thinBorder(g, x, y, w, h, radius, DesignTokens.border(alpha * 0.85F));
    }

    public static void card(GuiGraphics g, int x, int y, int w, int h, float alpha) {
        RenderUtil.fillRounded(g, x, y, w, h, DesignTokens.RADIUS_SM, DesignTokens.card(alpha));
        thinBorder(g, x, y, w, h, DesignTokens.RADIUS_SM, DesignTokens.border(alpha * 0.85F));
    }

    public static void fillCard(GuiGraphics g, int x, int y, int w, int h, int radius, float alpha) {
        RenderUtil.fillRounded(g, x, y, w, h, radius, DesignTokens.card(alpha));
        thinBorder(g, x, y, w, h, radius, DesignTokens.border(alpha * 0.85F));
    }

    public static void hudPill(GuiGraphics g, int x, int y, int w, int h, float alpha) {
        RenderUtil.fillRounded(g, x, y, w, h, DesignTokens.RADIUS_SM, DesignTokens.card(alpha * 0.7F));
        thinBorder(g, x, y, w, h, DesignTokens.RADIUS_SM, DesignTokens.border(alpha * 0.5F));
    }

    public static void fillHudPill(GuiGraphics g, int x, int y, int w, int h, float alpha) {
        hudPill(g, x, y, w, h, alpha);
    }

    public static void thinBorder(GuiGraphics g, int x, int y, int w, int h, int r, int color) {
        RenderUtil.drawRoundedBorder(g, x, y, w, h, r, color);
    }

    public static void drawThinBorder(GuiGraphics g, int x, int y, int w, int h, int r, int color) {
        thinBorder(g, x, y, w, h, r, color);
    }

    public static void sidebarItem(GuiGraphics g, int x, int y, int w, int h, boolean selected) {
        int bg = selected ? DesignTokens.border(0.95F) : DesignTokens.card(0.35F);
        RenderUtil.fillRounded(g, x, y, w, h, DesignTokens.RADIUS_SM, bg);
    }
}
