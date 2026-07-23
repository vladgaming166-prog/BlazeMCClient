package com.blazemc.client.gui.components;

import com.blazemc.client.animation.AnimatedColor;
import com.blazemc.client.animation.AnimatedFloat;
import com.blazemc.client.gui.BlazeTheme;
import com.blazemc.client.render.RenderUtil;
import com.blazemc.client.util.ColorUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

public class BlazeButton extends Button {
    private final AnimatedFloat hoverAnim = new AnimatedFloat(0, 10.0F);
    private final AnimatedColor bgColor = new AnimatedColor(BlazeTheme.GRAY);
    private final int accentColor;

    public BlazeButton(int x, int y, int width, int height, Component message, OnPress onPress) {
        this(x, y, width, height, message, onPress, BlazeTheme.ACCENT);
    }

    public BlazeButton(int x, int y, int width, int height, Component message, OnPress onPress, int accentColor) {
        super(x, y, width, height, message, onPress, DEFAULT_NARRATION);
        this.accentColor = accentColor;
    }

    @Override
    protected void renderContents(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        hoverAnim.setTarget(isHoveredOrFocused() ? 1.0F : 0.0F);
        hoverAnim.update(partialTick * 0.05F);
        float h = hoverAnim.get();

        int base = ColorUtil.lerp(BlazeTheme.GRAY, BlazeTheme.LIGHT_GRAY, h);
        int glow = ColorUtil.withAlpha(accentColor, 0.15F + h * 0.35F);
        bgColor.setTarget(base);
        bgColor.update(partialTick * 0.05F);

        if (h > 0.01F) {
            RenderUtil.drawGlow(graphics, getX(), getY(), getWidth(), getHeight(), BlazeTheme.BUTTON_RADIUS, accentColor, h);
        }

        RenderUtil.drawShadow(graphics, getX(), getY(), getWidth(), getHeight(), BlazeTheme.BUTTON_RADIUS);
        RenderUtil.fillRounded(graphics, getX(), getY(), getWidth(), getHeight(), BlazeTheme.BUTTON_RADIUS, bgColor.get());
        RenderUtil.drawRoundedBorder(graphics, getX(), getY(), getWidth(), getHeight(), BlazeTheme.BUTTON_RADIUS, glow);

        int textColor = active ? BlazeTheme.TEXT : BlazeTheme.TEXT_MUTED;
        graphics.drawCenteredString(Minecraft.getInstance().font, getMessage(), getX() + getWidth() / 2, getY() + (getHeight() - 8) / 2, textColor);
    }
}
