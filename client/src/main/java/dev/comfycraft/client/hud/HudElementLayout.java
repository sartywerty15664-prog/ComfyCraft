package dev.comfycraft.client.hud;

public record HudElementLayout(
        double x,
        double y,
        double scale,
        boolean visible,
        Anchor anchor
) {
    public enum Anchor {
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT,
        CENTER
    }

    public HudElementLayout {
        x = clamp(x, 0.0, 1.0);
        y = clamp(y, 0.0, 1.0);
        scale = clamp(scale, 0.5, 3.0);
        anchor = anchor == null ? Anchor.TOP_LEFT : anchor;
    }

    public static HudElementLayout defaultLayout() {
        return new HudElementLayout(0.02, 0.02, 1.0, true, Anchor.TOP_LEFT);
    }

    private static double clamp(double value, double min, double max) {
        if (!Double.isFinite(value)) return min;
        return Math.max(min, Math.min(max, value));
    }
}
