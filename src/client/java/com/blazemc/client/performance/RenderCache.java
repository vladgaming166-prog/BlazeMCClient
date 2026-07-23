package com.blazemc.client.performance;

import java.util.HashMap;
import java.util.Map;

/**
 * Lightweight caches to avoid per-frame string formatting and repeated lookups.
 */
public final class RenderCache {
    private static final Map<String, CachedString> STRING_CACHE = new HashMap<>();
    private static int frameCounter;

    private RenderCache() {
    }

    public static void nextFrame() {
        frameCounter++;
        if (frameCounter % 120 == 0) {
            STRING_CACHE.entrySet().removeIf(e -> frameCounter - e.getValue().frame > 2);
        }
    }

    public static String get(String key, java.util.function.Supplier<String> supplier) {
        CachedString cached = STRING_CACHE.get(key);
        if (cached != null && cached.frame == frameCounter) {
            return cached.value;
        }
        String value = supplier.get();
        STRING_CACHE.put(key, new CachedString(value, frameCounter));
        return value;
    }

    public static int frame() {
        return frameCounter;
    }

    private record CachedString(String value, int frame) {
    }
}
