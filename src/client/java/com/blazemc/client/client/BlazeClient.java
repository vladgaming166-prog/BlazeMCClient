package com.blazemc.client.client;

import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.crosshair.CrosshairManager;
import com.blazemc.client.config.ProfileManager;
import com.blazemc.client.cosmetics.CosmeticsManager;
import com.blazemc.client.event.EventBus;
import com.blazemc.client.gui.NotificationManager;
import com.blazemc.client.gui.screen.BlazeClientGui;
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
    public static final String VERSION = "2.2.0";

    private static KeyMapping clientGuiKey;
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
        CrosshairManager.load();
        ModManager.initialize();
        HudManager.initialize();
        KeystrokesRenderer.initialize();
        CosmeticsManager.initialize();
        PerformanceManager.initialize();
        NotificationManager.initialize();

        clientGuiKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.blazemc.client_gui",
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyMapping.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            EventBus.tick();
            HudManager.tick();
            ModManager.tick();
            PerformanceManager.tick();
            NotificationManager.tick();
            BlazeConfig.autoSaveIfNeeded();

            while (clientGuiKey.consumeClick()) {
                openClientGui(client);
            }
        });

        HudRenderCallback.EVENT.register((context, tickDelta) -> {
            HudManager.render(context, tickDelta);
            KeystrokesRenderer.render(context, tickDelta);
        });

        NotificationManager.show("BlazeMC", "Ready");
    }

    public static void openClientGui(Minecraft client) {
        Screen current = client.screen;
        if (current instanceof BlazeClientGui) {
            client.setScreen(null);
            HudManager.setEditorMode(false);
            return;
        }
        HudManager.setEditorMode(true);
        client.setScreen(new BlazeClientGui(current));
    }

    public static KeyMapping getClientGuiKey() {
        return clientGuiKey;
    }
}
