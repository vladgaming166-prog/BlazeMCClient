package com.blazemc.client.gui.screen;

import com.blazemc.client.gui.BlazeTheme;
import com.blazemc.client.gui.components.BlazeButton;
import com.blazemc.client.mods.ModManager;
import com.blazemc.client.mods.ModModule;
import com.blazemc.client.render.BlurRenderer;
import com.blazemc.client.render.RenderUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.List;

public class BlazeModsScreen extends Screen {
    private final Screen parent;
    private int scrollOffset;

    public BlazeModsScreen(Screen parent) {
        super(Component.translatable("blazemc.menu.mods"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        List<ModModule> mods = ModManager.getModules();
        int startY = 60 - scrollOffset;
        int colWidth = (width - 60) / 2;
        for (int i = 0; i < mods.size(); i++) {
            ModModule mod = mods.get(i);
            int col = i % 2;
            int row = i / 2;
            int x = 20 + col * (colWidth + 20);
            int y = startY + row * 36;
            addRenderableWidget(new BlazeButton(x, y, colWidth, 28,
                    Component.literal(mod.getName() + (mod.isEnabled() ? " ✓" : "")),
                    b -> {
                        mod.toggle();
                        init();
                    }));
        }
        addRenderableWidget(new BlazeButton(width / 2 - 50, height - 30, 100, 20, Component.literal("Back"),
                b -> onClose()));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        BlurRenderer.renderBackdrop(graphics, width, height, 6.0F);
        graphics.drawCenteredString(font, getTitle(), width / 2, 20, BlazeTheme.ACCENT);
        graphics.drawCenteredString(font, "Legit modules only — no unfair advantages", width / 2, 36, BlazeTheme.TEXT_MUTED);
        RenderUtil.drawGlassPanel(graphics, 10, 50, width - 20, height - 90, BlazeTheme.CORNER_RADIUS, 0.7F);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public void onClose() {
        minecraft.setScreen(parent);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        scrollOffset = Math.max(0, scrollOffset - (int) scrollY * 12);
        init();
        return true;
    }
}
