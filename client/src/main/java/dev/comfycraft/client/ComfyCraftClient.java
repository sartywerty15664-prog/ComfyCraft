package dev.comfycraft.client;

import dev.comfycraft.client.config.ConfigStore;
import dev.comfycraft.client.feature.FeatureCatalog;
import dev.comfycraft.client.feature.FeatureRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Path;

public final class ComfyCraftClient implements ClientModInitializer {
    private static FeatureRegistry features;
    private static ConfigStore configStore;

    @Override
    public void onInitializeClient() {
        Path configDirectory = FabricLoader.getInstance().getConfigDir().resolve("comfycraft");
        features = FeatureCatalog.create();
        configStore = new ConfigStore(configDirectory);

        try {
            configStore.loadInto(features);
        } catch (IOException exception) {
            System.err.println("[ComfyCraft] Could not load client config: " + exception.getMessage());
        }

        System.out.println("[ComfyCraft] Client core initialized with " + features.all().size() + " feature definitions.");
    }

    public static FeatureRegistry features() {
        if (features == null) throw new IllegalStateException("ComfyCraft client has not initialized.");
        return features;
    }

    public static void saveConfig() throws IOException {
        if (configStore == null || features == null) throw new IllegalStateException("ComfyCraft client has not initialized.");
        configStore.save(features);
    }
}
