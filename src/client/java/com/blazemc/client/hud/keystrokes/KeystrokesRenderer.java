package com.blazemc.client.hud.keystrokes;

import com.blazemc.client.animation.AnimatedFloat;
import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.gui.design.DesignTokens;
import com.blazemc.client.gui.design.UiRender;
import com.blazemc.client.performance.RenderCache;
import com.blazemc.client.util.ColorUtil;
import com.blazemc.client.util.CpsTracker;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import org.lwjgl.glfw.GLFW;

public final class KeystrokesRenderer {
    private static final KeyBox W = new KeyBox('W', GLFW.GLFW_KEY_W);
    private static final KeyBox A = new KeyBox('A', GLFW.GLFW_KEY_A);
    private static final KeyBox S = new KeyBox('S', GLFW.GLFW_KEY_S);
    private static final KeyBox D = new KeyBox('D', GLFW.GLFW_KEY_D);
    private static final KeyBox SPACE = new KeyBox(' ', GLFW.GLFW_KEY_SPACE);
    private static final KeyBox LMB = new KeyBox('L', -1);
    private static final KeyBox RMB = new KeyBox('R', -2);

    private KeystrokesRenderer() {}

    public static void initialize() {}

    public static void render(GuiGraphics g, DeltaTracker tick) {
        if (!BlazeConfig.getBoolean("keystrokes.enabled", true)) return;
        Minecraft c = Minecraft.getInstance();
        if (c.player == null || c.isPaused()) return;

        float scale = BlazeConfig.getFloat("keystrokes.scale", 0.75F);
        float opacity = BlazeConfig.getFloat("keystrokes.opacity", 0.9F);
        int sw = c.getWindow().getGuiScaledWidth();
        int ox = sw - Math.round(58 * scale) - 6;
        int oy = 6;
        float delta = tick.getGameTimeDeltaTicks();

        g.pose().pushMatrix();
        g.pose().translate(ox, oy);
        g.pose().scale(scale, scale);

        int k = 16, gap = 2;
        int pw = k * 3 + gap * 2 + 8;
        int ph = k * 2 + gap + 22;
        UiRender.fillHudPill(g, 0, 0, pw, ph, opacity);

        W.render(g, gap + k + 4, 4, k, k, opacity, delta);
        A.render(g, 4, gap + k + 4, k, k, opacity, delta);
        S.render(g, gap + k + 4, gap + k + 4, k, k, opacity, delta);
        D.render(g, (gap + k) * 2 + k + 4, gap + k + 4, k, k, opacity, delta);
        SPACE.render(g, 4, (gap + k) * 2 + k + 6, k * 3 + gap * 2, 10, opacity, delta);
        LMB.render(g, 4, (gap + k) * 2 + k + 18, k + 4, 12, opacity, delta);
        RMB.render(g, k + 12, (gap + k) * 2 + k + 18, k + 4, 12, opacity, delta);

        if (BlazeConfig.getBoolean("keystrokes.show_cps", true)) {
            String cps = RenderCache.get("ks:cps", () ->
                    CpsTracker.getLeftCps() + " · " + CpsTracker.getRightCps());
            g.drawCenteredString(c.font, cps, pw / 2, ph - 9, DesignTokens.textSecondary(opacity));
        }
        g.pose().popMatrix();
    }

    private static final class KeyBox {
        private final char label;
        private final int key;
        private final AnimatedFloat press = new AnimatedFloat(0, 20.0F);

        KeyBox(char label, int key) {
            this.label = label;
            this.key = key;
        }

        void render(GuiGraphics g, int x, int y, int w, int h, float opacity, float delta) {
            boolean down = pressed();
            press.setTarget(down ? 1.0F : 0.0F);
            press.update(delta * 0.08F);
            float p = press.get();
            int bg = ColorUtil.lerp(DesignTokens.card(opacity * 0.5F),
                    DesignTokens.border(opacity * 0.85F), p);
            com.blazemc.client.render.RenderUtil.fillRounded(g, x, y, w, h, 3, bg);
            UiRender.drawThinBorder(g, x, y, w, h, 3, DesignTokens.border(opacity * 0.6F));
            String s = label == ' ' ? "" : String.valueOf(label);
            if (!s.isEmpty()) {
                g.drawCenteredString(Minecraft.getInstance().font, s, x + w / 2, y + 4,
                        DesignTokens.text(opacity));
            }
        }

        private boolean pressed() {
            long win = Minecraft.getInstance().getWindow().handle();
            if (key == -1) return GLFW.glfwGetMouseButton(win, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
            if (key == -2) return GLFW.glfwGetMouseButton(win, GLFW.GLFW_MOUSE_BUTTON_RIGHT) == GLFW.GLFW_PRESS;
            return GLFW.glfwGetKey(win, key) == GLFW.GLFW_PRESS;
        }
    }
}
