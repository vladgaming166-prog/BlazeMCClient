package com.blazemc.client.mods.impl;

import com.blazemc.client.mods.ModCategory;
import com.blazemc.client.mods.ModModule;

public final class ChatTweaksMod extends ModModule {
    public ChatTweaksMod() {
        super("chat_tweaks", "Chat Tweaks", "Improved chat formatting", ModCategory.UTILITY, true);
    }

    public static void onChatOpen() {
    }
}
