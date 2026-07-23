package com.blazemc.client.gui.screen;

import com.blazemc.client.animation.AnimatedFloat;
import com.blazemc.client.client.BlazeClient;
import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.config.ProfileManager;
import com.blazemc.client.crosshair.CrosshairManager;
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
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Premium centered glass overlay — RIGHT SHIFT in-game.
 */
public class BlazeClientGui extends Screen {
    private static final int PANEL_W = 480;
    private static final int PANEL_H = 300;
    private static final int SIDEBAR_W = 118;
    private static final int HEADER_H = 36;
    private static final int[] COLORS = {
            0xFFFFFFFF, 0xFFFF5555, 0xFF55FF55, 0xFF5599FF, 0xFFFFFF55, 0xFF55FFFF
    };

    private final Screen parent;
    private final AnimatedFloat reveal = new AnimatedFloat(0, DesignTokens.ANIM_FAST);
    private Tab tab = Tab.HUD;
    private BlazeSearchBox search;
    private String query = "";
    private final List<AbstractWidget> panel = new ArrayList<>();
    private final List<BlazeButton> sidebar = new ArrayList<>();
    private float scroll;
    private int panelX, panelY;

    public BlazeClientGui(Screen parent) {
        super(Component.literal(BlazeClient.NAME));
        this.parent = parent;
    }

    @Override
    protected void init() {
        clearWidgets();
        panel.clear();
        sidebar.clear();
        panelX = (width - PANEL_W) / 2;
        panelY = (height - PANEL_H) / 2;

        int ty = panelY + HEADER_H + 8;
        for (Tab t : Tab.values()) {
            Tab sel = t;
            BlazeButton btn = new BlazeButton(panelX + 8, ty, SIDEBAR_W - 16, DesignTokens.BTN_H,
                    Component.literal(t.label), b -> {
                tab = sel;
                scroll = 0;
                rebuild();
            }).setSelected(t == tab);
            sidebar.add(btn);
            addRenderableWidget(btn);
            ty += DesignTokens.BTN_H + 4;
        }

        addRenderableWidget(new BlazeButton(panelX + PANEL_W - 58, panelY + 8, 50, 20,
                Component.literal("Close"), b -> onClose()));
        rebuild();
    }

    private void rebuild() {
        panel.forEach(this::removeWidget);
        panel.clear();
        for (BlazeButton b : sidebar) b.setSelected(false);
        if (tab.ordinal() < sidebar.size()) sidebar.get(tab.ordinal()).setSelected(true);

        int cx = panelX + SIDEBAR_W + 16;
        int cy = panelY + HEADER_H + 8 - (int) scroll;
        int cw = PANEL_W - SIDEBAR_W - 28;

        switch (tab) {
            case HUD -> buildHud(cx, cy, cw);
            case MODULES -> buildMods(cx, cy, cw);
            case THEMES -> buildThemes(cx, cy, cw);
            case CROSSHAIR -> buildCrosshair(cx, cy, cw);
            case SETTINGS -> buildSettings(cx, cy, cw);
            case PROFILES -> buildProfiles(cx, cy, cw);
            case ABOUT -> {}
        }
    }

    private void buildHud(int cx, int cy, int cw) {
        addP(new BlazeToggle(cx, cy, 36, 18, Component.literal("Editor"), HudManager.isEditorMode(),
                () -> HudManager.setEditorMode(!HudManager.isEditorMode())));
        addP(new BlazeButton(cx + 100, cy, 72, DesignTokens.BTN_H, Component.literal("Reset"),
                b -> HudManager.resetLayout()));
        addP(new BlazeButton(cx + 180, cy, 72, DesignTokens.BTN_H, Component.literal("Export"),
                b -> HudManager.exportLayout()));
        cy += 30;

        addP(new BlazeToggle(cx, cy, 36, 18, Component.literal("Keystrokes"),
                BlazeConfig.getBoolean("keystrokes.enabled", true),
                () -> BlazeConfig.set("keystrokes.enabled", !BlazeConfig.getBoolean("keystrokes.enabled", true))));
        cy += 28;
        addP(new BlazeSlider(cx, cy + 12, cw - 8, 18, Component.literal("Key scale"), 0.5, 1.2,
                BlazeConfig.getDouble("keystrokes.scale", 0.75), v -> BlazeConfig.set("keystrokes.scale", v)));
        cy += 44;

        for (var el : HudManager.getElements()) {
            var e = el;
            addP(new BlazeToggle(cx, cy, 36, 18, Component.literal(el.getName()), el.isEnabled(),
                    () -> { e.setEnabled(!e.isEnabled()); HudManager.save(); }));
            cy += 24;
        }
    }

    private void buildMods(int cx, int cy, int cw) {
        search = new BlazeSearchBox(cx, cy, Math.min(200, cw), 18, Component.literal("Search"));
        search.setResponder(s -> { query = s.toLowerCase(Locale.ROOT); rebuild(); });
        addP(search);
        cy += 28;
        int col = 0, colW = (cw - 8) / 2;
        for (ModModule m : ModManager.getModules()) {
            if (!query.isEmpty() && !m.getName().toLowerCase(Locale.ROOT).contains(query)) continue;
            int bx = cx + col * (colW + 6);
            addP(new BlazeButton(bx, cy, colW, DesignTokens.BTN_H,
                    Component.literal(m.getName() + (m.isEnabled() ? " · On" : "")),
                    b -> { m.toggle(); rebuild(); }));
            col++;
            if (col > 1) { col = 0; cy += DesignTokens.BTN_H + 4; }
        }
    }

    private void buildThemes(int cx, int cy, int cw) {
        for (ThemeManager.Preset p : ThemeManager.Preset.values()) {
            ThemeManager.Preset preset = p;
            addP(new BlazeButton(cx, cy, cw - 8, DesignTokens.BTN_H, Component.literal(p.label),
                    b -> { ThemeManager.setPreset(preset); NotificationManager.show("Theme", p.label); }));
            cy += DesignTokens.BTN_H + 4;
        }
    }

    private void buildCrosshair(int cx, int cy, int cw) {
        addP(new BlazeToggle(cx, cy, 36, 18, Component.literal("Enabled"), CrosshairManager.isEnabled(),
                () -> CrosshairManager.setEnabled(!CrosshairManager.isEnabled())));
        cy += 28;

        int bx = cx;
        for (CrosshairManager.Style s : CrosshairManager.Style.values()) {
            CrosshairManager.Style style = s;
            addP(new BlazeButton(bx, cy, 72, DesignTokens.BTN_H, Component.literal(s.name()),
                    b -> { CrosshairManager.setStyle(style); rebuild(); }));
            bx += 76;
        }
        cy += DesignTokens.BTN_H + 8;

        addP(new BlazeSlider(cx, cy + 12, cw - 8, 18, Component.literal("Size"), 1, 16,
                CrosshairManager.size(), v -> CrosshairManager.setSize(v.intValue())));
        cy += 36;
        addP(new BlazeSlider(cx, cy + 12, cw - 8, 18, Component.literal("Thickness"), 1, 4,
                CrosshairManager.thickness(), v -> CrosshairManager.setThickness(v.intValue())));
        cy += 36;
        addP(new BlazeSlider(cx, cy + 12, cw - 8, 18, Component.literal("Gap"), 0, 12,
                CrosshairManager.gap(), v -> CrosshairManager.setGap(v.intValue())));
        cy += 36;

        addP(new BlazeToggle(cx, cy, 36, 18, Component.literal("Outline"), CrosshairManager.outline(),
                () -> CrosshairManager.setOutline(!CrosshairManager.outline())));
        addP(new BlazeToggle(cx + 120, cy, 36, 18, Component.literal("Dot"), CrosshairManager.dot(),
                () -> CrosshairManager.setDot(!CrosshairManager.dot())));
        addP(new BlazeToggle(cx + 220, cy, 36, 18, Component.literal("Dynamic"), CrosshairManager.dynamic(),
                () -> CrosshairManager.setDynamic(!CrosshairManager.dynamic())));
        cy += 28;

        bx = cx;
        for (int col : COLORS) {
            int c = col;
            BlazeButton swatch = new BlazeButton(bx, cy, 28, 20, Component.literal(" "),
                    b -> CrosshairManager.setColor(c)).asSwatch(c);
            panel.add(swatch);
            addRenderableWidget(swatch);
            bx += 32;
        }
    }

    private void buildSettings(int cx, int cy, int cw) {
        addP(new BlazeToggle(cx, cy, 36, 18, Component.literal("HUD"), BlazeConfig.getBoolean("hud.enabled", true),
                () -> BlazeConfig.set("hud.enabled", !BlazeConfig.getBoolean("hud.enabled", true))));
        cy += 26;
        addP(new BlazeToggle(cx, cy, 36, 18, Component.literal("Smooth HUD"),
                BlazeConfig.getBoolean("animations.hud_smooth", true),
                () -> BlazeConfig.set("animations.hud_smooth", !BlazeConfig.getBoolean("animations.hud_smooth", true))));
        cy += 26;
        addP(new BlazeToggle(cx, cy, 36, 18, Component.literal("Reduce motion"),
                BlazeConfig.getBoolean("accessibility.reduce_motion", false),
                () -> BlazeConfig.set("accessibility.reduce_motion",
                        !BlazeConfig.getBoolean("accessibility.reduce_motion", false))));
        cy += 32;
        addP(new BlazeButton(cx, cy, 90, DesignTokens.BTN_H, Component.literal("Reset config"),
                b -> { BlazeConfig.reset(); rebuild(); }));
    }

    private void buildProfiles(int cx, int cy, int cw) {
        for (String p : ProfileManager.getProfiles()) {
            String name = p;
            addP(new BlazeButton(cx, cy, cw - 8, DesignTokens.BTN_H, Component.literal(p),
                    b -> ProfileManager.setActiveProfile(name)));
            cy += DesignTokens.BTN_H + 4;
        }
        addP(new BlazeButton(cx, cy, cw - 8, DesignTokens.BTN_H, Component.literal("Save profile"),
                b -> ProfileManager.saveProfile(ProfileManager.getActiveProfile())));
    }

    private void addP(AbstractWidget w) {
        panel.add(w);
        addRenderableWidget(w);
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float pt) {
        reveal.setTarget(1.0F);
        reveal.update(0.12F);
        float a = reveal.get();
        float slide = (1.0F - a) * 18.0F;
        int py = panelY + (int) slide;

        if (parent != null && minecraft.player != null) {
            UiRender.dimWorld(g, width, height, a);
        } else {
            UiRender.fillBackdrop(g, width, height);
        }

        UiRender.glassPanel(g, panelX, py, PANEL_W, PANEL_H, a);
        g.fill(panelX + SIDEBAR_W + 4, py + HEADER_H, panelX + SIDEBAR_W + 5, py + PANEL_H - 8,
                DesignTokens.border(a * 0.6F));

        g.drawString(font, BlazeClient.NAME, panelX + 14, py + 12, DesignTokens.text(a));
        g.drawString(font, tab.label, panelX + SIDEBAR_W + 16, py + 12, DesignTokens.textSecondary(a));
        g.drawString(font, "v" + BlazeClient.VERSION, panelX + PANEL_W - 100, py + 12, DesignTokens.textSecondary(a * 0.8F));

        if (tab == Tab.ABOUT) {
            int ax = panelX + SIDEBAR_W + 16, ay = py + HEADER_H + 12;
            g.drawString(font, "BlazeMC Client", ax, ay, DesignTokens.TEXT);
            g.drawString(font, "Premium legit Fabric client", ax, ay + 14, DesignTokens.TEXT_SECONDARY);
            g.drawString(font, "Minecraft 1.21.11 · Java 21", ax, ay + 30, DesignTokens.TEXT_SECONDARY);
            g.drawString(font, "RIGHT SHIFT — in-game menu", ax, ay + 46, DesignTokens.TEXT_SECONDARY);
            g.drawString(font, "Discord: dsc.gg/blazemcro", ax, ay + 66, DesignTokens.TEXT_SECONDARY);
        }

        super.render(g, mx, my, pt);
        if (search != null && tab == Tab.MODULES) search.renderBackground(g);
    }

    @Override
    public void onClose() {
        BlazeConfig.save();
        CrosshairManager.save();
        HudManager.setEditorMode(false);
        minecraft.setScreen(parent);
    }

    @Override
    public boolean mouseScrolled(double mx, double my, double sx, double sy) {
        scroll = Math.max(0, scroll - (float) sy * 10);
        rebuild();
        return true;
    }

    @Override
    public boolean isPauseScreen() { return false; }

    enum Tab {
        HUD("HUD"), MODULES("Modules"), THEMES("Themes"), CROSSHAIR("Crosshair"),
        SETTINGS("Settings"), PROFILES("Profiles"), ABOUT("About");
        final String label;
        Tab(String l) { label = l; }
    }
}
