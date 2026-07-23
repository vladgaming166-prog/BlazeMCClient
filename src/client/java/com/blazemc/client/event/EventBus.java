package com.blazemc.client.event;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

public final class EventBus {
    private static final List<Runnable> TICK_LISTENERS = new CopyOnWriteArrayList<>();
    private static final List<Consumer<RenderEvent>> RENDER_LISTENERS = new CopyOnWriteArrayList<>();

    private EventBus() {
    }

    public static void onTick(Runnable listener) {
        TICK_LISTENERS.add(listener);
    }

    public static void onRender(Consumer<RenderEvent> listener) {
        RENDER_LISTENERS.add(listener);
    }

    public static void tick() {
        for (Runnable listener : TICK_LISTENERS) {
            listener.run();
        }
    }

    public static void render(RenderEvent event) {
        for (Consumer<RenderEvent> listener : RENDER_LISTENERS) {
            listener.accept(event);
        }
    }

    public static void clear() {
        TICK_LISTENERS.clear();
        RENDER_LISTENERS.clear();
    }

    public record RenderEvent(float tickDelta) {
    }
}
