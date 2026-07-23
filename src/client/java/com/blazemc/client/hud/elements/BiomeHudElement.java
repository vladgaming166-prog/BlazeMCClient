package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;

public class BiomeHudElement extends HudElement {
    public BiomeHudElement(boolean defaultEnabled) {
        super("biome", "Biome", 4, 260, defaultEnabled);
        width = 130;
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawPremiumCard(graphics);
        Minecraft client = Minecraft.getInstance();
        if (client.player == null || client.level == null) {
            drawLabel(graphics, "Biome: —");
            return;
        }
        BlockPos pos = client.player.blockPosition();
        Holder<Biome> biome = client.level.getBiome(pos);
        String name = biome.unwrapKey().map(k -> k.identifier().getPath()).orElse("unknown");
        drawLabel(graphics, "Biome: " + name);
    }
}
