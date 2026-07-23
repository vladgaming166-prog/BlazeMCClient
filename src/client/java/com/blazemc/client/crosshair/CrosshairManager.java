package com.blazemc.client.crosshair;

import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.util.ColorUtil;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class CrosshairManager {
    public enum Style { CROSS, DOT, CIRCLE }

    private static boolean enabled = true;
    private static int color = 0xFFFFFFFF;
    private static int size = 4;
    private static int thickness = 1;
    private static int gap = 2;
    private static boolean outline = true;
    private static boolean dot = false;
    private static boolean dynamic = true;
    private static Style style = Style.CROSS;
    private static Path file;

    private CrosshairManager() {}

    public static void load() {
        file = FabricLoader.getInstance().getConfigDir().resolve("blazemc").resolve("crosshair.json");
        if (!Files.exists(file)) {
            applyConfigDefaults();
            save();
            return;
        }
        try {
            JsonObject o = JsonParser.parseString(Files.readString(file, StandardCharsets.UTF_8)).getAsJsonObject();
            enabled = !o.has("enabled") || o.get("enabled").getAsBoolean();
            if (o.has("color")) color = (int) Long.parseLong(o.get("color").getAsString(), 16);
            if (o.has("size")) size = o.get("size").getAsInt();
            if (o.has("thickness")) thickness = o.get("thickness").getAsInt();
            if (o.has("gap")) gap = o.get("gap").getAsInt();
            if (o.has("outline")) outline = o.get("outline").getAsBoolean();
            if (o.has("dot")) dot = o.get("dot").getAsBoolean();
            if (o.has("dynamic")) dynamic = o.get("dynamic").getAsBoolean();
            if (o.has("style")) style = Style.valueOf(o.get("style").getAsString());
        } catch (Exception e) {
            applyConfigDefaults();
        }
    }

    private static void applyConfigDefaults() {
        enabled = BlazeConfig.getBoolean("crosshair.enabled", true);
        size = BlazeConfig.getInt("crosshair.size", 4);
        thickness = BlazeConfig.getInt("crosshair.thickness", 1);
        gap = BlazeConfig.getInt("crosshair.gap", 2);
        outline = BlazeConfig.getBoolean("crosshair.outline", true);
        dot = BlazeConfig.getBoolean("crosshair.dot", false);
        dynamic = BlazeConfig.getBoolean("crosshair.dynamic", true);
    }

    public static void save() {
        try {
            Files.createDirectories(file.getParent());
            JsonObject o = new JsonObject();
            o.addProperty("enabled", enabled);
            o.addProperty("color", String.format("%08X", color));
            o.addProperty("size", size);
            o.addProperty("thickness", thickness);
            o.addProperty("gap", gap);
            o.addProperty("outline", outline);
            o.addProperty("dot", dot);
            o.addProperty("dynamic", dynamic);
            o.addProperty("style", style.name());
            Files.writeString(file, o.toString(), StandardCharsets.UTF_8);
        } catch (IOException ignored) {}
    }

    public static boolean isEnabled() { return enabled; }
    public static void setEnabled(boolean v) { enabled = v; save(); }
    public static int color() { return color; }
    public static void setColor(int c) { color = c; save(); }
    public static int size() { return size; }
    public static void setSize(int v) { size = Math.max(1, Math.min(16, v)); save(); }
    public static int thickness() { return thickness; }
    public static void setThickness(int v) { thickness = Math.max(1, Math.min(4, v)); save(); }
    public static int gap() { return gap; }
    public static void setGap(int v) { gap = Math.max(0, Math.min(12, v)); save(); }
    public static boolean outline() { return outline; }
    public static void setOutline(boolean v) { outline = v; save(); }
    public static boolean dot() { return dot; }
    public static void setDot(boolean v) { dot = v; save(); }
    public static boolean dynamic() { return dynamic; }
    public static void setDynamic(boolean v) { dynamic = v; save(); }
    public static Style style() { return style; }
    public static void setStyle(Style s) { style = s; save(); }

    public static int outlineColor() {
        return ColorUtil.withAlpha(0xFF000000, 0.85F);
    }
}
