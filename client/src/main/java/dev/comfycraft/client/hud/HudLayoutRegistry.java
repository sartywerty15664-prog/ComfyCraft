package dev.comfycraft.client.hud;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public final class HudLayoutRegistry {
    private final Map<String, HudElementLayout> layouts = new LinkedHashMap<>();

    public void register(String id, HudElementLayout layout) {
        if (id == null || !id.matches("[a-z0-9_.-]+")) {
            throw new IllegalArgumentException("Invalid HUD element id.");
        }
        if (layouts.putIfAbsent(id, layout == null ? HudElementLayout.defaultLayout() : layout) != null) {
            throw new IllegalStateException("Duplicate HUD element id: " + id);
        }
    }

    public HudElementLayout get(String id) {
        return layouts.getOrDefault(id, HudElementLayout.defaultLayout());
    }

    public void set(String id, HudElementLayout layout) {
        if (!layouts.containsKey(id)) throw new IllegalArgumentException("Unknown HUD element: " + id);
        layouts.put(id, layout);
    }

    public Map<String, HudElementLayout> all() {
        return Collections.unmodifiableMap(layouts);
    }
}
