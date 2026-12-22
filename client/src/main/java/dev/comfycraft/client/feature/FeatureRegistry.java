package dev.comfycraft.client.feature;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public final class FeatureRegistry {
    private final Map<String, FeatureDefinition> definitions = new LinkedHashMap<>();
    private final Map<String, FeatureState> states = new LinkedHashMap<>();

    public void register(FeatureDefinition definition) {
        if (definitions.putIfAbsent(definition.id(), definition) != null) {
            throw new IllegalStateException("Duplicate feature id: " + definition.id());
        }
        FeatureState state = new FeatureState();
        state.setEnabled(definition.enabledByDefault());
        states.put(definition.id(), state);
    }

    public Collection<FeatureDefinition> all() {
        return Collections.unmodifiableCollection(definitions.values());
    }

    public Collection<FeatureDefinition> inCategory(FeatureCategory category) {
        return definitions.values().stream()
                .filter(feature -> feature.category() == category)
                .toList();
    }

    public Optional<FeatureDefinition> find(String id) {
        return Optional.ofNullable(definitions.get(id));
    }

    public Optional<FeatureState> state(String id) {
        return Optional.ofNullable(states.get(id));
    }

    public void setEnabled(String id, boolean enabled) {
        FeatureState state = states.get(id);
        if (state == null) throw new IllegalArgumentException("Unknown feature: " + id);
        state.setEnabled(enabled);
    }

    public Map<String, FeatureState> states() {
        return Collections.unmodifiableMap(states);
    }

    public void restore(Map<String, FeatureState> restored) {
        restored.forEach((id, state) -> {
            if (states.containsKey(id) && state != null) {
                FeatureState target = states.get(id);
                target.setEnabled(state.isEnabled());
                target.setKeybind(state.getKeybind());
                target.getSettings().clear();
                target.getSettings().putAll(state.getSettings());
            }
        });
    }
}
