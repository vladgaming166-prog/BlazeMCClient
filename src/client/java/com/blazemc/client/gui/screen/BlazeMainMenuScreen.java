package com.blazemc.client.gui.screen;

import com.blazemc.client.animation.AnimatedFloat;
import com.blazemc.client.client.BlazeClient;
import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.config.ProfileManager;
import com.blazemc.client.gui.components.BlazeButton;
import com.blazemc.client.gui.design.DesignTokens;
import com.blazemc.client.gui.design.UiRender;
import com.blazemc.client.util.ColorUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;

public class BlazeMainMenuScreen extends TitleScreen {
    private final AnimatedFloat fade = new AnimatedFloat(0, DesignTokens.ANIM_NORMAL);
    private final AnimatedFloat loader = new AnimatedFloat(0, 6.0F);
    private int tick;

    public BlazeMainMenuScreen() { super(false); }

    @Override
    protected void init() {
        int bw = 180, bh = 22, cx = width / 2 - bw / 2, y = height / 2 - 4, g = 28;
        addRenderableWidget(new BlazeButton(cx, y, bw, bh, Component.literal("Singleplayer"),
                b -> minecraft.setScreen(new SelectWorldScreen(this))));
        addRenderableWidget(new BlazeButton(cx, y + g, bw, bh, Component.literal("Multiplayer"),
                b -> minecraft.setScreen(new JoinMultiplayerScreen(this))));
        addRenderableWidget(new BlazeButton(cx, y + g * 2, bw, bh, Component.literal("Client"),
                b -> minecraft.setScreen(new BlazeClientGui(this))));
        addRenderableWidget(new BlazeButton(cx, y + g * 3, bw, bh, Component.literal("Options"),
                b -> minecraft.setScreen(new net.minecraft.client.gui.screens.options.OptionsScreen(this, minecraft.options))));
        addRenderableWidget(new BlazeButton(cx, y + g * 4, bw, bh, Component.literal("Quit"),
                b -> minecraft.stop()));

        addRenderableWidget(new BlazeButton(14, height - 30, 64, 20, Component.literal("Discord"),
                b -> Util.getPlatform().openUri(BlazeConfig.getString("general.discord_url", "https://discord.gg/blazemc"))));
        addRenderableWidget(new BlazeButton(width - 78, height - 30, 64, 20, Component.literal("News"),
                b -> {}));
    }

    @Override
    public void tick() {
        tick++;
        fade.setTarget(1.0F);
        fade.update(0.05F);
        loader.setTarget((tick % 80) / 80.0F);
        loader.update(0.08F);
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float pt) {
        UiRender.fillBackdrop(g, width, height);
        float a = fade.get();

        g.drawCenteredString(font, BlazeClient.NAME, width / 2, height / 2 - 72, DesignTokens.text(a));
        g.drawCenteredString(font, "Legit · Minimal · Fast", width / 2, height / 2 - 58, DesignTokens.textSecondary(a));

        int fps = minecraft.getFps();
        g.drawString(font, fps + " fps", 14, 12, DesignTokens.textSecondary(0.85F));
        g.drawString(font, ProfileManager.getActiveProfile(), width - 14 - font.width(ProfileManager.getActiveProfile()), 12,
                DesignTokens.textSecondary(0.85F));
        g.drawCenteredString(font, "v" + BlazeClient.VERSION, width / 2, height - 38, DesignTokens.textSecondary(0.7F));

        int lx = width / 2 - 30;
        int ly = height - 26;
        g.fill(lx, ly, lx + 60, ly + 2, ColorUtil.withAlpha(DesignTokens.BORDER, 0.6F));
        g.fill(lx, ly, lx + (int) (60 * loader.get()), ly + 2, DesignTokens.TEXT);

        super.render(g, mx, my, pt);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
