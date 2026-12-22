package dev.comfycraft.client.feature;

import java.util.Objects;

public record FeatureDefinition(
        String id,
        String name,
        String description,
        FeatureCategory category,
        boolean enabledByDefault
) {
    public FeatureDefinition {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(description, "description");
        Objects.requireNonNull(category, "category");
        if (!id.matches("[a-z0-9_.-]+")) {
            throw new IllegalArgumentException("Invalid feature id: " + id);
        }
    }
}
