package com.blazemc.client.gui.screen;

import com.blazemc.client.animation.AnimatedFloat;
import com.blazemc.client.client.BlazeClient;
import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.config.ProfileManager;
import com.blazemc.client.gui.BlazeTheme;
import com.blazemc.client.gui.NotificationManager;
import com.blazemc.client.gui.ThemeManager;
import com.blazemc.client.gui.components.BlazeButton;
import com.blazemc.client.gui.components.BlazeSearchBox;
import com.blazemc.client.gui.components.BlazeSlider;
import com.blazemc.client.gui.components.BlazeToggle;
import com.blazemc.client.hud.HudManager;
import com.blazemc.client.mods.ModManager;
import com.blazemc.client.mods.ModModule;
import com.blazemc.client.render.BlurRenderer;
import com.blazemc.client.render.RenderUtil;
import com.blazemc.client.util.ColorUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class BlazeClientGui extends Screen {
    private final Screen parent;
    private final AnimatedFloat openAnim = new AnimatedFloat(0, 10.0F);
    private Tab active = Tab.HUD_EDITOR;
    private BlazeSearchBox searchBox;
    private String searchQuery = "";
    private final List<net.minecraft.client.gui.components.AbstractWidget> panelWidgets = new ArrayList<>();

    public BlazeClientGui(Screen parent) {
        super(Component.literal(BlazeClient.NAME));
        this.parent = parent;
    }

    @Override
    protected void init() {
        clearWidgets();
        panelWidgets.clear();

        int sidebarW = 130;
        int tabY = 48;
        for (Tab tab : Tab.values()) {
            Tab t = tab;
            addRenderableWidget(new BlazeButton(12, tabY, sidebarW - 8, 22, Component.literal(tab.label),
                    b -> {
                        active = t;
                        rebuildPanel();
                    }));
            tabY += 26;
        }

        addRenderableWidget(new BlazeButton(width - 72, 10, 60, 20, Component.literal("Close"),
                b -> onClose()));

        rebuildPanel();
    }

    private void rebuildPanel() {
        for (var w : panelWidgets) removeWidget(w);
        panelWidgets.clear();

        int px = 150;
        int py = 48;

        switch (active) {
            case HUD_EDITOR -> buildHudEditor(px, py);
            case MODULES -> buildModules(px, py);
            case THEMES -> buildThemes(px, py);
            case PROFILES -> buildProfiles(px, py);
            case SETTINGS -> buildSettings(px, py);
            case ANIMATIONS -> buildAnimations(px, py);
            case ABOUT -> { /* rendered in renderPanel */ }
            case COSMETICS -> { /* placeholder */ }
        }
    }

    private void buildHudEditor(int px, int py) {
        addPanelWidget(new BlazeToggle(px, py, 40, 20, Component.literal("Editor Mode"),
                HudManager.isEditorMode(), () -> {
            HudManager.setEditorMode(!HudManager.isEditorMode());
            NotificationManager.show("HUD", HudManager.isEditorMode() ? "Editor enabled" : "Editor disabled");
        }));
        addPanelWidget(new BlazeToggle(px, py + 30, 40, 20, Component.literal("Grid Overlay"),
                BlazeConfig.getBoolean("hud.grid_overlay", true), () ->
                BlazeConfig.set("hud.grid_overlay", !BlazeConfig.getBoolean("hud.grid_overlay", true))));
        addPanelWidget(new BlazeToggle(px, py + 60, 40, 20, Component.literal("Snap to Grid"),
                BlazeConfig.getBoolean("hud.snap_to_grid", true), () ->
                BlazeConfig.set("hud.snap_to_grid", !BlazeConfig.getBoolean("hud.snap_to_grid", true))));
        addPanelWidget(new BlazeButton(px, py + 100, 120, 22, Component.literal("Reset Layout"),
                b -> {
                    HudManager.resetLayout();
                    NotificationManager.show("HUD", "Layout reset");
                }));
        addPanelWidget(new BlazeButton(px + 130, py + 100, 120, 22, Component.literal("Export"),
                b -> HudManager.exportLayout()));
        addPanelWidget(new BlazeButton(px + 260, py + 100, 120, 22, Component.literal("Import"),
                b -> HudManager.importLayout()));

        int ey = py + 140;
        for (var el : HudManager.getElements()) {
            final var element = el;
            addPanelWidget(new BlazeToggle(px, ey, 40, 20, Component.literal(el.getName()),
                    el.isEnabled(), () -> {
                element.setEnabled(!element.isEnabled());
                HudManager.save();
            }));
            ey += 26;
        }
    }

    private void buildModules(int px, int py) {
        int col = 0;
        for (ModModule mod : ModManager.getModules()) {
            if (!searchQuery.isEmpty() && !mod.getName().toLowerCase(Locale.ROOT).contains(searchQuery)) continue;
            int x = px + col * 160;
            addPanelWidget(new BlazeButton(x, py, 150, 24, Component.literal(mod.getName() + (mod.isEnabled() ? " ✓" : "")),
                    b -> {
                        mod.toggle();
                        rebuildPanel();
                    }));
            col++;
            if (col >= 3) { col = 0; py += 30; }
        }
    }

    private void buildThemes(int px, int py) {
        for (ThemeManager.Preset preset : ThemeManager.Preset.values()) {
            addPanelWidget(new BlazeButton(px, py, 140, 22, Component.literal(preset.label),
                    b -> {
                        ThemeManager.setPreset(preset);
                        ThemeManager.clearCustomColor();
                        NotificationManager.show("Theme", preset.label + " applied");
                        rebuildPanel();
                    }, preset.accent));
            py += 28;
        }
        addPanelWidget(new BlazeButton(px, py, 140, 22, Component.literal("Custom #32D74B"),
                b -> {
                    ThemeManager.setCustomColor("#32D74B");
                    NotificationManager.show("Theme", "Custom color applied");
                }));
    }

    private void buildProfiles(int px, int py) {
        for (String profile : ProfileManager.getProfiles()) {
            String p = profile;
            addPanelWidget(new BlazeButton(px, py, 160, 22, Component.literal(profile),
                    b -> {
                        ProfileManager.setActiveProfile(p);
                        NotificationManager.show("Profile", "Loaded " + p);
                    }));
            py += 28;
        }
        addPanelWidget(new BlazeButton(px, py, 160, 22, Component.literal("Save Current"),
                b -> {
                    ProfileManager.saveProfile(ProfileManager.getActiveProfile());
                    NotificationManager.show("Profile", "Saved");
                }));
    }

    private void buildSettings(int px, int py) {
        searchBox = new BlazeSearchBox(px, py - 28, 200, 18, Component.literal("Search..."));
        searchBox.setResponder(s -> { searchQuery = s.toLowerCase(Locale.ROOT); rebuildPanel(); });
        addPanelWidget(searchBox);

        addPanelWidget(new BlazeToggle(px, py, 40, 20, Component.literal("HUD Enabled"),
                BlazeConfig.getBoolean("hud.enabled", true), () ->
                BlazeConfig.set("hud.enabled", !BlazeConfig.getBoolean("hud.enabled", true))));
        addPanelWidget(new BlazeToggle(px, py + 30, 40, 20, Component.literal("Keystrokes"),
                BlazeConfig.getBoolean("keystrokes.enabled", true), () ->
                BlazeConfig.set("keystrokes.enabled", !BlazeConfig.getBoolean("keystrokes.enabled", true))));
        addPanelWidget(new BlazeSlider(px, py + 70, 200, 20, Component.literal("Blur"),
                0, 16, BlazeConfig.getDouble("graphics.blur_strength", 8.0), v ->
                BlazeConfig.set("graphics.blur_strength", v)));
        addPanelWidget(new BlazeButton(px, py + 120, 100, 22, Component.literal("Reset All"),
                b -> { BlazeConfig.reset(); NotificationManager.show("Settings", "Reset complete"); }));
        addPanelWidget(new BlazeButton(px + 110, py + 120, 100, 22, Component.literal("Export"),
                b -> {
                    try { BlazeConfig.exportTo(BlazeConfig.getConfigDir().resolve("export.json")); } catch (Exception ignored) {}
                }));
    }

    private void buildAnimations(int px, int py) {
        addPanelWidget(new BlazeToggle(px, py, 40, 20, Component.literal("Menu Fade"),
                BlazeConfig.getBoolean("animations.menu_fade", true), () ->
                BlazeConfig.set("animations.menu_fade", !BlazeConfig.getBoolean("animations.menu_fade", true))));
        addPanelWidget(new BlazeToggle(px, py + 30, 40, 20, Component.literal("HUD Smooth"),
                BlazeConfig.getBoolean("animations.hud_smooth", true), () ->
                BlazeConfig.set("animations.hud_smooth", !BlazeConfig.getBoolean("animations.hud_smooth", true))));
        addPanelWidget(new BlazeSlider(px, py + 70, 200, 20, Component.literal("Duration"),
                50, 1000, BlazeConfig.getDouble("animations.duration_ms", 250), v ->
                BlazeConfig.set("animations.duration_ms", v)));
        addPanelWidget(new BlazeToggle(px, py + 110, 40, 20, Component.literal("Reduce Motion"),
                BlazeConfig.getBoolean("accessibility.reduce_motion", false), () ->
                BlazeConfig.set("accessibility.reduce_motion", !BlazeConfig.getBoolean("accessibility.reduce_motion", false))));
    }

    private void addPanelWidget(net.minecraft.client.gui.components.AbstractWidget widget) {
        panelWidgets.add(widget);
        addRenderableWidget(widget);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        BlurRenderer.renderBackdrop(graphics, width, height, 5.0F);
        openAnim.setTarget(1.0F);
        openAnim.update(0.06F);
        float a = openAnim.get();

        RenderUtil.drawGlassPanel(graphics, 8, 8, 140, height - 16, BlazeTheme.CORNER_RADIUS, 0.8F * a);
        RenderUtil.drawGlassPanel(graphics, 154, 8, width - 162, height - 16, BlazeTheme.CORNER_RADIUS, 0.8F * a);

        graphics.drawString(font, BlazeClient.NAME, 18, 16, ColorUtil.withAlpha(BlazeTheme.ACCENT, a));
        graphics.drawString(font, "v" + BlazeClient.VERSION, 18, 28, ColorUtil.withAlpha(BlazeTheme.TEXT_MUTED, a));
        graphics.drawString(font, active.label, 168, 20, ColorUtil.withAlpha(BlazeTheme.TEXT, a));

        if (active == Tab.ABOUT) {
            int px = 168, py = 48;
            graphics.drawString(font, BlazeClient.NAME + " v" + BlazeClient.VERSION, px, py, BlazeTheme.ACCENT);
            graphics.drawString(font, "Premium legit PvP client for Fabric 1.21.11", px, py + 14, BlazeTheme.TEXT_MUTED);
            graphics.drawString(font, "Press RIGHT SHIFT in-game to open this menu.", px, py + 32, BlazeTheme.TEXT);
        }
        if (active == Tab.COSMETICS) {
            graphics.drawString(font, "Cosmetics — Coming Soon", 168, 48, BlazeTheme.TEXT_MUTED);
            graphics.drawString(font, "Capes, wings, and hats will appear here.", 168, 62, BlazeTheme.TEXT_MUTED);
        }

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public void onClose() {
        BlazeConfig.save();
        HudManager.save();
        if (HudManager.isEditorMode()) {
            minecraft.setScreen(parent);
        } else {
            minecraft.setScreen(parent);
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    enum Tab {
        HUD_EDITOR("HUD Editor"),
        MODULES("Modules"),
        THEMES("Themes"),
        PROFILES("Profiles"),
        SETTINGS("Settings"),
        ANIMATIONS("Animations"),
        ABOUT("About"),
        COSMETICS("Cosmetics");

        final String label;
        Tab(String label) { this.label = label; }
    }
}
