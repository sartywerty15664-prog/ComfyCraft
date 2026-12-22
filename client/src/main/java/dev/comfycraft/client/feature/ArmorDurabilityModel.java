package dev.comfycraft.client.feature;

public final class ArmorDurabilityModel {
    public record Durability(int remaining, int maximum, double fraction, boolean belowThreshold) {}

    private ArmorDurabilityModel() {}

    public static Durability evaluate(int damage, int maximumDamage, double thresholdPercent) {
        if (maximumDamage <= 0) return new Durability(0, 0, 0, false);
        int safeDamage = Math.max(0, Math.min(damage, maximumDamage));
        int remaining = maximumDamage - safeDamage;
        double fraction = (double) remaining / maximumDamage;
        double threshold = Math.max(1.0, Math.min(100.0, thresholdPercent)) / 100.0;
        return new Durability(remaining, maximumDamage, fraction, fraction <= threshold);
    }
}
