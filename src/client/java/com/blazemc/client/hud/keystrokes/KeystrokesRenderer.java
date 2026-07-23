package com.blazemc.client.hud.keystrokes;

import com.blazemc.client.animation.AnimatedFloat;
import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.gui.BlazeTheme;
import com.blazemc.client.render.RenderUtil;
import com.blazemc.client.util.ColorUtil;
import com.blazemc.client.util.CpsTracker;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import org.lwjgl.glfw.GLFW;

public final class KeystrokesRenderer {
    private static int x = 10;
    private static int y = 120;
    private static final KeyBox W = new KeyBox("W", GLFW.GLFW_KEY_W);
    private static final KeyBox A = new KeyBox("A", GLFW.GLFW_KEY_A);
    private static final KeyBox S = new KeyBox("S", GLFW.GLFW_KEY_S);
    private static final KeyBox D = new KeyBox("D", GLFW.GLFW_KEY_D);
    private static final KeyBox SPACE = new KeyBox("SPACE", GLFW.GLFW_KEY_SPACE);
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

        float scale = BlazeConfig.getFloat("keystrokes.scale", 1.0F);
        float opacity = BlazeConfig.getFloat("keystrokes.opacity", 0.85F);
        int accent = ColorUtil.fromHex(BlazeConfig.getString("keystrokes.color", "#32D74B"));
        boolean blur = BlazeConfig.getBoolean("keystrokes.blur", true);
        boolean rounded = BlazeConfig.getBoolean("keystrokes.rounded", true);
        float delta = tickCounter.getGameTimeDeltaTicks();

        graphics.pose().pushMatrix();
        graphics.pose().translate(x, y);
        graphics.pose().scale(scale, scale);

        int keySize = 28;
        int gap = 4;
        W.render(graphics, gap + keySize, 0, keySize, keySize, accent, opacity, rounded, delta);
        A.render(graphics, 0, gap + keySize, keySize, keySize, accent, opacity, rounded, delta);
        S.render(graphics, gap + keySize, gap + keySize, keySize, keySize, accent, opacity, rounded, delta);
        D.render(graphics, (gap + keySize) * 2, gap + keySize, keySize, keySize, accent, opacity, rounded, delta);
        SPACE.render(graphics, 0, (gap + keySize) * 2 + 4, keySize * 3 + gap * 2, 18, accent, opacity, rounded, delta);
        LMB.render(graphics, 0, (gap + keySize) * 2 + 28, keySize + 10, 22, accent, opacity, rounded, delta);
        RMB.render(graphics, keySize + 14, (gap + keySize) * 2 + 28, keySize + 10, 22, accent, opacity, rounded, delta);

        if (BlazeConfig.getBoolean("keystrokes.show_cps", true)) {
            String cps = "CPS " + CpsTracker.getLeftCps() + " | " + CpsTracker.getRightCps();
            graphics.drawString(client.font, cps, 0, (gap + keySize) * 2 + 54,
                    ColorUtil.withAlpha(BlazeTheme.TEXT, opacity));
        }

        graphics.pose().popMatrix();
    }

    private static class KeyBox {
        private final String label;
        private final int keyCode;
        private final AnimatedFloat pressAnim = new AnimatedFloat(0, 15.0F);

        KeyBox(String label, int keyCode) {
            this.label = label;
            this.keyCode = keyCode;
        }

        void render(GuiGraphics graphics, int x, int y, int w, int h, int accent, float opacity, boolean rounded, float delta) {
            Minecraft client = Minecraft.getInstance();
            boolean pressed = isPressed(client);
            pressAnim.setTarget(pressed ? 1.0F : 0.0F);
            pressAnim.update(delta * 0.05F);

            int bg = ColorUtil.lerp(ColorUtil.withAlpha(BlazeTheme.GRAY, opacity),
                    ColorUtil.withAlpha(accent, opacity * 0.7F), pressAnim.get());
            if (rounded) RenderUtil.fillRounded(graphics, x, y, w, h, 6, bg);
            else graphics.fill(x, y, x + w, y + h, bg);

            float textScale = 1.0F - pressAnim.get() * 0.08F;
            graphics.pose().pushMatrix();
            graphics.pose().translate(x + w / 2.0F, y + h / 2.0F - 4);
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
