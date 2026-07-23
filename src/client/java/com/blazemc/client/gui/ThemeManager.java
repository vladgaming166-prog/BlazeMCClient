package com.blazemc.client.gui;

import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.gui.design.DesignTokens;

/**
 * Monochrome theme — accent is always white. Presets adjust card contrast only.
 */
public final class ThemeManager {
    public enum Preset {
        DARK("Dark", 0xFF17181B),
        CHARCOAL("Charcoal", 0xFF1C1D21),
        SLATE("Slate", 0xFF141518);

        public final String label;
        public final int card;

        Preset(String label, int card) {
            this.label = label;
            this.card = card;
        }
    }

    private ThemeManager() {
    }

    public static int accent() {
        return DesignTokens.ACCENT;
    }

    public static Preset getPreset() {
        String id = BlazeConfig.getString("theme.preset", Preset.DARK.name());
        try {
            return Preset.valueOf(id);
        } catch (IllegalArgumentException e) {
            return Preset.DARK;
        }
    }

    public static void setPreset(Preset preset) {
        BlazeConfig.set("theme.preset", preset.name());
        BlazeTheme.refresh();
    }

    public static void setCustomColor(String hex) {
        BlazeConfig.set("theme.custom_color", "");
    }

    public static void clearCustomColor() {
        BlazeConfig.set("theme.custom_color", "");
    }
}
