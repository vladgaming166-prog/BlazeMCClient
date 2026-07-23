package com.blazemc.client.gui.components;

import com.blazemc.client.gui.design.DesignTokens;
import com.blazemc.client.gui.design.UiRender;
import com.blazemc.client.render.RenderUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class BlazeToggle extends AbstractWidget {
    private boolean value;
    private final Runnable onToggle;

    public BlazeToggle(int x, int y, int w, int h, Component label, boolean initial, Runnable onToggle) {
        super(x, y, w, h, label);
        this.value = initial;
        this.onToggle = onToggle;
    }

    @Override
    protected void renderWidget(GuiGraphics g, int mx, int my, float pt) {
        int track = value ? DesignTokens.BORDER : DesignTokens.CARD;
        int knobX = value ? getX() + getWidth() - 14 : getX() + 2;
        RenderUtil.fillRounded(g, getX(), getY() + 5, getWidth(), getHeight() - 10, 8, track | 0xFF000000);
        RenderUtil.fillRounded(g, knobX, getY() + 3, 12, getHeight() - 6, 6, DesignTokens.TEXT);
        g.drawString(Minecraft.getInstance().font, getMessage(), getX() + getWidth() + 8,
                getY() + (getHeight() - 8) / 2, DesignTokens.TEXT_SECONDARY);
    }

    @Override
    public void onClick(MouseButtonEvent e, boolean dbl) {
        value = !value;
        if (onToggle != null) onToggle.run();
    }

    public boolean getValue() { return value; }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput b) {
        b.add(net.minecraft.client.gui.narration.NarratedElementType.TITLE, getMessage());
    }
}
