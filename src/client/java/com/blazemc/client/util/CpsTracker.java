package com.blazemc.client.util;

import java.util.ArrayDeque;
import java.util.Deque;

public final class CpsTracker {
    private static final Deque<Long> LEFT_CLICKS = new ArrayDeque<>();
    private static final Deque<Long> RIGHT_CLICKS = new ArrayDeque<>();
    private static final long WINDOW_MS = 1000L;

    private CpsTracker() {
    }

    public static void registerLeftClick() {
        register(LEFT_CLICKS);
    }

    public static void registerRightClick() {
        register(RIGHT_CLICKS);
    }

    private static void register(Deque<Long> queue) {
        long now = System.currentTimeMillis();
        queue.addLast(now);
        prune(queue, now);
    }

    private static void prune(Deque<Long> queue, long now) {
        while (!queue.isEmpty() && now - queue.peekFirst() > WINDOW_MS) {
            queue.removeFirst();
        }
    }

    public static int getLeftCps() {
        prune(LEFT_CLICKS, System.currentTimeMillis());
        return LEFT_CLICKS.size();
    }

    public static int getRightCps() {
        prune(RIGHT_CLICKS, System.currentTimeMillis());
        return RIGHT_CLICKS.size();
    }

    public static int getTotalCps() {
        return getLeftCps() + getRightCps();
    }
}
