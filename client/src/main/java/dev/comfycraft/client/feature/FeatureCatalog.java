package dev.comfycraft.client.feature;

public final class FeatureCatalog {
    private FeatureCatalog() {}

    public static FeatureRegistry create() {
        FeatureRegistry registry = new FeatureRegistry();

        // Visual modules
        add(registry, "hit_particles", "Hit Particles", "Configurable particles on confirmed hit events.", FeatureCategory.VISUALS);
        add(registry, "hit_color", "Hit Color", "Briefly tint a target after a confirmed hit.", FeatureCategory.VISUALS);
        add(registry, "hit_sound", "Hit Sound", "Play a locally selected sound on hit events.", FeatureCategory.VISUALS);
        add(registry, "custom_hand", "Custom Hand", "Customize first-person hand and item presentation.", FeatureCategory.VISUALS);
        add(registry, "swing_animation", "Swing Animation", "Configure first-person swing animation.", FeatureCategory.VISUALS);
        add(registry, "block_overlay", "Block Overlay", "Customize the selected-block outline.", FeatureCategory.VISUALS);
        add(registry, "fullbright", "Fullbright", "Client-side brightness adjustment.", FeatureCategory.VISUALS);
        add(registry, "world_particles", "World Particles", "Render configurable decorative world particles.", FeatureCategory.VISUALS);
        add(registry, "item_highlighter", "Item Highlighter", "Highlight dropped items using local visual rules.", FeatureCategory.VISUALS);
        add(registry, "trails", "Trails", "Render configurable local player movement trails.", FeatureCategory.VISUALS);
        add(registry, "jump_circles", "Jump Circles", "Render configurable rings when the local player jumps.", FeatureCategory.VISUALS);
        add(registry, "zoom", "Zoom", "Configurable client-side camera zoom.", FeatureCategory.VISUALS);
        add(registry, "crosshair", "Crosshair", "Custom crosshair shape, size, gap and color.", FeatureCategory.VISUALS);
        add(registry, "time_weather", "Time & Weather", "Local-only time and weather visual overrides.", FeatureCategory.VISUALS);
        add(registry, "hitbox_visualizer", "Hitbox Visualizer", "Render vanilla entity hitboxes for debugging and visibility.", FeatureCategory.VISUALS);
        add(registry, "aspect_ratio", "Aspect Ratio", "Configure a local presentation aspect ratio.", FeatureCategory.VISUALS);
        add(registry, "render_tweaks", "Render Tweaks", "Apply configurable client-side rendering adjustments.", FeatureCategory.VISUALS);
        add(registry, "camera_tweaks", "Camera Tweaks", "Configure local camera behavior and perspective transitions.", FeatureCategory.VISUALS);

        // HUD modules
        add(registry, "target_hud", "Target HUD", "Display information about the entity currently targeted.", FeatureCategory.HUD);
        add(registry, "armor_hud", "Armor HUD", "Display equipped armor and durability.", FeatureCategory.HUD);
        add(registry, "cooldowns_hud", "Cooldowns HUD", "Display item cooldowns.", FeatureCategory.HUD);
        add(registry, "effects_hud", "Effects HUD", "Display active status effects.", FeatureCategory.HUD);
        add(registry, "saturation_hud", "Saturation HUD", "Display food and saturation information.", FeatureCategory.HUD);
        add(registry, "low_health_hud", "Low Health HUD", "Configurable low-health visual warning.", FeatureCategory.HUD);
        add(registry, "hit_counter", "Hit Counter", "Track a local hit streak with a configurable timeout.", FeatureCategory.HUD);
        add(registry, "watermark", "Watermark", "Movable status island with configurable widgets.", FeatureCategory.HUD);
        add(registry, "totem_tracker", "Totem Tracker", "Display observed totem activation events.", FeatureCategory.HUD);
        add(registry, "keystrokes_hud", "Keystrokes HUD", "Display local keyboard and mouse input.", FeatureCategory.HUD);
        add(registry, "cps_hud", "CPS HUD", "Display local clicks per second.", FeatureCategory.HUD);
        add(registry, "coordinates_hud", "Coordinates HUD", "Display local position and direction.", FeatureCategory.HUD);
        add(registry, "fps_ping_hud", "FPS & Ping HUD", "Display frame rate and available connection latency.");

        // Quality-of-life modules
        add(registry, "chat_history", "Chat History", "Search and review locally retained chat history.", FeatureCategory.QUALITY_OF_LIFE);
        add(registry, "chat_helper", "Chat Helper", "Local chat filters and configurable anti-spam reminders.", FeatureCategory.QUALITY_OF_LIFE);
        add(registry, "shulker_preview", "Shulker Preview", "Preview container contents when supported by client data.", FeatureCategory.QUALITY_OF_LIFE);
        add(registry, "keybind_manager", "Keybind Manager", "Manage feature shortcuts and conflict resolution.", FeatureCategory.QUALITY_OF_LIFE);
        add(registry, "item_highlight_rules", "Item Highlight Rules", "Create and manage item highlighting presets.", FeatureCategory.QUALITY_OF_LIFE);
        add(registry, "streamer_mode", "Streamer Mode", "Hide selected local HUD fields in captures.", FeatureCategory.QUALITY_OF_LIFE);
        add(registry, "event_markers", "Event Markers", "Manage manually created world and event markers.", FeatureCategory.QUALITY_OF_LIFE);
        add(registry, "armor_notifier", "Armor Notifier", "Notify when equipped armor reaches a configured durability threshold.", FeatureCategory.QUALITY_OF_LIFE);
        add(registry, "item_swap", "Item Swap", "Configure explicit, user-triggered hotbar item swap shortcuts.", FeatureCategory.QUALITY_OF_LIFE);
        add(registry, "item_scroller", "Item Scroller", "Configure inventory scrolling behavior.", FeatureCategory.QUALITY_OF_LIFE);
        add(registry, "lock_slot", "Lock Slot", "Prevent accidental local hotbar slot changes.", FeatureCategory.QUALITY_OF_LIFE);
        add(registry, "fast_swap", "Fast Swap", "Provide configurable manual item-swap shortcuts.", FeatureCategory.QUALITY_OF_LIFE);
        add(registry, "auto_reconnect", "Auto Reconnect", "Offer a user-configured reconnect prompt after an unexpected disconnect.", FeatureCategory.QUALITY_OF_LIFE);
        add(registry, "auto_respawn", "Auto Respawn", "Offer a configurable respawn confirmation shortcut.", FeatureCategory.QUALITY_OF_LIFE);
        add(registry, "shulker_preview", "Shulker Preview", "Preview container contents when supported by client data.", FeatureCategory.QUALITY_OF_LIFE);

        // Performance and content
        add(registry, "performance_profile", "Performance Profile", "Apply a compatible client-side graphics profile.", FeatureCategory.PERFORMANCE);
        add(registry, "resource_pack_profiles", "Resource Pack Profiles", "Save and switch resource-pack selections.", FeatureCategory.PERFORMANCE);
        add(registry, "shader_profiles", "Shader Profiles", "Save and switch shader selections.", FeatureCategory.PERFORMANCE);

        // Cosmetics and social
        add(registry, "cosmetic_cape", "Custom Cape", "Display an equipped ComfyCraft cosmetic cape where supported.", FeatureCategory.COSMETICS);
        add(registry, "cosmetic_emotes", "Emotes", "Play supported local and synchronized emote animations.", FeatureCategory.COSMETICS);
        add(registry, "cosmetic_companions", "Companions", "Display equipped cosmetic companions.", FeatureCategory.COSMETICS);
        add(registry, "social_presence", "Social Presence", "Show opt-in ComfyCraft presence indicators.", FeatureCategory.SOCIAL);
        add(registry, "config_profiles", "Config Profiles", "Save, import, export and switch feature configurations.", FeatureCategory.SOCIAL);

        return registry;
    }

    private static void add(FeatureRegistry registry, String id, String name, String description, FeatureCategory category) {
        registry.register(new FeatureDefinition(id, name, description, category, false));
    }
}
