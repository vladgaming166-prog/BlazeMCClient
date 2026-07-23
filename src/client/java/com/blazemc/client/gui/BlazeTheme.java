package com.blazemc.client.gui;

import com.blazemc.client.gui.design.DesignTokens;

/** @deprecated Use {@link DesignTokens} directly. Kept for compile compatibility. */
public final class BlazeTheme {
    public static int ACCENT = DesignTokens.ACCENT;
    public static final int DARK = DesignTokens.CARD;
    public static final int DARKER = DesignTokens.BG;
    public static final int GRAY = DesignTokens.CARD;
    public static final int LIGHT_GRAY = DesignTokens.BORDER;
    public static final int TEXT = DesignTokens.TEXT;
    public static final int TEXT_MUTED = DesignTokens.TEXT_SECONDARY;

    public static final int CORNER_RADIUS = DesignTokens.RADIUS_LG;
    public static final int BUTTON_RADIUS = DesignTokens.RADIUS_MD;
    public static final int CARD_PADDING = DesignTokens.SPACE_MD;
    public static final int HUD_RADIUS = DesignTokens.HUD_RADIUS;

    private BlazeTheme() {
    }

    public static void refresh() {
        ACCENT = DesignTokens.ACCENT;
    }
}
