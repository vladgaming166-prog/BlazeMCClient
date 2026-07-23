package com.blazemc.client.animation;

public final class AnimatedFloat {
    private float current;
    private float target;
    private float speed;
    private EasingFunction easing = Easing::easeOutCubic;

    public AnimatedFloat(float initial, float speed) {
        this.current = initial;
        this.target = initial;
        this.speed = speed;
    }

    public void setTarget(float target) {
        this.target = target;
    }

    public void setInstant(float value) {
        this.current = value;
        this.target = value;
    }

    public void setSpeed(float speed) {
        this.speed = speed;
    }

    public void setEasing(EasingFunction easing) {
        this.easing = easing;
    }

    public void update(float delta) {
        if (Math.abs(current - target) < 0.0001F) {
            current = target;
            return;
        }
        float progress = Math.min(1.0F, delta * speed);
        float eased = com.blazemc.client.animation.Easing.easeOutCubic(progress);
        current += (target - current) * eased;
    }

    public float get() {
        return current;
    }

    public float getTarget() {
        return target;
    }

    public boolean isSettled() {
        return Math.abs(current - target) < 0.001F;
    }

    @FunctionalInterface
    public interface EasingFunction {
        float apply(float t);
    }
}
