package com.blazemc.client.gui.components;

import com.blazemc.client.gui.design.DesignTokens;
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
    private final double min, max;
    private final Consumer<Double> onChange;

    public BlazeSlider(int x, int y, int w, int h, Component label, double min, double max, double init, Consumer<Double> onChange) {
        super(x, y, w, h, label);
        this.min = min; this.max = max; this.value = init; this.onChange = onChange;
    }

    @Override
    protected void renderWidget(GuiGraphics g, int mx, int my, float pt) {
        RenderUtil.fillRounded(g, getX(), getY() + getHeight() / 2 - 1, getWidth(), 2, 1, DesignTokens.BORDER);
        int fw = (int) (getWidth() * norm());
        RenderUtil.fillRounded(g, getX(), getY() + getHeight() / 2 - 1, fw, 2, 1, DesignTokens.TEXT);
        RenderUtil.fillRounded(g, getX() + fw - 3, getY() + getHeight() / 2 - 4, 6, 8, 3, DesignTokens.TEXT);
        g.drawString(Minecraft.getInstance().font, getMessage().getString() + " " + String.format("%.1f", value),
                getX(), getY() - 10, DesignTokens.TEXT_SECONDARY);
    }

    private double norm() { return (value - min) / (max - min); }

    @Override
    public void onClick(MouseButtonEvent e, boolean dbl) { update(e.x()); }

    @Override
    protected void onDrag(MouseButtonEvent e, double dx, double dy) { update(e.x()); }

    private void update(double mx) {
        double n = Math.max(0, Math.min(1, (mx - getX()) / getWidth()));
        value = min + n * (max - min);
        if (onChange != null) onChange.accept(value);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput b) {
        b.add(net.minecraft.client.gui.narration.NarratedElementType.TITLE, getMessage());
    }
}
