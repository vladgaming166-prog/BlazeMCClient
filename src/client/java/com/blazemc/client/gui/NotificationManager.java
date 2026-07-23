package com.blazemc.client.gui;

import com.blazemc.client.animation.AnimatedFloat;
import com.blazemc.client.render.RenderUtil;
import com.blazemc.client.util.ColorUtil;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class NotificationManager {
    private static final List<Notification> NOTIFICATIONS = new ArrayList<>();
    private static boolean hooked;

    private NotificationManager() {
    }

    public static void initialize() {
        if (hooked) return;
        hooked = true;
        HudRenderCallback.EVENT.register((graphics, tick) -> render(graphics));
    }

    public static void show(String title, String message) {
        NOTIFICATIONS.add(0, new Notification(title, message));
        while (NOTIFICATIONS.size() > 5) {
            NOTIFICATIONS.remove(NOTIFICATIONS.size() - 1);
        }
    }

    public static void tick() {
        Iterator<Notification> it = NOTIFICATIONS.iterator();
        while (it.hasNext()) {
            Notification n = it.next();
            n.tick();
            if (n.isExpired()) it.remove();
        }
    }

    private static void render(GuiGraphics graphics) {
        Minecraft client = Minecraft.getInstance();
        if (client.options.hideGui) return;
        int sw = client.getWindow().getGuiScaledWidth();
        int y = 8;
        for (Notification n : NOTIFICATIONS) {
            int w = 180;
            int h = 36;
            int x = sw - w - 8 + (int) ((1.0F - n.slide.get()) * (w + 16));
            float alpha = n.fade.get();
            RenderUtil.drawShadow(graphics, x, y, w, h, 6);
            RenderUtil.drawGlassPanel(graphics, x, y, w, h, 6, 0.75F * alpha);
            RenderUtil.drawRoundedBorder(graphics, x, y, w, h, 6, ColorUtil.withAlpha(BlazeTheme.ACCENT, 0.35F * alpha));
            graphics.drawString(client.font, n.title, x + 8, y + 6, ColorUtil.withAlpha(BlazeTheme.ACCENT, alpha));
            graphics.drawString(client.font, n.message, x + 8, y + 20, ColorUtil.withAlpha(BlazeTheme.TEXT_MUTED, alpha));
            y += h + 6;
        }
    }

    private static final class Notification {
        final String title;
        final String message;
        final AnimatedFloat slide = new AnimatedFloat(0, 14.0F);
        final AnimatedFloat fade = new AnimatedFloat(0, 8.0F);
        int age;

        Notification(String title, String message) {
            this.title = title;
            this.message = message;
            slide.setInstant(0);
            fade.setInstant(0);
        }

        void tick() {
            slide.setTarget(1.0F);
            slide.update(0.08F);
            fade.setTarget(age > 80 ? 0.0F : 1.0F);
            fade.update(0.06F);
            age++;
        }

        boolean isExpired() {
            return age > 120 && fade.get() < 0.02F;
        }
    }
}
