package com.blazemc.client.render;

import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.util.ColorUtil;
import net.minecraft.client.gui.GuiGraphics;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public final class ParticleEngine {
    private static final List<Particle> PARTICLES = new ArrayList<>();
    private static final Random RANDOM = new Random();

    private ParticleEngine() {
    }

    public static void spawn(int x, int y, int width, int height, int count) {
        for (int i = 0; i < count; i++) {
            PARTICLES.add(new Particle(
                    x + RANDOM.nextFloat() * width,
                    y + RANDOM.nextFloat() * height,
                    (RANDOM.nextFloat() - 0.5F) * 0.4F,
                    -0.2F - RANDOM.nextFloat() * 0.6F,
                    20 + RANDOM.nextInt(40),
                    ColorUtil.withAlpha(ColorUtil.ACCENT, 0.2F + RANDOM.nextFloat() * 0.5F)
            ));
        }
    }

    public static void tick() {
        Iterator<Particle> it = PARTICLES.iterator();
        while (it.hasNext()) {
            Particle p = it.next();
            p.x += p.vx;
            p.y += p.vy;
            p.life--;
            if (p.life <= 0) it.remove();
        }
        if (PARTICLES.size() > 200) {
            PARTICLES.subList(0, PARTICLES.size() - 200).clear();
        }
    }

    public static void render(GuiGraphics graphics, int width, int height) {
        if (!BlazeConfig.getBoolean("general.enabled", true)) return;
        for (Particle p : PARTICLES) {
            float alpha = Math.max(0.0F, p.life / 60.0F);
            int color = ColorUtil.withAlpha(p.color, alpha * 0.6F);
            graphics.fill((int) p.x, (int) p.y, (int) p.x + 2, (int) p.y + 2, color);
        }
    }

    private static class Particle {
        float x, y, vx, vy;
        int life;
        int color;

        Particle(float x, float y, float vx, float vy, int life, int color) {
            this.x = x;
            this.y = y;
            this.vx = vx;
            this.vy = vy;
            this.life = life;
            this.color = color;
        }
    }
}
