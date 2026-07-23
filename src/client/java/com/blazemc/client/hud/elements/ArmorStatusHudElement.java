package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import com.blazemc.client.performance.RenderCache;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

public final class ArmorStatusHudElement extends HudElement {
    public ArmorStatusHudElement(boolean defaultEnabled) {
        super("armor", "Armor", 6, 40, defaultEnabled);
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        String label = RenderCache.get("hud:armor", () -> {
            var p = Minecraft.getInstance().player;
            if (p == null) return "0 armor";
            int n = 0;
            for (EquipmentSlot s : EquipmentSlot.values()) {
                if (s.getType() == EquipmentSlot.Type.HUMANOID_ARMOR && !p.getItemBySlot(s).isEmpty()) n++;
            }
            return n + " armor";
        });
        drawPill(graphics, label);
    }
}
