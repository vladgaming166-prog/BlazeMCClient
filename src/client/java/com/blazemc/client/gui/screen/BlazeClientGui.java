package com.blazemc.client.gui.screen;

import com.blazemc.client.animation.AnimatedFloat;
import com.blazemc.client.client.BlazeClient;
import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.config.ProfileManager;
import com.blazemc.client.gui.NotificationManager;
import com.blazemc.client.gui.ThemeManager;
import com.blazemc.client.gui.components.BlazeButton;
import com.blazemc.client.gui.components.BlazeSearchBox;
import com.blazemc.client.gui.components.BlazeSlider;
import com.blazemc.client.gui.components.BlazeToggle;
import com.blazemc.client.gui.design.DesignTokens;
import com.blazemc.client.gui.design.UiRender;
import com.blazemc.client.hud.HudManager;
import com.blazemc.client.mods.ModManager;
import com.blazemc.client.mods.ModModule;
import com.blazemc.client.util.ColorUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Premium glass client shell — RIGHT SHIFT.
 */
public class BlazeClientGui extends Screen {
    private static final int SIDEBAR_W = 148;
    private static final String[] ICONS = {"◫", "◈", "◐", "◎", "⚙", "↻", "i", "◇"};

    private final Screen parent;
    private final AnimatedFloat reveal = new AnimatedFloat(0, DesignTokens.ANIM_FAST);
    private Tab tab = Tab.HUD;
    private BlazeSearchBox search;
    private String query = "";
    private final List<AbstractWidget> panel = new ArrayList<>();
    private float scroll;

    public BlazeClientGui(Screen parent) {
        super(Component.literal(BlazeClient.NAME));
        this.parent = parent;
    }

    @Override
    protected void init() {
        clearWidgets();
        panel.clear();
        int ty = 56;
        int i = 0;
        for (Tab t : Tab.values()) {
            Tab sel = t;
            int idx = i++;
            addRenderableWidget(new BlazeButton(14, ty, SIDEBAR_W - 10, 24,
                    Component.literal(ICONS[idx] + "  " + t.label), b -> {
                tab = sel;
                scroll = 0;
                rebuild();
            }));
            ty += 28;
        }
        addRenderableWidget(new BlazeButton(width - 68, 12, 54, 20, Component.literal("Esc"), b -> onClose()));
        rebuild();
    }

    private void rebuild() {
        panel.forEach(this::removeWidget);
        panel.clear();
        int px = SIDEBAR_W + 24;
        int py = 56 - (int) scroll;
        switch (tab) {
            case HUD -> buildHud(px, py);
            case MODULES -> buildMods(px, py);
            case THEMES -> buildThemes(px, py);
            case PROFILES -> buildProfiles(px, py);
            case SETTINGS -> buildSettings(px, py);
            case ANIMATIONS -> buildAnim(px, py);
            default -> {}
        }
    }

    private void buildHud(int px, int py) {
        addP(new BlazeToggle(px, py, 36, 18, Component.literal("Editor"), HudManager.isEditorMode(),
                () -> HudManager.setEditorMode(!HudManager.isEditorMode())));
        addP(new BlazeButton(px + 120, py, 80, 20, Component.literal("Reset"), b -> HudManager.resetLayout()));
        addP(new BlazeButton(px + 210, py, 80, 20, Component.literal("Export"), b -> HudManager.exportLayout()));
        py += 32;
        for (var el : HudManager.getElements()) {
            var e = el;
            addP(new BlazeToggle(px, py, 36, 18, Component.literal(el.getName()), el.isEnabled(),
                    () -> { e.setEnabled(!e.isEnabled()); HudManager.save(); }));
            py += 24;
        }
    }

    private void buildMods(int px, int py) {
        search = new BlazeSearchBox(px, py - 28, 200, 18, Component.literal("Search modules"));
        search.setResponder(s -> { query = s.toLowerCase(Locale.ROOT); rebuild(); });
        addP(search);
        int col = 0;
        for (ModModule m : ModManager.getModules()) {
            if (!query.isEmpty() && !m.getName().toLowerCase(Locale.ROOT).contains(query)) continue;
            addP(new BlazeButton(px + col * 168, py, 158, 22,
                    Component.literal(m.getName() + (m.isEnabled() ? " · on" : "")),
                    b -> { m.toggle(); rebuild(); }));
            col++; if (col > 2) { col = 0; py += 28; }
        }
    }

    private void buildThemes(int px, int py) {
        for (ThemeManager.Preset p : ThemeManager.Preset.values()) {
            ThemeManager.Preset preset = p;
            addP(new BlazeButton(px, py, 160, 22, Component.literal(p.label),
                    b -> { ThemeManager.setPreset(preset); NotificationManager.show("Theme", p.label); }));
            py += 26;
        }
    }

    private void buildProfiles(int px, int py) {
        for (String p : ProfileManager.getProfiles()) {
            String name = p;
            addP(new BlazeButton(px, py, 180, 22, Component.literal(p),
                    b -> ProfileManager.setActiveProfile(name)));
            py += 26;
        }
        addP(new BlazeButton(px, py, 180, 22, Component.literal("Save profile"),
                b -> ProfileManager.saveProfile(ProfileManager.getActiveProfile())));
    }

    private void buildSettings(int px, int py) {
        addP(new BlazeToggle(px, py, 36, 18, Component.literal("HUD"), BlazeConfig.getBoolean("hud.enabled", true),
                () -> BlazeConfig.set("hud.enabled", !BlazeConfig.getBoolean("hud.enabled", true))));
        addP(new BlazeToggle(px, py + 26, 36, 18, Component.literal("Keys"),
                BlazeConfig.getBoolean("keystrokes.enabled", true),
                () -> BlazeConfig.set("keystrokes.enabled", !BlazeConfig.getBoolean("keystrokes.enabled", true))));
        addP(new BlazeSlider(px, py + 58, 200, 18, Component.literal("Key scale"), 0.5, 1.2,
                BlazeConfig.getDouble("keystrokes.scale", 0.75), v -> BlazeConfig.set("keystrokes.scale", v)));
        addP(new BlazeButton(px, py + 90, 90, 20, Component.literal("Reset"),
                b -> { BlazeConfig.reset(); rebuild(); }));
    }

    private void buildAnim(int px, int py) {
        addP(new BlazeToggle(px, py, 36, 18, Component.literal("HUD smooth"),
                BlazeConfig.getBoolean("animations.hud_smooth", true),
                () -> BlazeConfig.set("animations.hud_smooth", !BlazeConfig.getBoolean("animations.hud_smooth", true))));
        addP(new BlazeToggle(px, py + 26, 36, 18, Component.literal("Reduce motion"),
                BlazeConfig.getBoolean("accessibility.reduce_motion", false),
                () -> BlazeConfig.set("accessibility.reduce_motion", !BlazeConfig.getBoolean("accessibility.reduce_motion", false))));
    }

    private void addP(AbstractWidget w) {
        panel.add(w);
        addRenderableWidget(w);
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float pt) {
        UiRender.beginFrame((int) (System.currentTimeMillis() / 16));
        UiRender.fillBackdrop(g, width, height);
        reveal.setTarget(1.0F);
        reveal.update(0.1F);
        float a = reveal.get();

        UiRender.fillGlass(g, 10, 10, SIDEBAR_W, height - 20, DesignTokens.RADIUS_LG, a);
        UiRender.fillGlass(g, SIDEBAR_W + 18, 10, width - SIDEBAR_W - 28, height - 20, DesignTokens.RADIUS_LG, a);

        g.drawString(font, BlazeClient.NAME, 22, 20, DesignTokens.text(a));
        g.drawString(font, "v" + BlazeClient.VERSION, 22, 32, DesignTokens.textSecondary(a * 0.9F));
        g.drawString(font, tab.label, SIDEBAR_W + 30, 22, DesignTokens.text(a));

        if (tab == Tab.ABOUT) {
            int px = SIDEBAR_W + 30, py = 56;
            g.drawString(font, "BlazeMC — premium legit client", px, py, DesignTokens.TEXT);
            g.drawString(font, "Fabric 1.21.11 · Java 21", px, py + 14, DesignTokens.TEXT_SECONDARY);
            g.drawString(font, "RIGHT SHIFT in-game", px, py + 32, DesignTokens.TEXT_SECONDARY);
        }
        if (tab == Tab.COSMETICS) {
            g.drawString(font, "Cosmetics coming soon.", SIDEBAR_W + 30, 56, DesignTokens.TEXT_SECONDARY);
        }

        super.render(g, mx, my, pt);
        if (search != null && tab == Tab.MODULES) search.renderBackground(g);
    }

    @Override
    public void onClose() {
        BlazeConfig.save();
        HudManager.setEditorMode(false);
        minecraft.setScreen(parent);
    }

    @Override
    public boolean mouseScrolled(double mx, double my, double sx, double sy) {
        scroll = Math.max(0, scroll - (float) sy * 12);
        rebuild();
        return true;
    }

    @Override
    public boolean isPauseScreen() { return false; }

    enum Tab {
        HUD("HUD Editor"), MODULES("Modules"), THEMES("Themes"), PROFILES("Profiles"),
        SETTINGS("Settings"), ANIMATIONS("Animations"), ABOUT("About"), COSMETICS("Cosmetics");
        final String label;
        Tab(String l) { label = l; }
    }
}
