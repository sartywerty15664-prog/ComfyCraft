package dev.comfycraft.client.feature;

import java.util.ArrayDeque;
import java.util.Deque;

public final class ClickRateModel {
    private static final long WINDOW_MILLIS = 1000;
    private final Deque<Long> clicks = new ArrayDeque<>();

    public void registerClick(long nowMillis) {
        prune(nowMillis);
        clicks.addLast(nowMillis);
    }

    public int clicksPerSecond(long nowMillis) {
        prune(nowMillis);
        return clicks.size();
    }

    public void reset() {
        clicks.clear();
    }

    private void prune(long nowMillis) {
        while (!clicks.isEmpty()) {
            long timestamp = clicks.peekFirst();
            if (nowMillis < timestamp || nowMillis - timestamp >= WINDOW_MILLIS) {
                clicks.removeFirst();
            } else {
                break;
            }
        }
    }
}
