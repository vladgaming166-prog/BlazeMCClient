package com.blazemc.client.hud;

import com.blazemc.client.animation.AnimatedFloat;
import com.blazemc.client.animation.Easing;
import com.blazemc.client.config.BlazeConfig;
import com.blazemc.client.gui.design.DesignTokens;
import com.blazemc.client.gui.design.UiRender;
import com.blazemc.client.performance.RenderCache;
import com.blazemc.client.util.MathUtil;
import com.google.gson.JsonObject;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public abstract class HudElement {
    protected final String id;
    protected final String name;
    protected int x;
    protected int y;
    protected int width = 48;
    protected int height = DesignTokens.HUD_HEIGHT;
    protected boolean enabled;
    protected final AnimatedFloat alphaAnim = new AnimatedFloat(0, DesignTokens.ANIM_FAST);

    protected HudElement(String id, String name, int defaultX, int defaultY, boolean defaultEnabled) {
        this.id = id;
        this.name = name;
        this.x = defaultX;
        this.y = defaultY;
        this.enabled = defaultEnabled;
        alphaAnim.setInstant(defaultEnabled ? 1.0F : 0.0F);
    }

    public abstract void render(GuiGraphics graphics, float tickDelta);

    public void tick() {
        alphaAnim.setTarget(enabled ? 1.0F : 0.0F);
        float speed = BlazeConfig.getBoolean("animations.hud_smooth", true) ? 0.14F : 0.35F;
        alphaAnim.update(speed);
    }

    protected void drawPill(GuiGraphics graphics, String text) {
        float a = alphaAnim.get();
        if (a < 0.02F) return;

        Minecraft client = Minecraft.getInstance();
        String cached = RenderCache.get("hud:" + id, () -> text);
        int tw = client.font.width(cached);
        int w = tw + DesignTokens.HUD_PAD_X * 2;
        int h = DesignTokens.HUD_HEIGHT;
        width = w;
        height = h;

        UiRender.fillHudPill(graphics, x, y, w, h, a);
        graphics.drawString(client.font, cached, x + DesignTokens.HUD_PAD_X, y + 3,
                DesignTokens.text(a));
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
            int grid = BlazeConfig.getInt("hud.grid_size", 4);
            x = MathUtil.snap(x, grid);
            y = MathUtil.snap(y, grid);
        }
    }

    public void resize(int dw, int dh) {
        width = Math.max(32, width + dw);
        height = Math.max(DesignTokens.HUD_HEIGHT, height + dh);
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
