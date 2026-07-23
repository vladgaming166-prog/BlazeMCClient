package com.blazemc.client.gui.components;

import com.blazemc.client.gui.BlazeTheme;
import com.blazemc.client.render.RenderUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

import java.util.function.Consumer;

public class BlazeSlider extends AbstractWidget {
    private double value;
    private final double min;
    private final double max;
    private final Consumer<Double> onChange;

    public BlazeSlider(int x, int y, int width, int height, Component label, double min, double max, double initial, Consumer<Double> onChange) {
        super(x, y, width, height, label);
        this.min = min;
        this.max = max;
        this.value = initial;
        this.onChange = onChange;
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        RenderUtil.fillRounded(graphics, getX(), getY() + getHeight() / 2 - 2, getWidth(), 4, 2, BlazeTheme.LIGHT_GRAY);
        int fillWidth = (int) (getWidth() * getNormalized());
        RenderUtil.fillRounded(graphics, getX(), getY() + getHeight() / 2 - 2, fillWidth, 4, 2, BlazeTheme.ACCENT);
        int knobX = getX() + fillWidth - 4;
        RenderUtil.fillRounded(graphics, knobX, getY() + getHeight() / 2 - 6, 8, 12, 4, BlazeTheme.TEXT);
        String text = getMessage().getString() + ": " + String.format("%.2f", value);
        graphics.drawString(Minecraft.getInstance().font, text, getX(), getY() - 10, BlazeTheme.TEXT_MUTED);
    }

    private double getNormalized() {
        return (value - min) / (max - min);
    }

    @Override
    public void onClick(MouseButtonEvent event, boolean doubleClick) {
        updateValue(event.x());
    }

    @Override
    protected void onDrag(MouseButtonEvent event, double dragX, double dragY) {
        updateValue(event.x());
    }

    private void updateValue(double mouseX) {
        double normalized = (mouseX - getX()) / getWidth();
        value = min + Math.max(0, Math.min(1, normalized)) * (max - min);
        if (onChange != null) {
            onChange.accept(value);
        }
    }

    public double getValue() {
        return value;
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput builder) {
        builder.add(net.minecraft.client.gui.narration.NarratedElementType.TITLE, getMessage());
    }
}
