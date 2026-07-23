package com.blazemc.client.util;

public final class ColorUtil {
    public static final int ACCENT = 0xFFFFFFFF;
    public static final int DARK = 0xFF1A1A1A;
    public static final int DARKER = 0xFF0D0D0D;
    public static final int GRAY = 0xFF2A2A2A;
    public static final int LIGHT_GRAY = 0xFF3A3A3A;
    public static final int TEXT = 0xFFE8E8E8;
    public static final int TEXT_MUTED = 0xFF9A9A9A;

    private ColorUtil() {
    }

    public static int withAlpha(int color, float alpha) {
        int a = Math.round(Math.max(0.0F, Math.min(1.0F, alpha)) * 255.0F);
        return (a << 24) | (color & 0x00FFFFFF);
    }

    public static int lerp(int from, int to, float t) {
        t = Math.max(0.0F, Math.min(1.0F, t));
        int a1 = (from >> 24) & 0xFF, r1 = (from >> 16) & 0xFF, g1 = (from >> 8) & 0xFF, b1 = from & 0xFF;
        int a2 = (to >> 24) & 0xFF, r2 = (to >> 16) & 0xFF, g2 = (to >> 8) & 0xFF, b2 = to & 0xFF;
        int a = (int) (a1 + (a2 - a1) * t);
        int r = (int) (r1 + (r2 - r1) * t);
        int g = (int) (g1 + (g2 - g1) * t);
        int b = (int) (b1 + (b2 - b1) * t);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    public static int fromHex(String hex) {
        String cleaned = hex.startsWith("#") ? hex.substring(1) : hex;
        if (cleaned.length() == 6) {
            cleaned = "FF" + cleaned;
        }
        return (int) Long.parseLong(cleaned, 16);
    }

    public static int multiplyBrightness(int color, float factor) {
        int a = (color >> 24) & 0xFF;
        int r = Math.min(255, Math.round(((color >> 16) & 0xFF) * factor));
        int g = Math.min(255, Math.round(((color >> 8) & 0xFF) * factor));
        int b = Math.min(255, Math.round((color & 0xFF) * factor));
        return (a << 24) | (r << 16) | (g << 8) | b;
    }
}
