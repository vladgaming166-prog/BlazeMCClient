package com.blazemc.client.gui.screen;

import com.blazemc.client.animation.AnimatedFloat;
import com.blazemc.client.client.BlazeClient;
import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.gui.BlazeTheme;
import com.blazemc.client.gui.components.BlazeButton;
import com.blazemc.client.render.BlurRenderer;
import com.blazemc.client.render.ParticleEngine;
import com.blazemc.client.render.RenderUtil;
import com.blazemc.client.util.ColorUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;

public class BlazeMainMenuScreen extends TitleScreen {
    private final Screen parent;
    private final AnimatedFloat fadeIn = new AnimatedFloat(0, 4.0F);
    private final AnimatedFloat logoPulse = new AnimatedFloat(0, 2.0F);
    private int tick;

    public BlazeMainMenuScreen() {
        this(null);
    }

    public BlazeMainMenuScreen(Screen parent) {
        super(false);
        this.parent = parent;
        fadeIn.setInstant(0);
        logoPulse.setInstant(0);
    }

    @Override
    protected void init() {
        int centerX = width / 2;
        int buttonWidth = 200;
        int buttonHeight = 24;
        int startY = height / 2 + 10;
        int gap = 28;

        addRenderableWidget(new BlazeButton(centerX - buttonWidth / 2, startY, buttonWidth, buttonHeight,
                Component.translatable("blazemc.menu.singleplayer"),
                b -> minecraft.setScreen(new SelectWorldScreen(this))));

        addRenderableWidget(new BlazeButton(centerX - buttonWidth / 2, startY + gap, buttonWidth, buttonHeight,
                Component.translatable("blazemc.menu.multiplayer"),
                b -> minecraft.setScreen(new JoinMultiplayerScreen(this))));

        addRenderableWidget(new BlazeButton(centerX - buttonWidth / 2, startY + gap * 2, buttonWidth, buttonHeight,
                Component.translatable("blazemc.menu.mods"),
                b -> minecraft.setScreen(new BlazeModsScreen(this))));

        addRenderableWidget(new BlazeButton(centerX - buttonWidth / 2, startY + gap * 3, buttonWidth, buttonHeight,
                Component.translatable("blazemc.menu.options"),
                b -> minecraft.setScreen(new net.minecraft.client.gui.screens.options.OptionsScreen(this, minecraft.options))));

        addRenderableWidget(new BlazeButton(centerX - buttonWidth / 2, startY + gap * 4, buttonWidth, buttonHeight,
                Component.translatable("blazemc.menu.exit"),
                b -> minecraft.stop()));

        addRenderableWidget(new BlazeButton(12, height - 36, 90, 22,
                Component.translatable("blazemc.menu.discord"),
                b -> Util.getPlatform().openUri(BlazeConfig.getString("general.discord_url", "https://discord.gg/blazemc"))));

        addRenderableWidget(new BlazeButton(width - 102, height - 36, 90, 22,
                Component.translatable("blazemc.menu.settings"),
                b -> minecraft.setScreen(new BlazeSettingsScreen(this))));
    }

    @Override
    public void tick() {
        tick++;
        fadeIn.setTarget(1.0F);
        fadeIn.update(0.05F);
        logoPulse.setTarget((float) (Math.sin(tick * 0.05) * 0.5 + 0.5));
        logoPulse.update(0.08F);
        if (tick % 8 == 0) {
            ParticleEngine.spawn(0, 0, width, height, 2);
        }
        ParticleEngine.tick();
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderCustomBackground(graphics);
        BlurRenderer.renderBackdrop(graphics, width, height, (float) BlazeConfig.getDouble("graphics.blur_strength", 8.0));
        ParticleEngine.render(graphics, width, height);

        float alpha = fadeIn.get();
        int titleColor = ColorUtil.withAlpha(BlazeTheme.ACCENT, alpha);
        int subtitleColor = ColorUtil.withAlpha(BlazeTheme.TEXT_MUTED, alpha);

        String title = BlazeClient.NAME;
        int titleWidth = font.width(title);
        float scale = 2.0F + logoPulse.get() * 0.08F;
        graphics.pose().pushMatrix();
        graphics.pose().translate(width / 2.0F, height / 2.0F - 80);
        graphics.pose().scale(scale, scale);
        graphics.drawString(font, title, -titleWidth / 2, 0, titleColor);
        graphics.pose().popMatrix();

        graphics.drawCenteredString(font, "Premium • Legit • Fast", width / 2, height / 2 - 42, subtitleColor);
        graphics.drawCenteredString(font, "v" + BlazeClient.VERSION, width / 2, height - 52, subtitleColor);

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    protected void renderCustomBackground(GuiGraphics graphics) {
        graphics.fillGradient(0, 0, width, height,
                ColorUtil.withAlpha(BlazeTheme.DARKER, 1.0F),
                ColorUtil.withAlpha(BlazeTheme.DARK, 1.0F));
        for (int i = 0; i < 6; i++) {
            int y = (tick * 2 + i * 80) % (height + 100) - 50;
            RenderUtil.fillRounded(graphics, -50, y, width + 100, 2, 1,
                    ColorUtil.withAlpha(BlazeTheme.ACCENT, 0.04F + i * 0.01F));
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
