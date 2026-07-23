package com.blazemc.client.util;

import net.minecraft.client.Minecraft;

public final class SessionTracker {
    private static long sessionStart = System.currentTimeMillis();
    private static int comboCount;

    private SessionTracker() {
    }

    public static void resetSession() {
        sessionStart = System.currentTimeMillis();
        comboCount = 0;
    }

    public static long getSessionMillis() {
        return System.currentTimeMillis() - sessionStart;
    }

    public static String getFormattedSessionTime() {
        long seconds = getSessionMillis() / 1000L;
        long h = seconds / 3600L;
        long m = (seconds % 3600L) / 60L;
        long s = seconds % 60L;
        if (h > 0) return String.format("%d:%02d:%02d", h, m, s);
        return String.format("%02d:%02d", m, s);
    }

    public static void registerHit() {
        comboCount++;
    }

    public static void resetCombo() {
        comboCount = 0;
    }

    public static int getCombo() {
        return comboCount;
    }

    public static String getServerIp() {
        Minecraft client = Minecraft.getInstance();
        if (client.getCurrentServer() != null) {
            return client.getCurrentServer().ip;
        }
        return client.hasSingleplayerServer() ? "Singleplayer" : "Main Menu";
    }
}
