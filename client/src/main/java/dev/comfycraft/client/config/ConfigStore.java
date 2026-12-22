package dev.comfycraft.client.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import dev.comfycraft.client.feature.FeatureRegistry;
import dev.comfycraft.client.feature.FeatureState;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public final class ConfigStore {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Type STATE_MAP = new TypeToken<Map<String, FeatureState>>() {}.getType();

    private final Path file;

    public ConfigStore(Path configDirectory) {
        this.file = configDirectory.resolve("client-config.json");
    }

    public void loadInto(FeatureRegistry registry) throws IOException {
        if (!Files.exists(file)) return;
        String json = Files.readString(file, StandardCharsets.UTF_8);
        Map<String, FeatureState> restored = GSON.fromJson(json, STATE_MAP);
        if (restored != null) registry.restore(restored);
    }

    public void save(FeatureRegistry registry) throws IOException {
        Files.createDirectories(file.getParent());
        Path temporary = file.resolveSibling(file.getFileName() + ".tmp");
        Files.writeString(temporary, GSON.toJson(registry.states()), StandardCharsets.UTF_8);
        try {
            Files.move(temporary, file, java.nio.file.StandardCopyOption.REPLACE_EXISTING,
                    java.nio.file.StandardCopyOption.ATOMIC_MOVE);
        } catch (IOException atomicMoveUnavailable) {
            Files.move(temporary, file, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        }
    }
}
