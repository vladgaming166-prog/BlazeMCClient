package com.blazemc.client.client;

import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.config.ProfileManager;
import com.blazemc.client.cosmetics.CosmeticsManager;
import com.blazemc.client.event.EventBus;
import com.blazemc.client.gui.screen.BlazeMainMenuScreen;
import com.blazemc.client.hud.HudManager;
import com.blazemc.client.hud.keystrokes.KeystrokesRenderer;
import com.blazemc.client.mods.ModManager;
import com.blazemc.client.performance.PerformanceManager;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import org.lwjgl.glfw.GLFW;

public final class BlazeClient {
    public static final String MOD_ID = "blazemc";
    public static final String NAME = "BlazeMC Client";
    public static final String VERSION = "1.0.0";

    private static KeyMapping hudEditorKey;
    private static KeyMapping settingsKey;
    private static boolean initialized;

    private BlazeClient() {
    }

    public static void initialize() {
        if (initialized) {
            return;
        }
        initialized = true;

        BlazeConfig.load();
        ProfileManager.load();
        ModManager.initialize();
        HudManager.initialize();
        KeystrokesRenderer.initialize();
        CosmeticsManager.initialize();
        PerformanceManager.initialize();

        hudEditorKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.blazemc.hud_editor",
                GLFW.GLFW_KEY_H,
                KeyMapping.Category.MISC
        ));
        settingsKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.blazemc.settings",
                GLFW.GLFW_KEY_O,
                KeyMapping.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            EventBus.tick();
            HudManager.tick();
            ModManager.tick();
            PerformanceManager.tick();
            BlazeConfig.autoSaveIfNeeded();

            while (hudEditorKey.consumeClick()) {
                HudManager.toggleEditor();
            }
            while (settingsKey.consumeClick()) {
                openSettings(client);
            }
        });

        HudRenderCallback.EVENT.register((context, tickDelta) -> {
            HudManager.render(context, tickDelta);
            KeystrokesRenderer.render(context, tickDelta);
        });
    }

    public static void openSettings(Minecraft client) {
        Screen current = client.screen;
        if (current instanceof BlazeMainMenuScreen || current == null) {
            client.setScreen(new com.blazemc.client.gui.screen.BlazeSettingsScreen(current));
        } else {
            client.setScreen(new com.blazemc.client.gui.screen.BlazeSettingsScreen(current));
        }
    }

    public static KeyMapping getHudEditorKey() {
        return hudEditorKey;
    }

    public static KeyMapping getSettingsKey() {
        return settingsKey;
    }
}
