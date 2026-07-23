package com.blazemc.client.network;

import com.blazemc.client.config.BlazeConfig;

public final class DiscordBridge {
    private DiscordBridge() {
    }

    public static String getInviteUrl() {
        return BlazeConfig.getString("general.discord_url", "https://discord.gg/blazemc");
    }

    public static void updatePresence(String details, String state) {
        // Offline-safe no-op: rich presence can be wired to a native Discord SDK in a desktop build.
    }
}
