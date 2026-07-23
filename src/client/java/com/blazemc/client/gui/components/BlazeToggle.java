package com.blazemc.client.gui.components;

import com.blazemc.client.gui.BlazeTheme;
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

    public BlazeToggle(int x, int y, int width, int height, Component label, boolean initial, Runnable onToggle) {
        super(x, y, width, height, label);
        this.value = initial;
        this.onToggle = onToggle;
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        int trackColor = value ? com.blazemc.client.util.ColorUtil.withAlpha(BlazeTheme.ACCENT, 0.8F) : BlazeTheme.LIGHT_GRAY;
        int knobX = value ? getX() + getWidth() - 18 : getX() + 2;
        RenderUtil.fillRounded(graphics, getX(), getY() + 4, getWidth(), getHeight() - 8, 10, trackColor);
        RenderUtil.fillRounded(graphics, knobX, getY() + 2, 16, getHeight() - 4, 8, BlazeTheme.TEXT);
        graphics.drawString(Minecraft.getInstance().font, getMessage(), getX() + getWidth() + 8, getY() + (getHeight() - 8) / 2, BlazeTheme.TEXT);
    }

    @Override
    public void onClick(MouseButtonEvent event, boolean doubleClick) {
        value = !value;
        if (onToggle != null) {
            onToggle.run();
        }
    }

    public boolean getValue() {
        return value;
    }

    public void setValue(boolean value) {
        this.value = value;
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput builder) {
        builder.add(net.minecraft.client.gui.narration.NarratedElementType.TITLE, getMessage());
    }
}
