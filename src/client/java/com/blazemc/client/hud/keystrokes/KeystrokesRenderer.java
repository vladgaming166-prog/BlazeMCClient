package com.blazemc.client.hud.keystrokes;

import com.blazemc.client.animation.AnimatedFloat;
import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.gui.BlazeTheme;
import com.blazemc.client.gui.ThemeManager;
import com.blazemc.client.render.BlurRenderer;
import com.blazemc.client.render.RenderUtil;
import com.blazemc.client.util.ColorUtil;
import com.blazemc.client.util.CpsTracker;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import org.lwjgl.glfw.GLFW;

public final class KeystrokesRenderer {
    private static final KeyBox W = new KeyBox("W", GLFW.GLFW_KEY_W);
    private static final KeyBox A = new KeyBox("A", GLFW.GLFW_KEY_A);
    private static final KeyBox S = new KeyBox("S", GLFW.GLFW_KEY_S);
    private static final KeyBox D = new KeyBox("D", GLFW.GLFW_KEY_D);
    private static final KeyBox SPACE = new KeyBox("___", GLFW.GLFW_KEY_SPACE);
    private static final KeyBox LMB = new KeyBox("LMB", -1);
    private static final KeyBox RMB = new KeyBox("RMB", -2);

    private KeystrokesRenderer() {
    }

    public static void initialize() {
    }

    public static void render(GuiGraphics graphics, DeltaTracker tickCounter) {
        if (!BlazeConfig.getBoolean("keystrokes.enabled", true)) return;
        Minecraft client = Minecraft.getInstance();
        if (client.player == null || client.isPaused()) return;

        int sw = client.getWindow().getGuiScaledWidth();
        float scale = BlazeConfig.getFloat("keystrokes.scale", 0.9F);
        float opacity = BlazeConfig.getFloat("keystrokes.opacity", 0.88F);
        int accent = ThemeManager.accent();
        float delta = tickCounter.getGameTimeDeltaTicks();

        int baseX = sw - Math.round(92 * scale) - 8;
        int baseY = 8;

        graphics.pose().pushMatrix();
        graphics.pose().translate(baseX, baseY);
        graphics.pose().scale(scale, scale);

        int key = 22;
        int gap = 3;
        int panelW = key * 3 + gap * 2 + 8;
        int panelH = key * 3 + gap * 2 + 36;

        if (BlazeConfig.getBoolean("keystrokes.blur", true)) {
            BlurRenderer.renderPanelBlur(graphics, -4, -4, panelW, panelH, 6);
        }
        RenderUtil.drawShadow(graphics, -4, -4, panelW, panelH, 6);
        RenderUtil.fillRounded(graphics, -4, -4, panelW, panelH, 6, ColorUtil.withAlpha(BlazeTheme.DARK, opacity * 0.5F));
        RenderUtil.drawRoundedBorder(graphics, -4, -4, panelW, panelH, 6, ColorUtil.withAlpha(accent, 0.2F * opacity));

        W.render(graphics, gap + key + 4, 4, key, key, accent, opacity, delta);
        A.render(graphics, 4, gap + key + 4, key, key, accent, opacity, delta);
        S.render(graphics, gap + key + 4, gap + key + 4, key, key, accent, opacity, delta);
        D.render(graphics, (gap + key) * 2 + key + 4, gap + key + 4, key, key, accent, opacity, delta);
        SPACE.render(graphics, 4, (gap + key) * 2 + key + 8, key * 3 + gap * 2, 14, accent, opacity, delta);
        LMB.render(graphics, 4, (gap + key) * 2 + key + 26, key + 8, 16, accent, opacity, delta);
        RMB.render(graphics, key + 16, (gap + key) * 2 + key + 26, key + 8, 16, accent, opacity, delta);

        if (BlazeConfig.getBoolean("keystrokes.show_cps", true)) {
            String cps = CpsTracker.getLeftCps() + " | " + CpsTracker.getRightCps() + " CPS";
            graphics.drawCenteredString(client.font, cps, panelW / 2 - 4, panelH - 14,
                    ColorUtil.withAlpha(BlazeTheme.TEXT_MUTED, opacity));
        }

        graphics.pose().popMatrix();
    }

    private static class KeyBox {
        private final String label;
        private final int keyCode;
        private final AnimatedFloat pressAnim = new AnimatedFloat(0, 18.0F);

        KeyBox(String label, int keyCode) {
            this.label = label;
            this.keyCode = keyCode;
        }

        void render(GuiGraphics graphics, int x, int y, int w, int h, int accent, float opacity, float delta) {
            Minecraft client = Minecraft.getInstance();
            boolean pressed = isPressed(client);
            pressAnim.setTarget(pressed ? 1.0F : 0.0F);
            pressAnim.update(delta * 0.06F);
            float p = pressAnim.get();

            int bg = ColorUtil.lerp(ColorUtil.withAlpha(BlazeTheme.GRAY, opacity * 0.85F),
                    ColorUtil.withAlpha(accent, opacity * 0.75F), p);
            if (p > 0.05F) {
                RenderUtil.drawGlow(graphics, x, y, w, h, 5, accent, p * 0.5F);
            }
            RenderUtil.fillRounded(graphics, x, y, w, h, 5, bg);
            RenderUtil.drawRoundedBorder(graphics, x, y, w, h, 5, ColorUtil.withAlpha(accent, 0.25F * opacity));

            float textScale = 1.0F - p * 0.06F;
            graphics.pose().pushMatrix();
            graphics.pose().translate(x + w / 2.0F, y + h / 2.0F - 3);
            graphics.pose().scale(textScale, textScale);
            graphics.drawCenteredString(client.font, label, 0, 0, ColorUtil.withAlpha(BlazeTheme.TEXT, opacity));
            graphics.pose().popMatrix();
        }

        private boolean isPressed(Minecraft client) {
            long window = client.getWindow().handle();
            if (keyCode == -1) return GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
            if (keyCode == -2) return GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_RIGHT) == GLFW.GLFW_PRESS;
            return GLFW.glfwGetKey(window, keyCode) == GLFW.GLFW_PRESS;
        }
    }
}
