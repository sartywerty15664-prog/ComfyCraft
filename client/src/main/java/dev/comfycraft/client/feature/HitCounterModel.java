package dev.comfycraft.client.feature;

public final class HitCounterModel {
    public record Snapshot(String targetId, int hits, long remainingMillis) {}

    private String targetId;
    private int hits;
    private long lastHitAt;
    private long timeoutMillis = 1500;
    private boolean playersOnly;
    private boolean resetOnMiss = true;

    public void configure(long timeoutMillis, boolean playersOnly, boolean resetOnMiss) {
        this.timeoutMillis = Math.max(100, Math.min(timeoutMillis, 10_000));
        this.playersOnly = playersOnly;
        this.resetOnMiss = resetOnMiss;
    }

    public void registerHit(String newTargetId, boolean isPlayer, long nowMillis) {
        if (newTargetId == null || newTargetId.isBlank() || (playersOnly && !isPlayer)) return;
        boolean sameTarget = newTargetId.equals(targetId);
        boolean withinWindow = nowMillis >= lastHitAt && nowMillis - lastHitAt <= timeoutMillis;
        hits = sameTarget && withinWindow ? hits + 1 : 1;
        targetId = newTargetId;
        lastHitAt = nowMillis;
    }

    public void registerMiss() {
        if (resetOnMiss) reset();
    }

    public Snapshot snapshot(long nowMillis) {
        if (targetId == null) return new Snapshot(null, 0, 0);
        long elapsed = Math.max(0, nowMillis - lastHitAt);
        long remaining = Math.max(0, timeoutMillis - elapsed);
        if (remaining == 0) reset();
        return new Snapshot(targetId, hits, remaining);
    }

    public void reset() {
        targetId = null;
        hits = 0;
        lastHitAt = 0;
    }
}
