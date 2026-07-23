package com.blazemc.client.animation;

public final class Easing {
    private Easing() {
    }

    public static float linear(float t) {
        return clamp(t);
    }

    public static float easeOutCubic(float t) {
        t = clamp(t);
        float inv = 1.0F - t;
        return 1.0F - inv * inv * inv;
    }

    public static float easeInOutCubic(float t) {
        t = clamp(t);
        return t < 0.5F ? 4.0F * t * t * t : 1.0F - (float) Math.pow(-2.0F * t + 2.0F, 3.0F) / 2.0F;
    }

    public static float easeOutBack(float t) {
        t = clamp(t);
        float c1 = 1.70158F;
        float c3 = c1 + 1.0F;
        return 1.0F + c3 * (float) Math.pow(t - 1.0F, 3.0F) + c1 * (float) Math.pow(t - 1.0F, 2.0F);
    }

    public static float easeOutElastic(float t) {
        t = clamp(t);
        if (t == 0.0F || t == 1.0F) {
            return t;
        }
        return (float) (Math.pow(2.0, -10.0 * t) * Math.sin((t * 10.0 - 0.75) * (2.0 * Math.PI) / 3.0) + 1.0);
    }

    private static float clamp(float t) {
        return Math.max(0.0F, Math.min(1.0F, t));
    }
}
