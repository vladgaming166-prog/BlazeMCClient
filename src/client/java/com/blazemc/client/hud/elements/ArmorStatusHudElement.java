package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

public class ArmorStatusHudElement extends HudElement {
    public ArmorStatusHudElement(boolean defaultEnabled) {
        super("armor", "Armor", 4, 200, defaultEnabled);
        width = 100;
        height = 48;
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPremiumCard(graphics);
        Minecraft client = Minecraft.getInstance();
        if (client.player == null) return;
        EquipmentSlot[] slots = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
        int yOff = y + 4;
        for (EquipmentSlot slot : slots) {
            ItemStack stack = client.player.getItemBySlot(slot);
            if (!stack.isEmpty()) {
                graphics.renderItem(stack, x + 4, yOff);
                graphics.renderItemDecorations(client.font, stack, x + 4, yOff);
                yOff += 10;
            }
        }
    }
}
