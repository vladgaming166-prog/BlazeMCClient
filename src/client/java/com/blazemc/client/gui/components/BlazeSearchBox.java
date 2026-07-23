package com.blazemc.client.gui.components;

import com.blazemc.client.gui.design.DesignTokens;
import com.blazemc.client.render.RenderUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;

public class BlazeSearchBox extends EditBox {
    public BlazeSearchBox(int x, int y, int w, int h, Component hint) {
        super(Minecraft.getInstance().font, x, y, w, h, hint);
        setHint(hint);
        setBordered(false);
        setTextColor(DesignTokens.TEXT);
        setTextColorUneditable(DesignTokens.TEXT_SECONDARY);
    }

    public void renderBackground(GuiGraphics g) {
        com.blazemc.client.gui.design.UiRender.fillCard(g, getX() - 2, getY() - 2,
                getWidth() + 4, getHeight() + 4, DesignTokens.RADIUS_SM, 0.8F);
    }
}
