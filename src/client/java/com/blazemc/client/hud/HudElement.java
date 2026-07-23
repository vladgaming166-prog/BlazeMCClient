package com.blazemc.client.hud;

import com.blazemc.client.animation.AnimatedFloat;
import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.gui.BlazeTheme;
import com.blazemc.client.render.RenderUtil;
import com.blazemc.client.util.ColorUtil;
import com.blazemc.client.util.MathUtil;
import com.google.gson.JsonObject;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public abstract class HudElement {
    protected final String id;
    protected final String name;
    protected int x;
    protected int y;
    protected int width = 80;
    protected int height = 20;
    protected boolean enabled = true;
    protected boolean visible = true;
    protected final AnimatedFloat alphaAnim = new AnimatedFloat(1.0F, 12.0F);

    protected HudElement(String id, String name, int defaultX, int defaultY) {
        this.id = id;
        this.name = name;
        this.x = defaultX;
        this.y = defaultY;
    }

    public abstract void render(GuiGraphics graphics, float tickDelta);

    public void tick() {
        alphaAnim.setTarget(visible && enabled ? 1.0F : 0.0F);
        alphaAnim.update(0.05F);
    }

    protected void drawBackground(GuiGraphics graphics) {
        if (alphaAnim.get() < 0.01F) return;
        int bg = ColorUtil.withAlpha(BlazeTheme.DARK, 0.65F * alphaAnim.get());
        int border = ColorUtil.withAlpha(BlazeTheme.ACCENT, 0.25F * alphaAnim.get());
        RenderUtil.fillRounded(graphics, x, y, width, height, 4, bg);
        RenderUtil.drawRoundedBorder(graphics, x, y, width, height, 4, border);
    }

    protected void drawText(GuiGraphics graphics, String text) {
        Minecraft client = Minecraft.getInstance();
        graphics.drawString(client.font, text, x + 6, y + (height - 8) / 2,
                ColorUtil.withAlpha(BlazeTheme.TEXT, alphaAnim.get()));
    }

    public boolean mouseClicked(double mx, double my, int button, boolean editorMode) {
        if (!editorMode || !enabled) return false;
        if (MathUtil.inRect(mx, my, x, y, width, height)) {
            return true;
        }
        return false;
    }

    public void drag(double mx, double my, double dx, double dy, boolean editorMode) {
        if (!editorMode) return;
        x += (int) dx;
        y += (int) dy;
        if (BlazeConfig.getBoolean("hud.snap_to_grid", true)) {
            int grid = BlazeConfig.getInt("hud.grid_size", 4);
            x = MathUtil.snap(x, grid);
            y = MathUtil.snap(y, grid);
        }
        BlazeConfig.markDirty();
    }

    public void resize(int dw, int dh) {
        width = Math.max(40, width + dw);
        height = Math.max(16, height + dh);
    }

    public JsonObject toJson() {
        JsonObject obj = new JsonObject();
        obj.addProperty("id", id);
        obj.addProperty("x", x);
        obj.addProperty("y", y);
        obj.addProperty("width", width);
        obj.addProperty("height", height);
        obj.addProperty("enabled", enabled);
        return obj;
    }

    public void fromJson(JsonObject obj) {
        if (obj.has("x")) x = obj.get("x").getAsInt();
        if (obj.has("y")) y = obj.get("y").getAsInt();
        if (obj.has("width")) width = obj.get("width").getAsInt();
        if (obj.has("height")) height = obj.get("height").getAsInt();
        if (obj.has("enabled")) enabled = obj.get("enabled").getAsBoolean();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
}
