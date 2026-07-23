package com.blazemc.client.gui;

import com.blazemc.client.animation.AnimatedFloat;
import com.blazemc.client.gui.design.DesignTokens;
import com.blazemc.client.gui.design.UiRender;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class NotificationManager {
    private static final List<Notification> LIST = new ArrayList<>();
    private static boolean hooked;

    private NotificationManager() {}

    public static void initialize() {
        if (hooked) return;
        hooked = true;
        HudRenderCallback.EVENT.register((g, t) -> render(g));
    }

    public static void show(String title, String msg) {
        LIST.add(0, new Notification(title, msg));
        while (LIST.size() > 4) LIST.remove(LIST.size() - 1);
    }

    public static void tick() {
        Iterator<Notification> it = LIST.iterator();
        while (it.hasNext()) {
            Notification n = it.next();
            n.tick();
            if (n.done()) it.remove();
        }
    }

    private static void render(GuiGraphics g) {
        Minecraft c = Minecraft.getInstance();
        if (c.options.hideGui) return;
        int sw = c.getWindow().getGuiScaledWidth();
        int y = 8;
        for (Notification n : LIST) {
            int w = 160, h = 32;
            int x = sw - w - 8 + (int) ((1 - n.slide.get()) * 24);
            UiRender.fillCard(g, x, y, w, h, DesignTokens.RADIUS_MD, n.fade.get() * 0.9F);
            g.drawString(c.font, n.title, x + 8, y + 6, DesignTokens.text(n.fade.get()));
            g.drawString(c.font, n.msg, x + 8, y + 18, DesignTokens.textSecondary(n.fade.get()));
            y += h + 6;
        }
    }

    private static final class Notification {
        final String title, msg;
        final AnimatedFloat slide = new AnimatedFloat(0, 16);
        final AnimatedFloat fade = new AnimatedFloat(0, 12);
        int age;

        Notification(String t, String m) { title = t; msg = m; }

        void tick() {
            slide.setTarget(1);
            slide.update(0.12F);
            fade.setTarget(age > 70 ? 0 : 1);
            fade.update(0.1F);
            age++;
        }

        boolean done() { return age > 100 && fade.get() < 0.02F; }
    }
}
