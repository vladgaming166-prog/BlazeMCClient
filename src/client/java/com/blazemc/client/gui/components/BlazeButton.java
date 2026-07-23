package com.blazemc.client.gui.components;

import com.blazemc.client.animation.AnimatedFloat;
import com.blazemc.client.gui.design.DesignTokens;
import com.blazemc.client.gui.design.UiRender;
import com.blazemc.client.util.ColorUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;

public class BlazeButton extends Button {
    private final AnimatedFloat hover = new AnimatedFloat(0, DesignTokens.ANIM_FAST);
    private boolean selected;
    private Integer swatchColor;

    public BlazeButton(int x, int y, int w, int h, Component msg, OnPress press) {
        super(x, y, w, h, msg, press, DEFAULT_NARRATION);
    }

    public BlazeButton asSwatch(int color) {
        this.swatchColor = color;
        return this;
    }

    public BlazeButton setSelected(boolean selected) {
        this.selected = selected;
        return this;
    }

    @Override
    public void onPress(InputWithModifiers input) {
        Minecraft.getInstance().getSoundManager().play(
                SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 0.9F));
        super.onPress(input);
    }

    @Override
    protected void renderContents(GuiGraphics g, int mx, int my, float pt) {
        hover.setTarget(isHoveredOrFocused() || selected ? 1.0F : 0.0F);
        hover.update(pt * 0.07F);
        float h = hover.get();
        if (swatchColor != null) {
            g.fill(getX() + 2, getY() + 2, getX() + getWidth() - 2, getY() + getHeight() - 2, swatchColor);
            UiRender.thinBorder(g, getX(), getY(), getWidth(), getHeight(), DesignTokens.RADIUS_SM,
                    DesignTokens.border(0.5F + h * 0.4F));
            return;
        }
        int bg = ColorUtil.lerp(DesignTokens.card(0.75F), DesignTokens.border(0.9F), h);
        UiRender.fillCard(g, getX(), getY(), getWidth(), getHeight(), DesignTokens.RADIUS_SM, 0.85F);
        g.fill(getX(), getY(), getX() + getWidth(), getY() + getHeight(), ColorUtil.withAlpha(bg, 0.35F));
        g.drawCenteredString(Minecraft.getInstance().font, getMessage(),
                getX() + getWidth() / 2, getY() + (getHeight() - 8) / 2,
                h > 0.1F ? DesignTokens.TEXT : DesignTokens.TEXT_SECONDARY);
    }
}
