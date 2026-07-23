package com.blazemc.client.crosshair;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.HitResult;

public final class CrosshairRenderer {
    private static float attackAnim;

    private CrosshairRenderer() {}

    public static void render(GuiGraphics g) {
        if (!CrosshairManager.isEnabled()) return;
        Minecraft c = Minecraft.getInstance();
        if (c.options.hideGui || c.screen != null) return;
        if (!c.options.getCameraType().isFirstPerson()) return;

        int sw = c.getWindow().getGuiScaledWidth();
        int sh = c.getWindow().getGuiScaledHeight();
        int cx = sw / 2;
        int cy = sh / 2;

        int col = CrosshairManager.color();
        int size = CrosshairManager.size();
        int thick = CrosshairManager.thickness();
        int gap = CrosshairManager.gap();

        if (CrosshairManager.dynamic() && c.hitResult != null && c.hitResult.getType() == HitResult.Type.ENTITY) {
            col = 0xFFFF5555;
        }

        switch (CrosshairManager.style()) {
            case DOT -> drawDot(g, cx, cy, thick + 1, col);
            case CIRCLE -> drawCircle(g, cx, cy, size + gap, thick, col);
            default -> drawCross(g, cx, cy, size, thick, gap, col);
        }

        if (CrosshairManager.dot() && CrosshairManager.style() == CrosshairManager.Style.CROSS) {
            drawDot(g, cx, cy, thick, col);
        }
    }

    private static void drawCross(GuiGraphics g, int cx, int cy, int size, int thick, int gap, int col) {
        if (CrosshairManager.outline()) {
            int o = CrosshairManager.outlineColor();
            bar(g, cx - size - gap - 1, cy - thick / 2 - 1, size + 2, thick + 2, o);
            bar(g, cx + gap - 1, cy - thick / 2 - 1, size + 2, thick + 2, o);
            bar(g, cx - thick / 2 - 1, cy - size - gap - 1, thick + 2, size + 2, o);
            bar(g, cx - thick / 2 - 1, cy + gap - 1, thick + 2, size + 2, o);
        }
        bar(g, cx - size - gap, cy - thick / 2, size, thick, col);
        bar(g, cx + gap, cy - thick / 2, size, thick, col);
        bar(g, cx - thick / 2, cy - size - gap, thick, size, col);
        bar(g, cx - thick / 2, cy + gap, thick, size, col);
    }

    private static void drawDot(GuiGraphics g, int cx, int cy, int r, int col) {
        int d = r * 2;
        g.fill(cx - r, cy - r, cx + r, cy + r, col);
    }

    private static void drawCircle(GuiGraphics g, int cx, int cy, int radius, int thick, int col) {
        for (int dy = -radius; dy <= radius; dy++) {
            for (int dx = -radius; dx <= radius; dx++) {
                double dist = Math.sqrt(dx * dx + dy * dy);
                if (Math.abs(dist - radius) < thick * 0.6) {
                    g.fill(cx + dx, cy + dy, cx + dx + 1, cy + dy + 1, col);
                }
            }
        }
    }

    private static void bar(GuiGraphics g, int x, int y, int w, int h, int col) {
        g.fill(x, y, x + w, y + h, col);
    }
}
