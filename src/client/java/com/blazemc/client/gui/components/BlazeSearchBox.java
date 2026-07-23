package com.blazemc.client.gui.components;

import com.blazemc.client.gui.BlazeTheme;
import com.blazemc.client.render.RenderUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;

public class BlazeSearchBox extends EditBox {
    public BlazeSearchBox(int x, int y, int width, int height, Component hint) {
        super(Minecraft.getInstance().font, x, y, width, height, hint);
        setHint(hint);
        setBordered(false);
        setTextColor(BlazeTheme.TEXT);
        setTextColorUneditable(BlazeTheme.TEXT_MUTED);
    }

    public void renderBackground(GuiGraphics graphics) {
        RenderUtil.drawGlassPanel(graphics, getX() - 4, getY() - 2, getWidth() + 8, getHeight() + 4, BlazeTheme.BUTTON_RADIUS, 0.7F);
    }
}
