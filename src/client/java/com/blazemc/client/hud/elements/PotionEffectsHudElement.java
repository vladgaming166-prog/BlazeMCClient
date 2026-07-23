package com.blazemc.client.hud.elements;

import com.blazemc.client.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.effect.MobEffectInstance;

import java.util.Collection;

public class PotionEffectsHudElement extends HudElement {
    public PotionEffectsHudElement() {
        super("potions", "Potion Effects", 4, 190);
        width = 120;
        height = 60;
    }

    @Override
    public void render(GuiGraphics graphics, float tickDelta) {
        drawBackground(graphics);
        Minecraft client = Minecraft.getInstance();
        if (client.player == null) return;
        Collection<MobEffectInstance> effects = client.player.getActiveEffects();
        int yOff = y + 4;
        for (MobEffectInstance effect : effects) {
            String name = effect.getEffect().value().getDisplayName().getString();
            int secs = effect.getDuration() / 20;
            graphics.drawString(client.font, name + " " + secs + "s", x + 4, yOff,
                    com.blazemc.client.util.ColorUtil.withAlpha(com.blazemc.client.gui.BlazeTheme.TEXT, alphaAnim.get()));
            yOff += 10;
            if (yOff > y + height - 10) break;
        }
    }
}
