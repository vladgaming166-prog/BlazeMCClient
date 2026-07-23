package com.blazemc.client.gui.components;

import com.blazemc.client.animation.AnimatedColor;
import com.blazemc.client.animation.AnimatedFloat;
import com.blazemc.client.gui.BlazeTheme;
import com.blazemc.client.render.RenderUtil;
import com.blazemc.client.util.ColorUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;

public class BlazeButton extends Button {
    private final AnimatedFloat hoverAnim = new AnimatedFloat(0, 12.0F);
    private final AnimatedColor bgColor = new AnimatedColor(BlazeTheme.GRAY);
    private final int accentColor;
    private boolean wasHovered;

    public BlazeButton(int x, int y, int width, int height, Component message, OnPress onPress) {
        this(x, y, width, height, message, onPress, BlazeTheme.ACCENT);
    }

    public BlazeButton(int x, int y, int width, int height, Component message, OnPress onPress, int accentColor) {
        super(x, y, width, height, message, onPress, DEFAULT_NARRATION);
        this.accentColor = accentColor;
    }

    @Override
    public void onPress(InputWithModifiers inputWithModifiers) {
        playClickSound();
        super.onPress(inputWithModifiers);
    }

    private void playClickSound() {
        Minecraft.getInstance().getSoundManager().play(
                SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.15F));
    }

    @Override
    protected void renderContents(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        boolean hovered = isHoveredOrFocused();
        if (hovered && !wasHovered) {
            Minecraft.getInstance().getSoundManager().play(
                    SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.4F));
        }
        wasHovered = hovered;

        hoverAnim.setTarget(hovered ? 1.0F : 0.0F);
        hoverAnim.update(partialTick * 0.06F);
        float h = hoverAnim.get();

        int base = ColorUtil.lerp(BlazeTheme.GRAY, BlazeTheme.LIGHT_GRAY, h);
        int glow = ColorUtil.withAlpha(accentColor, 0.12F + h * 0.4F);
        bgColor.setTarget(base);
        bgColor.update(partialTick * 0.06F);

        float lift = h * 1.5F;
        int bx = getX();
        int by = getY() - (int) lift;

        if (h > 0.02F) {
            RenderUtil.drawGlow(graphics, bx, by, getWidth(), getHeight(), BlazeTheme.BUTTON_RADIUS, accentColor, h * 0.7F);
        }
        RenderUtil.drawShadow(graphics, bx, by, getWidth(), getHeight(), BlazeTheme.BUTTON_RADIUS);
        RenderUtil.fillRounded(graphics, bx, by, getWidth(), getHeight(), BlazeTheme.BUTTON_RADIUS, bgColor.get());
        RenderUtil.drawRoundedBorder(graphics, bx, by, getWidth(), getHeight(), BlazeTheme.BUTTON_RADIUS, glow);

        int textColor = active ? BlazeTheme.TEXT : BlazeTheme.TEXT_MUTED;
        graphics.drawCenteredString(Minecraft.getInstance().font, getMessage(),
                bx + getWidth() / 2, by + (getHeight() - 8) / 2, textColor);
    }
}
