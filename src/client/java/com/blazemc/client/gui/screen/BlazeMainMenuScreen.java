package com.blazemc.client.gui.screen;

import com.blazemc.client.animation.AnimatedFloat;
import com.blazemc.client.client.BlazeClient;
import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.gui.BlazeTheme;
import com.blazemc.client.gui.components.BlazeButton;
import com.blazemc.client.gui.screen.BlazeClientGui;
import com.blazemc.client.render.BlurRenderer;
import com.blazemc.client.render.ParticleEngine;
import com.blazemc.client.render.RenderUtil;
import com.blazemc.client.util.ColorUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import com.blazemc.client.config.ProfileManager;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;

public class BlazeMainMenuScreen extends TitleScreen {
    private final Screen parent;
    private final AnimatedFloat fadeIn = new AnimatedFloat(0, 5.0F);
    private final AnimatedFloat logoPulse = new AnimatedFloat(0, 2.5F);
    private final AnimatedFloat loaderSpin = new AnimatedFloat(0, 3.0F);
    private int tick;

    public BlazeMainMenuScreen() {
        this(null);
    }

    public BlazeMainMenuScreen(Screen parent) {
        super(false);
        this.parent = parent;
        fadeIn.setInstant(0);
    }

    @Override
    protected void init() {
        int panelW = 210;
        int panelX = width / 2 - panelW / 2;
        int startY = height / 2 - 10;
        int gap = 30;
        int btnH = 26;

        addRenderableWidget(new BlazeButton(panelX, startY, panelW, btnH,
                Component.translatable("blazemc.menu.singleplayer"),
                b -> minecraft.setScreen(new SelectWorldScreen(this))));
        addRenderableWidget(new BlazeButton(panelX, startY + gap, panelW, btnH,
                Component.translatable("blazemc.menu.multiplayer"),
                b -> minecraft.setScreen(new JoinMultiplayerScreen(this))));
        addRenderableWidget(new BlazeButton(panelX, startY + gap * 2, panelW, btnH,
                Component.translatable("blazemc.menu.mods"),
                b -> minecraft.setScreen(new BlazeClientGui(this))));
        addRenderableWidget(new BlazeButton(panelX, startY + gap * 3, panelW, btnH,
                Component.translatable("blazemc.menu.options"),
                b -> minecraft.setScreen(new net.minecraft.client.gui.screens.options.OptionsScreen(this, minecraft.options))));
        addRenderableWidget(new BlazeButton(panelX, startY + gap * 4, panelW, btnH,
                Component.translatable("blazemc.menu.exit"),
                b -> minecraft.stop()));

        addRenderableWidget(new BlazeButton(14, height - 38, 76, 22,
                Component.translatable("blazemc.menu.discord"),
                b -> Util.getPlatform().openUri(BlazeConfig.getString("general.discord_url", "https://discord.gg/blazemc"))));
        addRenderableWidget(new BlazeButton(98, height - 38, 76, 22, Component.literal("News"),
                b -> {}));
        addRenderableWidget(new BlazeButton(width - 168, height - 38, 76, 22,
                Component.literal("Profile"),
                b -> {}));
        addRenderableWidget(new BlazeButton(width - 86, height - 38, 72, 22,
                Component.translatable("blazemc.menu.settings"),
                b -> minecraft.setScreen(new BlazeSettingsScreen(this))));
    }

    @Override
    public void tick() {
        tick++;
        fadeIn.setTarget(1.0F);
        fadeIn.update(0.04F);
        logoPulse.setTarget((float) (Math.sin(tick * 0.04) * 0.5 + 0.5));
        logoPulse.update(0.07F);
        loaderSpin.setTarget((tick * 4) % 360 / 360.0F);
        loaderSpin.update(0.1F);
        if (tick % 6 == 0) ParticleEngine.spawn(0, 0, width, height, 1);
        ParticleEngine.tick();
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderCustomBackground(graphics);
        BlurRenderer.renderBackdrop(graphics, width, height, (float) BlazeConfig.getDouble("graphics.blur_strength", 6.0));
        ParticleEngine.render(graphics, width, height);

        float alpha = fadeIn.get();
        int accent = ColorUtil.withAlpha(BlazeTheme.ACCENT, alpha);
        int muted = ColorUtil.withAlpha(BlazeTheme.TEXT_MUTED, alpha);

        String title = BlazeClient.NAME;
        int titleW = font.width(title);
        float scale = 2.2F + logoPulse.get() * 0.06F;
        graphics.pose().pushMatrix();
        graphics.pose().translate(width / 2.0F, height / 2.0F - 108);
        graphics.pose().scale(scale, scale);
        graphics.drawString(font, title, -titleW / 2, 0, accent);
        graphics.pose().popMatrix();

        graphics.drawCenteredString(font, "Premium Legit PvP", width / 2, height / 2 - 58, muted);
        graphics.drawString(font, "FPS " + minecraft.getFps(), 14, 12, muted);
        graphics.drawString(font, "Profile: " + ProfileManager.getActiveProfile(), width - 14 - font.width("Profile: " + ProfileManager.getActiveProfile()), 12, muted);
        graphics.drawCenteredString(font, "v" + BlazeClient.VERSION + "  •  Fabric 1.21.11", width / 2, height - 56, muted);

        int lx = width / 2;
        int ly = height - 42;
        RenderUtil.fillRounded(graphics, lx - 24, ly, 48, 3, 2, ColorUtil.withAlpha(BlazeTheme.GRAY, 0.5F * alpha));
        int fill = (int) (48 * loaderSpin.get());
        RenderUtil.fillRounded(graphics, lx - 24, ly, fill, 3, 2, accent);

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    protected void renderCustomBackground(GuiGraphics graphics) {
        graphics.fillGradient(0, 0, width, height,
                ColorUtil.withAlpha(BlazeTheme.DARKER, 1.0F),
                ColorUtil.withAlpha(BlazeTheme.DARK, 1.0F));
        for (int i = 0; i < 5; i++) {
            int y = (tick + i * 70) % (height + 80) - 40;
            RenderUtil.fillRounded(graphics, -40, y, width + 80, 1, 1,
                    ColorUtil.withAlpha(BlazeTheme.ACCENT, 0.03F + i * 0.008F));
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
