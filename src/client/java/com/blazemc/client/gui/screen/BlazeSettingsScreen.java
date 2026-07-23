package com.blazemc.client.gui.screen;

import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.config.ProfileManager;
import com.blazemc.client.gui.BlazeTheme;
import com.blazemc.client.gui.components.BlazeButton;
import com.blazemc.client.gui.components.BlazeSearchBox;
import com.blazemc.client.gui.components.BlazeSlider;
import com.blazemc.client.gui.components.BlazeToggle;
import com.blazemc.client.render.BlurRenderer;
import com.blazemc.client.render.RenderUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class BlazeSettingsScreen extends Screen {
    private final Screen parent;
    private BlazeSearchBox searchBox;
    private Category selected = Category.GENERAL;
    private String searchQuery = "";
    private int scrollOffset;
    private final List<AbstractWidget> contentWidgets = new ArrayList<>();
    private boolean built;

    public BlazeSettingsScreen(Screen parent) {
        super(Component.translatable("blazemc.settings.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        clearWidgets();
        contentWidgets.clear();

        searchBox = new BlazeSearchBox(width / 2 - 150, 20, 300, 20, Component.translatable("blazemc.settings.search"));
        searchBox.setResponder(s -> {
            searchQuery = s.toLowerCase(Locale.ROOT);
            rebuildContentWidgets();
        });
        addRenderableWidget(searchBox);

        int sidebarX = 20;
        int sidebarY = 60;
        int i = 0;
        for (Category category : Category.values()) {
            Category cat = category;
            addRenderableWidget(new BlazeButton(sidebarX, sidebarY + i * 26, 120, 22,
                    Component.translatable(category.translationKey),
                    b -> {
                        selected = cat;
                        scrollOffset = 0;
                        rebuildContentWidgets();
                    }));
            i++;
        }

        addRenderableWidget(new BlazeButton(width - 110, 20, 90, 20, Component.translatable("blazemc.settings.reset"),
                b -> {
                    BlazeConfig.reset();
                    rebuildContentWidgets();
                }));

        addRenderableWidget(new BlazeButton(width - 210, 20, 90, 20, Component.translatable("blazemc.settings.import"),
                b -> {
                    try {
                        BlazeConfig.importFrom(BlazeConfig.getConfigDir().resolve("import.json"));
                        rebuildContentWidgets();
                    } catch (Exception ignored) {
                    }
                }));

        addRenderableWidget(new BlazeButton(width - 310, 20, 90, 20, Component.translatable("blazemc.settings.export"),
                b -> {
                    try {
                        BlazeConfig.exportTo(BlazeConfig.getConfigDir().resolve("export.json"));
                    } catch (Exception ignored) {
                    }
                }));

        addRenderableWidget(new BlazeButton(width / 2 - 50, height - 30, 100, 20, Component.literal("Done"),
                b -> onClose()));

        rebuildContentWidgets();
        built = true;
    }

    private void rebuildContentWidgets() {
        for (AbstractWidget widget : contentWidgets) {
            removeWidget(widget);
        }
        contentWidgets.clear();

        int contentX = 160;
        int contentY = 70 - scrollOffset;
        for (SettingEntry entry : getFilteredSettings()) {
            if (entry.type == SettingType.BOOLEAN) {
                BlazeToggle toggle = new BlazeToggle(contentX, contentY, 40, 20, Component.literal(entry.label),
                        BlazeConfig.getBoolean(entry.key, (Boolean) entry.defaultValue), () ->
                        BlazeConfig.set(entry.key, !BlazeConfig.getBoolean(entry.key, (Boolean) entry.defaultValue)));
                contentWidgets.add(toggle);
                addRenderableWidget(toggle);
                contentY += 30;
            } else if (entry.type == SettingType.SLIDER) {
                BlazeSlider slider = new BlazeSlider(contentX, contentY, 220, 20, Component.literal(entry.label),
                        entry.min, entry.max, BlazeConfig.getDouble(entry.key, (Double) entry.defaultValue),
                        v -> BlazeConfig.set(entry.key, v));
                contentWidgets.add(slider);
                addRenderableWidget(slider);
                contentY += 36;
            }
        }
    }

    private List<SettingEntry> getFilteredSettings() {
        List<SettingEntry> all = new ArrayList<>(SETTING_DEFINITIONS.stream()
                .filter(s -> s.category == selected)
                .toList());
        if (!searchQuery.isEmpty()) {
            all.removeIf(s -> !s.label.toLowerCase(Locale.ROOT).contains(searchQuery)
                    && !s.key.toLowerCase(Locale.ROOT).contains(searchQuery));
        }
        return all;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        BlurRenderer.renderBackdrop(graphics, width, height, 6.0F);
        RenderUtil.drawGlassPanel(graphics, 10, 50, 140, height - 70, BlazeTheme.CORNER_RADIUS, 0.75F);
        RenderUtil.drawGlassPanel(graphics, 155, 50, width - 170, height - 70, BlazeTheme.CORNER_RADIUS, 0.75F);

        graphics.drawString(font, getTitle(), 20, 8, BlazeTheme.ACCENT);
        graphics.drawString(font, "Profile: " + ProfileManager.getActiveProfile(), 160, 56, BlazeTheme.TEXT_MUTED);

        super.render(graphics, mouseX, mouseY, partialTick);
        searchBox.renderBackground(graphics);
    }

    @Override
    public void onClose() {
        BlazeConfig.save();
        minecraft.setScreen(parent);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        scrollOffset = Math.max(0, scrollOffset - (int) scrollY * 10);
        if (built) rebuildContentWidgets();
        return true;
    }

    public enum Category {
        GENERAL("blazemc.category.general"),
        GRAPHICS("blazemc.category.graphics"),
        HUD("blazemc.category.hud"),
        ANIMATIONS("blazemc.category.animations"),
        PERFORMANCE("blazemc.category.performance"),
        COSMETICS("blazemc.category.cosmetics"),
        ACCESSIBILITY("blazemc.category.accessibility"),
        CONTROLS("blazemc.category.controls"),
        AUDIO("blazemc.category.audio"),
        VIDEO("blazemc.category.video"),
        ADVANCED("blazemc.category.advanced");

        final String translationKey;
        Category(String translationKey) { this.translationKey = translationKey; }
    }

    enum SettingType { BOOLEAN, SLIDER }

    record SettingEntry(Category category, String key, String label, SettingType type, Object defaultValue, double min, double max) {}

    private static final List<SettingEntry> SETTING_DEFINITIONS = List.of(
            new SettingEntry(Category.GENERAL, "general.enabled", "Enable BlazeMC", SettingType.BOOLEAN, true, 0, 1),
            new SettingEntry(Category.GENERAL, "general.auto_save", "Auto Save", SettingType.BOOLEAN, true, 0, 1),
            new SettingEntry(Category.GRAPHICS, "graphics.blur_strength", "Blur Strength", SettingType.SLIDER, 8.0, 0, 16),
            new SettingEntry(Category.GRAPHICS, "graphics.glass_opacity", "Glass Opacity", SettingType.SLIDER, 0.65, 0.1, 1.0),
            new SettingEntry(Category.GRAPHICS, "graphics.rounded_corners", "Rounded Corners", SettingType.BOOLEAN, true, 0, 1),
            new SettingEntry(Category.HUD, "hud.enabled", "HUD Enabled", SettingType.BOOLEAN, true, 0, 1),
            new SettingEntry(Category.HUD, "hud.snap_to_grid", "Snap to Grid", SettingType.BOOLEAN, true, 0, 1),
            new SettingEntry(Category.HUD, "hud.grid_size", "Grid Size", SettingType.SLIDER, 4.0, 2, 32),
            new SettingEntry(Category.ANIMATIONS, "animations.menu_fade", "Menu Fade", SettingType.BOOLEAN, true, 0, 1),
            new SettingEntry(Category.ANIMATIONS, "animations.hud_smooth", "HUD Smooth", SettingType.BOOLEAN, true, 0, 1),
            new SettingEntry(Category.ANIMATIONS, "animations.duration_ms", "Duration (ms)", SettingType.SLIDER, 250.0, 50, 1000),
            new SettingEntry(Category.PERFORMANCE, "performance.fps_optimizer", "FPS Optimizer", SettingType.BOOLEAN, true, 0, 1),
            new SettingEntry(Category.PERFORMANCE, "performance.memory_optimizer", "Memory Optimizer", SettingType.BOOLEAN, true, 0, 1),
            new SettingEntry(Category.PERFORMANCE, "performance.smart_vsync", "Smart VSync", SettingType.BOOLEAN, false, 0, 1),
            new SettingEntry(Category.COSMETICS, "cosmetics.cape_enabled", "Cape", SettingType.BOOLEAN, true, 0, 1),
            new SettingEntry(Category.COSMETICS, "cosmetics.wings_enabled", "Wings", SettingType.BOOLEAN, false, 0, 1),
            new SettingEntry(Category.COSMETICS, "cosmetics.hat_enabled", "Hats", SettingType.BOOLEAN, false, 0, 1),
            new SettingEntry(Category.ACCESSIBILITY, "accessibility.reduce_motion", "Reduce Motion", SettingType.BOOLEAN, false, 0, 1),
            new SettingEntry(Category.AUDIO, "audio.music_control", "Music Control", SettingType.BOOLEAN, true, 0, 1),
            new SettingEntry(Category.VIDEO, "video.dynamic_fov", "Dynamic FOV", SettingType.BOOLEAN, true, 0, 1),
            new SettingEntry(Category.VIDEO, "video.motion_blur", "Motion Blur", SettingType.BOOLEAN, false, 0, 1),
            new SettingEntry(Category.ADVANCED, "keystrokes.enabled", "Keystrokes", SettingType.BOOLEAN, true, 0, 1),
            new SettingEntry(Category.ADVANCED, "keystrokes.scale", "Keystrokes Scale", SettingType.SLIDER, 1.0, 0.5, 2.0),
            new SettingEntry(Category.ADVANCED, "keystrokes.opacity", "Keystrokes Opacity", SettingType.SLIDER, 0.85, 0.1, 1.0)
    );
}
