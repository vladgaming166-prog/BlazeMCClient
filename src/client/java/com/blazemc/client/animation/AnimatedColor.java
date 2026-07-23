package com.blazemc.client.animation;

public final class AnimatedColor {
    private int current;
    private int target;
    private final AnimatedFloat r = new AnimatedFloat(0, 8.0F);
    private final AnimatedFloat g = new AnimatedFloat(0, 8.0F);
    private final AnimatedFloat b = new AnimatedFloat(0, 8.0F);
    private final AnimatedFloat a = new AnimatedFloat(1, 8.0F);

    public AnimatedColor(int color) {
        setInstant(color);
    }

    public void setTarget(int color) {
        target = color;
        r.setTarget(((color >> 16) & 0xFF) / 255.0F);
        g.setTarget(((color >> 8) & 0xFF) / 255.0F);
        b.setTarget((color & 0xFF) / 255.0F);
        a.setTarget(((color >> 24) & 0xFF) / 255.0F);
    }

    public void setInstant(int color) {
        current = color;
        target = color;
        r.setInstant(((color >> 16) & 0xFF) / 255.0F);
        g.setInstant(((color >> 8) & 0xFF) / 255.0F);
        b.setInstant((color & 0xFF) / 255.0F);
        a.setInstant(((color >> 24) & 0xFF) / 255.0F);
    }

    public void update(float delta) {
        r.update(delta);
        g.update(delta);
        b.update(delta);
        a.update(delta);
        int alpha = Math.round(a.get() * 255.0F) << 24;
        int red = Math.round(r.get() * 255.0F) << 16;
        int green = Math.round(g.get() * 255.0F) << 8;
        int blue = Math.round(b.get() * 255.0F);
        current = alpha | red | green | blue;
    }

    public int get() {
        return current;
    }
}
