package com.blazemc.client.cosmetics;

import com.blazemc.client.config.BlazeConfig;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

public final class CosmeticsManager {
    private static Path cosmeticsFile;
    private static String capeTexture = "blazemc:textures/cosmetics/cape_default.png";
    private static String hatTexture = "blazemc:textures/cosmetics/hat_default.png";
    private static boolean wingsEnabled;
    private static boolean animatedCape;

    private CosmeticsManager() {
    }

    public static void initialize() {
        cosmeticsFile = resolveConfigDir().resolve("cosmetics.json");
        load();
    }

    private static Path resolveConfigDir() {
        if (BlazeConfig.getConfigDir() != null) {
            return BlazeConfig.getConfigDir();
        }
        return Minecraft.getInstance().gameDirectory.toPath().resolve("config").resolve("blazemc");
    }

    public static void load() {
        if (cosmeticsFile == null || !Files.exists(cosmeticsFile)) {
            syncFromConfig();
            return;
        }
        try {
            JsonObject root = JsonParser.parseString(Files.readString(cosmeticsFile, StandardCharsets.UTF_8)).getAsJsonObject();
            if (root.has("cape")) capeTexture = root.get("cape").getAsString();
            if (root.has("hat")) hatTexture = root.get("hat").getAsString();
            wingsEnabled = root.has("wings") && root.get("wings").getAsBoolean();
            animatedCape = root.has("animated_cape") && root.get("animated_cape").getAsBoolean();
        } catch (IOException ignored) {
            syncFromConfig();
        }
    }

    public static void save() {
        try {
            Files.createDirectories(cosmeticsFile.getParent());
            JsonObject root = new JsonObject();
            root.addProperty("cape", capeTexture);
            root.addProperty("hat", hatTexture);
            root.addProperty("wings", wingsEnabled);
            root.addProperty("animated_cape", animatedCape);
            Files.writeString(cosmeticsFile, root.toString(), StandardCharsets.UTF_8);
        } catch (IOException ignored) {
        }
    }

    private static void syncFromConfig() {
        wingsEnabled = BlazeConfig.getBoolean("cosmetics.wings_enabled", false);
        animatedCape = BlazeConfig.getBoolean("cosmetics.animated_cape", false);
    }

    public static boolean isCapeEnabled() {
        return BlazeConfig.getBoolean("cosmetics.cape_enabled", true);
    }

    public static boolean isWingsEnabled() {
        return BlazeConfig.getBoolean("cosmetics.wings_enabled", false) || wingsEnabled;
    }

    public static boolean isHatEnabled() {
        return BlazeConfig.getBoolean("cosmetics.hat_enabled", false);
    }

    public static boolean isAnimatedCape() {
        return animatedCape;
    }

    public static Optional<Identifier> getCapeTexture() {
        if (!isCapeEnabled()) return Optional.empty();
        return Optional.of(Identifier.parse(capeTexture));
    }

    public static Optional<Identifier> getHatTexture() {
        if (!isHatEnabled()) return Optional.empty();
        return Optional.of(Identifier.parse(hatTexture));
    }

    public static void setCapeTexture(String texture) {
        capeTexture = texture;
        save();
    }
}
