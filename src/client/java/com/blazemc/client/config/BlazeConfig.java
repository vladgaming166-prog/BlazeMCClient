package com.blazemc.client.config;

import com.blazemc.client.client.BlazeClient;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class BlazeConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Map<String, Object> VALUES = new ConcurrentHashMap<>();
    private static final Set<String> FAVORITES = ConcurrentHashMap.newKeySet();
    private static Path configDir;
    private static Path configFile;
    private static long lastSaveTime;
    private static boolean dirty;

    private BlazeConfig() {
    }

    public static void load() {
        configDir = FabricLoader.getInstance().getConfigDir().resolve(BlazeClient.MOD_ID);
        configFile = configDir.resolve("config.json");
        try {
            Files.createDirectories(configDir);
            if (Files.exists(configFile)) {
                try (Reader reader = Files.newBufferedReader(configFile, StandardCharsets.UTF_8)) {
                    JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();
                    if (root.has("values")) {
                        for (Map.Entry<String, JsonElement> entry : root.getAsJsonObject("values").entrySet()) {
                            VALUES.put(entry.getKey(), parseValue(entry.getValue()));
                        }
                    }
                    if (root.has("favorites")) {
                        root.getAsJsonArray("favorites").forEach(e -> FAVORITES.add(e.getAsString()));
                    }
                }
            } else {
                loadDefaults();
                save();
            }
        } catch (IOException e) {
            loadDefaults();
        }
        ensureDefaults();
    }

    private static void loadDefaults() {
        try (var stream = BlazeConfig.class.getClassLoader().getResourceAsStream("assets/blazemc/default_config.json")) {
            if (stream != null) {
                JsonObject defaults = JsonParser.parseReader(new InputStreamReader(stream, StandardCharsets.UTF_8)).getAsJsonObject();
                for (Map.Entry<String, JsonElement> entry : defaults.entrySet()) {
                    VALUES.put(entry.getKey(), parseValue(entry.getValue()));
                }
                return;
            }
        } catch (Exception ignored) {
        }
        VALUES.put("general.enabled", true);
        VALUES.put("general.auto_save", true);
        VALUES.put("hud.enabled", true);
        VALUES.put("keystrokes.enabled", true);
    }

    private static void ensureDefaults() {
        if (!VALUES.containsKey("general.enabled")) VALUES.put("general.enabled", true);
        if (!VALUES.containsKey("general.auto_save")) VALUES.put("general.auto_save", true);
        if (!VALUES.containsKey("hud.enabled")) VALUES.put("hud.enabled", true);
        if (!VALUES.containsKey("keystrokes.enabled")) VALUES.put("keystrokes.enabled", true);
        if (!VALUES.containsKey("graphics.blur_strength")) VALUES.put("graphics.blur_strength", 8.0);
        if (!VALUES.containsKey("graphics.glass_opacity")) VALUES.put("graphics.glass_opacity", 0.65);
        if (!VALUES.containsKey("animations.duration_ms")) VALUES.put("animations.duration_ms", 250);
    }

    private static Object parseValue(JsonElement element) {
        if (element.isJsonPrimitive()) {
            var prim = element.getAsJsonPrimitive();
            if (prim.isBoolean()) return prim.getAsBoolean();
            if (prim.isNumber()) return prim.getAsDouble();
            return prim.getAsString();
        }
        return element.toString();
    }

    public static void save() {
        try {
            Files.createDirectories(configDir);
            JsonObject root = new JsonObject();
            JsonObject values = new JsonObject();
            for (Map.Entry<String, Object> entry : VALUES.entrySet()) {
                Object v = entry.getValue();
                if (v instanceof Boolean b) values.addProperty(entry.getKey(), b);
                else if (v instanceof Number n) values.addProperty(entry.getKey(), n);
                else values.addProperty(entry.getKey(), String.valueOf(v));
            }
            root.add("values", values);
            var favArray = new com.google.gson.JsonArray();
            FAVORITES.forEach(favArray::add);
            root.add("favorites", favArray);
            Files.writeString(configFile, GSON.toJson(root), StandardCharsets.UTF_8);
            dirty = false;
            lastSaveTime = System.currentTimeMillis();
        } catch (IOException ignored) {
        }
    }

    public static void autoSaveIfNeeded() {
        if (dirty && getBoolean("general.auto_save", true) && System.currentTimeMillis() - lastSaveTime > 3000L) {
            save();
        }
    }

    public static void markDirty() {
        dirty = true;
    }

    @SuppressWarnings("unchecked")
    public static <T> T get(String key, T defaultValue) {
        Object value = VALUES.get(key);
        if (value == null) {
            VALUES.put(key, defaultValue);
            return defaultValue;
        }
        try {
            if (defaultValue instanceof Boolean) return (T) Boolean.valueOf(value instanceof Boolean ? (Boolean) value : Boolean.parseBoolean(value.toString()));
            if (defaultValue instanceof Integer) return (T) Integer.valueOf((int) Double.parseDouble(value.toString()));
            if (defaultValue instanceof Float) return (T) Float.valueOf(Float.parseFloat(value.toString()));
            if (defaultValue instanceof Double) return (T) Double.valueOf(Double.parseDouble(value.toString()));
            return (T) value.toString();
        } catch (Exception e) {
            return defaultValue;
        }
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        return get(key, defaultValue);
    }

    public static int getInt(String key, int defaultValue) {
        return get(key, defaultValue);
    }

    public static float getFloat(String key, float defaultValue) {
        return get(key, defaultValue);
    }

    public static double getDouble(String key, double defaultValue) {
        return get(key, defaultValue);
    }

    public static String getString(String key, String defaultValue) {
        return get(key, defaultValue);
    }

    public static void set(String key, Object value) {
        VALUES.put(key, value);
        markDirty();
    }

    public static void toggleFavorite(String key) {
        if (FAVORITES.contains(key)) FAVORITES.remove(key);
        else FAVORITES.add(key);
        markDirty();
    }

    public static boolean isFavorite(String key) {
        return FAVORITES.contains(key);
    }

    public static Set<String> getFavorites() {
        return new HashSet<>(FAVORITES);
    }

    public static Map<String, Object> getAll() {
        return Map.copyOf(VALUES);
    }

    public static void importFrom(Path path) throws IOException {
        try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();
            if (root.has("values")) {
                for (Map.Entry<String, JsonElement> entry : root.getAsJsonObject("values").entrySet()) {
                    VALUES.put(entry.getKey(), parseValue(entry.getValue()));
                }
            }
            markDirty();
            save();
        }
    }

    public static void exportTo(Path path) throws IOException {
        JsonObject root = new JsonObject();
        JsonObject values = new JsonObject();
        for (Map.Entry<String, Object> entry : VALUES.entrySet()) {
            Object v = entry.getValue();
            if (v instanceof Boolean b) values.addProperty(entry.getKey(), b);
            else if (v instanceof Number n) values.addProperty(entry.getKey(), n);
            else values.addProperty(entry.getKey(), String.valueOf(v));
        }
        root.add("values", values);
        Files.writeString(path, GSON.toJson(root), StandardCharsets.UTF_8);
    }

    public static void reset() {
        VALUES.clear();
        FAVORITES.clear();
        loadDefaults();
        ensureDefaults();
        markDirty();
        save();
    }

    public static Path getConfigDir() {
        return configDir;
    }
}
