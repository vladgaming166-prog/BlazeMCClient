package com.blazemc.client.hud;

import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.gui.BlazeTheme;
import com.blazemc.client.hud.elements.*;
import com.blazemc.client.render.RenderUtil;
import com.blazemc.client.util.ColorUtil;
import com.blazemc.client.util.MathUtil;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class HudManager {
    private static final List<HudElement> ELEMENTS = new ArrayList<>();
    private static HudElement dragging;
    private static double lastMouseX, lastMouseY;
    private static boolean editorMode;
    private static boolean resizing;
    private static Path hudFile;

    private HudManager() {
    }

    public static void initialize() {
        hudFile = FabricLoader.getInstance().getConfigDir().resolve("blazemc").resolve("hud.json");

        ELEMENTS.clear();
        ELEMENTS.add(new FpsHudElement());
        ELEMENTS.add(new CpsHudElement());
        ELEMENTS.add(new PingHudElement());
        ELEMENTS.add(new CoordinatesHudElement());
        ELEMENTS.add(new DirectionHudElement());
        ELEMENTS.add(new ClockHudElement());
        ELEMENTS.add(new ArmorStatusHudElement());
        ELEMENTS.add(new PotionEffectsHudElement());
        ELEMENTS.add(new SpeedHudElement());
        ELEMENTS.add(new BiomeHudElement());
        ELEMENTS.add(new ReachDisplayHudElement());
        ELEMENTS.add(new ComboCounterHudElement());
        ELEMENTS.add(new SessionTimeHudElement());
        ELEMENTS.add(new ServerIpHudElement());
        ELEMENTS.add(new MemoryUsageHudElement());

        load();
    }

    public static void tick() {
        for (HudElement element : ELEMENTS) {
            element.tick();
        }
        if (editorMode && BlazeConfig.getBoolean("general.auto_save", true)) {
            save();
        }
    }

    public static void render(GuiGraphics graphics, DeltaTracker tickCounter) {
        if (!BlazeConfig.getBoolean("hud.enabled", true)) return;
        float delta = tickCounter.getGameTimeDeltaTicks();

        for (HudElement element : ELEMENTS) {
            if (element.isEnabled()) {
                element.render(graphics, delta);
            }
        }

        if (editorMode) {
            renderEditorOverlay(graphics);
        }
    }

    private static void renderEditorOverlay(GuiGraphics graphics) {
        Minecraft client = Minecraft.getInstance();
        int sw = client.getWindow().getGuiScaledWidth();
        RenderUtil.drawGlassPanel(graphics, sw / 2 - 80, 6, 160, 22, 6, 0.8F);
        graphics.drawCenteredString(client.font, "HUD Editor — drag & resize", sw / 2, 12, BlazeTheme.ACCENT);

        for (HudElement element : ELEMENTS) {
            if (!element.isEnabled()) continue;
            int outline = ColorUtil.withAlpha(BlazeTheme.ACCENT, 0.5F);
            RenderUtil.drawRoundedBorder(graphics, element.getX() - 1, element.getY() - 1,
                    element.getWidth() + 2, element.getHeight() + 2, 4, outline);
            RenderUtil.fillRounded(graphics, element.getX() + element.getWidth() - 6,
                    element.getY() + element.getHeight() - 6, 6, 6, 2, BlazeTheme.ACCENT);
        }
    }

    public static void toggleEditor() {
        editorMode = !editorMode;
        BlazeConfig.set("hud.editor_mode", editorMode);
        if (!editorMode) save();
    }

    public static boolean isEditorMode() {
        return editorMode;
    }

    public static boolean handleMouseClick(double mx, double my, int button) {
        if (!editorMode) return false;
        for (int i = ELEMENTS.size() - 1; i >= 0; i--) {
            HudElement el = ELEMENTS.get(i);
            if (el.isEnabled() && MathUtil.inRect(mx, my, el.getX() + el.getWidth() - 8,
                    el.getY() + el.getHeight() - 8, 8, 8)) {
                resizing = true;
                dragging = el;
                lastMouseX = mx;
                lastMouseY = my;
                return true;
            }
            if (el.mouseClicked(mx, my, button, true)) {
                dragging = el;
                lastMouseX = mx;
                lastMouseY = my;
                return true;
            }
        }
        return false;
    }

    public static boolean handleMouseDrag(double mx, double my) {
        if (!editorMode || dragging == null) return false;
        double dx = mx - lastMouseX;
        double dy = my - lastMouseY;
        if (resizing) {
            dragging.resize((int) dx, (int) dy);
        } else {
            dragging.drag(mx, my, dx, dy, true);
        }
        lastMouseX = mx;
        lastMouseY = my;
        return true;
    }

    public static void handleMouseRelease() {
        dragging = null;
        resizing = false;
        save();
    }

    public static List<HudElement> getElements() {
        return List.copyOf(ELEMENTS);
    }

    public static void save() {
        try {
            Files.createDirectories(hudFile.getParent());
            JsonObject root = new JsonObject();
            JsonArray arr = new JsonArray();
            for (HudElement el : ELEMENTS) arr.add(el.toJson());
            root.add("elements", arr);
            Files.writeString(hudFile, arr.toString(), StandardCharsets.UTF_8);
            Files.writeString(hudFile, root.toString(), StandardCharsets.UTF_8);
        } catch (IOException ignored) {
        }
    }

    public static void load() {
        if (!Files.exists(hudFile)) return;
        try {
            JsonObject root = JsonParser.parseString(Files.readString(hudFile, StandardCharsets.UTF_8)).getAsJsonObject();
            if (!root.has("elements")) return;
            JsonArray arr = root.getAsJsonArray("elements");
            for (int i = 0; i < arr.size(); i++) {
                JsonObject obj = arr.get(i).getAsJsonObject();
                String id = obj.get("id").getAsString();
                findElement(id).ifPresent(el -> el.fromJson(obj));
            }
        } catch (IOException ignored) {
        }
    }

    private static Optional<HudElement> findElement(String id) {
        return ELEMENTS.stream().filter(e -> e.getId().equals(id)).findFirst();
    }
}
