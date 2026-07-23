package com.blazemc.client.animation;

public final class Easing {
    private Easing() {
    }

    public static float clamp(float t) {
        return Math.max(0.0F, Math.min(1.0F, t));
    }

    public static float linear(float t) {
        return clamp(t);
    }

    /** Fast professional cubic-out — default for all UI. */
    public static float easeOutCubic(float t) {
        t = clamp(t);
        float inv = 1.0F - t;
        return 1.0F - inv * inv * inv;
    }

    public static float easeInOutCubic(float t) {
        t = clamp(t);
        return t < 0.5F ? 4.0F * t * t * t : 1.0F - (float) Math.pow(-2.0F * t + 2.0F, 3.0F) / 2.0F;
    }
}
