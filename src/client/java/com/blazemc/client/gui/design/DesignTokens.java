package com.blazemc.client.gui.design;

import com.blazemc.client.util.ColorUtil;

/**
 * Monochrome premium design system — no accent colors, white on dark only.
 */
public final class DesignTokens {
    public static final int BG = 0xFF0F0F10;
    public static final int CARD = 0xFF17181B;
    public static final int BORDER = 0xFF26272B;
    public static final int TEXT = 0xFFFFFFFF;
    public static final int TEXT_SECONDARY = 0xFF9CA3AF;
    public static final int ACCENT = 0xFFFFFFFF;

    public static final int RADIUS_SM = 4;
    public static final int RADIUS_MD = 6;
    public static final int RADIUS_LG = 8;

    public static final int SPACE_XS = 4;
    public static final int SPACE_SM = 8;
    public static final int SPACE_MD = 12;
    public static final int SPACE_LG = 16;

    public static final int HUD_HEIGHT = 14;
    public static final int HUD_PAD_X = 6;
    public static final int HUD_RADIUS = 4;

    public static final float ANIM_FAST = 18.0F;
    public static final float ANIM_NORMAL = 14.0F;

    private DesignTokens() {
    }

    public static int card(float alpha) {
        return ColorUtil.withAlpha(CARD, alpha);
    }

    public static int border(float alpha) {
        return ColorUtil.withAlpha(BORDER, alpha);
    }

    public static int text(float alpha) {
        return ColorUtil.withAlpha(TEXT, alpha);
    }

    public static int textSecondary(float alpha) {
        return ColorUtil.withAlpha(TEXT_SECONDARY, alpha);
    }
}
