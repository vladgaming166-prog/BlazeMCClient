package com.blazemc.client.gui.design;

import com.blazemc.client.util.ColorUtil;

/** Premium glass design tokens — commercial client aesthetic. */
public final class DesignTokens {
    public static final int BG = 0xFF090909;
    public static final int PANEL = 0xFF121212;
    public static final int CARD = 0xFF181818;
    public static final int BORDER = 0xFF2A2A2A;
    public static final int TEXT = 0xFFFFFFFF;
    public static final int TEXT_SECONDARY = 0xFF9CA3AF;
    public static final int ACCENT = TEXT;
    public static final int OVERLAY_DIM = 0x99000000;

    public static final int RADIUS = 8;
    public static final int RADIUS_SM = 4;
    public static final int RADIUS_MD = 6;
    public static final int RADIUS_LG = 10;
    public static final int HUD_RADIUS = 4;

    public static final int BTN_H = 22;
    public static final int BTN_W = 120;
    public static final int GAP = 8;
    public static final int SPACE_MD = 12;

    public static final int HUD_H = 13;
    public static final int HUD_HEIGHT = 13;
    public static final int HUD_PAD = 5;
    public static final int HUD_PAD_X = 5;

    public static final float ANIM = 16.0F;
    public static final float ANIM_FAST = 18.0F;
    public static final float ANIM_NORMAL = 12.0F;

    private DesignTokens() {}

    public static int panel(float a) { return ColorUtil.withAlpha(PANEL, a); }
    public static int card(float a) { return ColorUtil.withAlpha(CARD, a); }
    public static int border(float a) { return ColorUtil.withAlpha(BORDER, a); }
    public static int text(float a) { return ColorUtil.withAlpha(TEXT, a); }
    public static int textMuted(float a) { return ColorUtil.withAlpha(TEXT_SECONDARY, a); }
    public static int textSecondary(float a) { return textMuted(a); }
}
