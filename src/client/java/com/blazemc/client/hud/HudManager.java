package com.blazemc.client.hud;

import com.blazemc.client.animation.AnimatedFloat;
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
    private static String activeLayout = "default";

    private HudManager() {
    }

    public static void initialize() {
        hudFile = FabricLoader.getInstance().getConfigDir().resolve("blazemc").resolve("hud.json");

        ELEMENTS.clear();
        ELEMENTS.add(new FpsHudElement(false));
        ELEMENTS.add(new CpsHudElement(false));
        ELEMENTS.add(new PingHudElement(true));
        ELEMENTS.add(new CoordinatesHudElement(false));
        ELEMENTS.add(new DirectionHudElement(false));
        ELEMENTS.add(new ClockHudElement(false));
        ELEMENTS.add(new ArmorStatusHudElement(false));
        ELEMENTS.add(new PotionEffectsHudElement(false));
        ELEMENTS.add(new SpeedHudElement(false));
        ELEMENTS.add(new BiomeHudElement(false));
        ELEMENTS.add(new ReachDisplayHudElement(false));
        ELEMENTS.add(new ComboCounterHudElement(true));
        ELEMENTS.add(new SessionTimeHudElement(false));
        ELEMENTS.add(new ServerIpHudElement(false));
        ELEMENTS.add(new MemoryUsageHudElement(false));

        applyDefaultPositions();
        load();
    }

    private static void applyDefaultPositions() {
        findElement("ping").ifPresent(e -> { e.setPosition(4, 4); e.resizeTo(58, 16); });
        findElement("combo").ifPresent(e -> { e.setPosition(4, 24); e.resizeTo(64, 16); });
    }

    public static void tick() {
        for (HudElement element : ELEMENTS) {
            element.tick();
        }
        if (BlazeConfig.getBoolean("general.auto_save", true)) {
            if (editorMode || dragging != null) save();
        }
    }

    public static void render(GuiGraphics graphics, DeltaTracker tickCounter) {
        if (!BlazeConfig.getBoolean("hud.enabled", true)) return;
        float delta = tickCounter.getGameTimeDeltaTicks();

        if (editorMode && BlazeConfig.getBoolean("hud.grid_overlay", true)) {
            renderGrid(graphics);
        }

        for (HudElement element : ELEMENTS) {
            if (element.isEnabled()) {
                element.render(graphics, delta);
            }
        }

        if (editorMode) {
            renderEditorOverlay(graphics);
        }
    }

    private static void renderGrid(GuiGraphics graphics) {
        Minecraft client = Minecraft.getInstance();
        int sw = client.getWindow().getGuiScaledWidth();
        int sh = client.getWindow().getGuiScaledHeight();
        int grid = BlazeConfig.getInt("hud.grid_size", 8);
        int color = ColorUtil.withAlpha(BlazeTheme.ACCENT, 0.06F);
        for (int x = 0; x < sw; x += grid) {
            graphics.fill(x, 0, x + 1, sh, color);
        }
        for (int y = 0; y < sh; y += grid) {
            graphics.fill(0, y, sw, y + 1, color);
        }
    }

    private static void renderEditorOverlay(GuiGraphics graphics) {
        Minecraft client = Minecraft.getInstance();
        int sw = client.getWindow().getGuiScaledWidth();
        RenderUtil.drawGlassPanel(graphics, sw / 2 - 90, 4, 180, 18, 5, 0.85F);
        graphics.drawCenteredString(client.font, "HUD Editor — drag corners to resize", sw / 2, 9, BlazeTheme.ACCENT);

        for (HudElement element : ELEMENTS) {
            if (!element.isEnabled()) continue;
            int outline = ColorUtil.withAlpha(BlazeTheme.ACCENT, 0.55F);
            RenderUtil.drawRoundedBorder(graphics, element.getX() - 1, element.getY() - 1,
                    element.getWidth() + 2, element.getHeight() + 2, BlazeTheme.HUD_RADIUS, outline);
            RenderUtil.fillRounded(graphics, element.getX() + element.getWidth() - 5,
                    element.getY() + element.getHeight() - 5, 5, 5, 2, BlazeTheme.ACCENT);
        }
    }

    public static void setEditorMode(boolean mode) {
        editorMode = mode;
        BlazeConfig.set("hud.editor_mode", mode);
        if (!mode) save();
    }

    public static boolean isEditorMode() {
        return editorMode;
    }

    public static boolean handleMouseClick(double mx, double my, int button) {
        if (!editorMode) return false;
        for (int i = ELEMENTS.size() - 1; i >= 0; i--) {
            HudElement el = ELEMENTS.get(i);
            if (!el.isEnabled()) continue;
            if (MathUtil.inRect(mx, my, el.getX() + el.getWidth() - 6,
                    el.getY() + el.getHeight() - 6, 6, 6)) {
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
        if (resizing) dragging.resize((int) dx, (int) dy);
        else dragging.drag(mx, my, dx, dy, true);
        lastMouseX = mx;
        lastMouseY = my;
        return true;
    }

    public static void handleMouseRelease() {
        dragging = null;
        resizing = false;
        save();
    }

    public static void resetLayout() {
        for (HudElement el : ELEMENTS) {
            el.setEnabled(el.getId().equals("ping") || el.getId().equals("combo"));
        }
        applyDefaultPositions();
        save();
    }

    public static void exportLayout() {
        try {
            Path out = FabricLoader.getInstance().getConfigDir().resolve("blazemc").resolve("hud_export.json");
            saveTo(out);
        } catch (IOException ignored) {
        }
    }

    public static void importLayout() {
        try {
            Path in = FabricLoader.getInstance().getConfigDir().resolve("blazemc").resolve("hud_export.json");
            if (Files.exists(in)) loadFrom(in);
        } catch (IOException ignored) {
        }
    }

    public static List<HudElement> getElements() {
        return List.copyOf(ELEMENTS);
    }

    public static void save() {
        try {
            saveTo(hudFile);
        } catch (IOException ignored) {
        }
    }

    private static void saveTo(Path file) throws IOException {
        Files.createDirectories(file.getParent());
        JsonObject root = new JsonObject();
        root.addProperty("layout", activeLayout);
        JsonArray arr = new JsonArray();
        for (HudElement el : ELEMENTS) arr.add(el.toJson());
        root.add("elements", arr);
        Files.writeString(file, root.toString(), StandardCharsets.UTF_8);
    }

    public static void load() {
        if (!Files.exists(hudFile)) return;
        try {
            loadFrom(hudFile);
        } catch (IOException ignored) {
        }
    }

    private static void loadFrom(Path file) throws IOException {
        JsonObject root = JsonParser.parseString(Files.readString(file, StandardCharsets.UTF_8)).getAsJsonObject();
        if (root.has("layout")) activeLayout = root.get("layout").getAsString();
        if (!root.has("elements")) return;
        JsonArray arr = root.getAsJsonArray("elements");
        for (int i = 0; i < arr.size(); i++) {
            JsonObject obj = arr.get(i).getAsJsonObject();
            String id = obj.get("id").getAsString();
            findElement(id).ifPresent(el -> el.fromJson(obj));
        }
    }

    private static Optional<HudElement> findElement(String id) {
        return ELEMENTS.stream().filter(e -> e.getId().equals(id)).findFirst();
    }
}
