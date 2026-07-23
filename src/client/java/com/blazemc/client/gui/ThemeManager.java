package com.blazemc.client.gui;

import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.util.ColorUtil;

public final class ThemeManager {
    public enum Preset {
        DEFAULT_GREEN("Default Green", 0xFF32D74B),
        EMERALD("Emerald", 0xFF50C878),
        BLUE("Blue", 0xFF0A84FF),
        PURPLE("Purple", 0xFFBF5AF2),
        RED("Red", 0xFFFF453A),
        ORANGE("Orange", 0xFFFF9F0A),
        WHITE("White", 0xFFF5F5F7);

        public final String label;
        public final int accent;

        Preset(String label, int accent) {
            this.label = label;
            this.accent = accent;
        }
    }

    private ThemeManager() {
    }

    public static int accent() {
        String custom = BlazeConfig.getString("theme.custom_color", "");
        if (!custom.isEmpty()) {
            try {
                return ColorUtil.fromHex(custom);
            } catch (Exception ignored) {
            }
        }
        return getPreset().accent;
    }

    public static int dark() {
        return 0xFF1A1A1A;
    }

    public static int darker() {
        return 0xFF0D0D0D;
    }

    public static int gray() {
        return 0xFF2A2A2A;
    }

    public static int lightGray() {
        return 0xFF3A3A3A;
    }

    public static int text() {
        return 0xFFE8E8E8;
    }

    public static int textMuted() {
        return 0xFF9A9A9A;
    }

    public static Preset getPreset() {
        String id = BlazeConfig.getString("theme.preset", Preset.DEFAULT_GREEN.name());
        try {
            return Preset.valueOf(id);
        } catch (IllegalArgumentException e) {
            return Preset.DEFAULT_GREEN;
        }
    }

    public static void setPreset(Preset preset) {
        BlazeConfig.set("theme.preset", preset.name());
        BlazeTheme.refresh();
    }

    public static void setCustomColor(String hex) {
        BlazeConfig.set("theme.custom_color", hex);
        BlazeTheme.refresh();
    }

    public static void clearCustomColor() {
        BlazeConfig.set("theme.custom_color", "");
        BlazeTheme.refresh();
    }
}
