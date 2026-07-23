package com.blazemc.client.hud;

import com.blazemc.client.animation.AnimatedFloat;
import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.gui.BlazeTheme;
import com.blazemc.client.render.BlurRenderer;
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
    protected int width = 64;
    protected int height = 16;
    protected boolean enabled;
    protected boolean visible = true;
    protected final AnimatedFloat alphaAnim = new AnimatedFloat(1.0F, 14.0F);
    protected final AnimatedFloat scaleAnim = new AnimatedFloat(1.0F, 12.0F);

    protected HudElement(String id, String name, int defaultX, int defaultY, boolean defaultEnabled) {
        this.id = id;
        this.name = name;
        this.x = defaultX;
        this.y = defaultY;
        this.enabled = defaultEnabled;
    }

    public abstract void render(GuiGraphics graphics, float tickDelta);

    public void tick() {
        boolean show = visible && enabled;
        alphaAnim.setTarget(show ? 1.0F : 0.0F);
        scaleAnim.setTarget(show ? 1.0F : 0.92F);
        float speed = BlazeConfig.getBoolean("animations.hud_smooth", true) ? 0.08F : 0.2F;
        alphaAnim.update(speed);
        scaleAnim.update(speed);
    }

    protected void drawPremiumCard(GuiGraphics graphics) {
        if (alphaAnim.get() < 0.01F) return;
        float a = alphaAnim.get();
        float scale = scaleAnim.get();
        int cx = x + width / 2;
        int cy = y + height / 2;
        int rw = Math.max(24, Math.round(width * scale));
        int rh = Math.max(14, Math.round(height * scale));
        int rx = cx - rw / 2;
        int ry = cy - rh / 2;

        if (BlazeConfig.getBoolean("hud.blur", true)) {
            BlurRenderer.renderPanelBlur(graphics, rx, ry, rw, rh, BlazeTheme.HUD_RADIUS);
        }
        int bg = ColorUtil.withAlpha(BlazeTheme.DARK, 0.45F * a);
        int border = ColorUtil.withAlpha(BlazeTheme.ACCENT, 0.18F * a);
        RenderUtil.drawShadow(graphics, rx, ry, rw, rh, BlazeTheme.HUD_RADIUS);
        RenderUtil.fillRounded(graphics, rx, ry, rw, rh, BlazeTheme.HUD_RADIUS, bg);
        RenderUtil.drawRoundedBorder(graphics, rx, ry, rw, rh, BlazeTheme.HUD_RADIUS, border);
        RenderUtil.drawGlow(graphics, rx, ry, rw, rh, BlazeTheme.HUD_RADIUS, BlazeTheme.ACCENT, 0.08F * a);
    }

    protected void drawLabel(GuiGraphics graphics, String text) {
        if (alphaAnim.get() < 0.01F) return;
        Minecraft client = Minecraft.getInstance();
        int textW = client.font.width(text);
        int tx = x + (width - textW) / 2;
        int ty = y + (height - 8) / 2;
        graphics.drawString(client.font, text, tx, ty, ColorUtil.withAlpha(BlazeTheme.TEXT, alphaAnim.get()));
    }

    public boolean mouseClicked(double mx, double my, int button, boolean editorMode) {
        if (!editorMode || !enabled) return false;
        return MathUtil.inRect(mx, my, x, y, width, height);
    }

    public void drag(double mx, double my, double dx, double dy, boolean editorMode) {
        if (!editorMode) return;
        x += (int) dx;
        y += (int) dy;
        if (BlazeConfig.getBoolean("hud.snap_to_grid", true)) {
            int grid = BlazeConfig.getInt("hud.grid_size", 8);
            x = MathUtil.snap(x, grid);
            y = MathUtil.snap(y, grid);
        }
        BlazeConfig.markDirty();
    }

    public void resize(int dw, int dh) {
        width = Math.max(32, width + dw);
        height = Math.max(14, height + dh);
    }

    public void resizeTo(int w, int h) {
        width = w;
        height = h;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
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
