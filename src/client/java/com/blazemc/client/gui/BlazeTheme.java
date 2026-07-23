package com.blazemc.client.gui;

import com.blazemc.client.util.ColorUtil;

/**
 * Live theme colors — always read through this or ThemeManager for recolor support.
 */
public final class BlazeTheme {
    public static int ACCENT = ThemeManager.accent();
    public static final int DARK = ThemeManager.dark();
    public static final int DARKER = ThemeManager.darker();
    public static final int GRAY = ThemeManager.gray();
    public static final int LIGHT_GRAY = ThemeManager.lightGray();
    public static final int TEXT = ThemeManager.text();
    public static final int TEXT_MUTED = ThemeManager.textMuted();

    public static final int CORNER_RADIUS = 8;
    public static final int BUTTON_RADIUS = 6;
    public static final int CARD_PADDING = 10;
    public static final int HUD_RADIUS = 5;

    private BlazeTheme() {
    }

    public static void refresh() {
        ACCENT = ThemeManager.accent();
    }

    public static int accent(float alpha) {
        return ColorUtil.withAlpha(ACCENT, alpha);
    }
}
