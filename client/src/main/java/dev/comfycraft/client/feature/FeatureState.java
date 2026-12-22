package dev.comfycraft.client.feature;

import java.util.LinkedHashMap;
import java.util.Map;

public final class FeatureState {
    private boolean enabled;
    private String keybind = "";
    private final Map<String, String> settings = new LinkedHashMap<>();

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public String getKeybind() {
        return keybind;
    }

    public void setKeybind(String keybind) {
        this.keybind = keybind == null ? "" : keybind;
    }

    public Map<String, String> getSettings() {
        return settings;
    }
}
