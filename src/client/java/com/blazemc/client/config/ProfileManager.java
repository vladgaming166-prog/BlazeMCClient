package com.blazemc.client.config;

import com.blazemc.client.client.BlazeClient;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class ProfileManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final List<String> PROFILES = new ArrayList<>();
    private static String activeProfile = "default";
    private static Path profilesDir;

    private ProfileManager() {
    }

    public static void load() {
        profilesDir = FabricLoader.getInstance().getConfigDir().resolve(BlazeClient.MOD_ID).resolve("profiles");
        try {
            Files.createDirectories(profilesDir);
            Path index = profilesDir.resolve("index.json");
            if (Files.exists(index)) {
                JsonObject root = JsonParser.parseString(Files.readString(index, StandardCharsets.UTF_8)).getAsJsonObject();
                PROFILES.clear();
                root.getAsJsonArray("profiles").forEach(e -> PROFILES.add(e.getAsString()));
                if (root.has("active")) activeProfile = root.get("active").getAsString();
            } else {
                PROFILES.add("default");
                saveIndex();
            }
        } catch (IOException e) {
            PROFILES.clear();
            PROFILES.add("default");
        }
    }

    public static void saveIndex() {
        try {
            JsonObject root = new JsonObject();
            JsonArray arr = new JsonArray();
            PROFILES.forEach(arr::add);
            root.add("profiles", arr);
            root.addProperty("active", activeProfile);
            Files.writeString(profilesDir.resolve("index.json"), GSON.toJson(root), StandardCharsets.UTF_8);
        } catch (IOException ignored) {
        }
    }

    public static void saveProfile(String name) {
        try {
            Path file = profilesDir.resolve(name + ".json");
            BlazeConfig.exportTo(file);
            if (!PROFILES.contains(name)) {
                PROFILES.add(name);
            }
            saveIndex();
        } catch (IOException ignored) {
        }
    }

    public static void loadProfile(String name) {
        try {
            Path file = profilesDir.resolve(name + ".json");
            if (Files.exists(file)) {
                BlazeConfig.importFrom(file);
                activeProfile = name;
                saveIndex();
            }
        } catch (IOException ignored) {
        }
    }

    public static void createProfile(String name) {
        saveProfile(name);
        activeProfile = name;
        saveIndex();
    }

    public static List<String> getProfiles() {
        return List.copyOf(PROFILES);
    }

    public static String getActiveProfile() {
        return activeProfile;
    }

    public static void setActiveProfile(String profile) {
        activeProfile = profile;
        loadProfile(profile);
    }
}
