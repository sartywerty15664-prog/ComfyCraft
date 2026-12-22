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

public final class ConfigProfileStore {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Type STATE_MAP = new TypeToken<Map<String, FeatureState>>() {}.getType();

    private final Path profilesDirectory;

    public ConfigProfileStore(Path configDirectory) {
        this.profilesDirectory = configDirectory.resolve("profiles");
    }

    public Path exportProfile(String profileName, FeatureRegistry registry) throws IOException {
        Path destination = resolveProfile(profileName);
        Files.createDirectories(profilesDirectory);
        Path temporary = destination.resolveSibling(destination.getFileName() + ".tmp");
        Files.writeString(temporary, GSON.toJson(registry.states()), StandardCharsets.UTF_8);
        moveAtomically(temporary, destination);
        return destination;
    }

    public void importProfile(String profileName, FeatureRegistry registry) throws IOException {
        Path source = resolveProfile(profileName);
        if (!Files.isRegularFile(source)) {
            throw new IOException("Configuration profile does not exist: " + profileName);
        }
        Map<String, FeatureState> states = GSON.fromJson(
                Files.readString(source, StandardCharsets.UTF_8), STATE_MAP);
        if (states == null) throw new IOException("Configuration profile is empty or invalid.");
        registry.restore(states);
    }

    public String[] listProfiles() throws IOException {
        if (!Files.isDirectory(profilesDirectory)) return new String[0];
        try (var files = Files.list(profilesDirectory)) {
            return files.filter(Files::isRegularFile)
                    .map(path -> path.getFileName().toString())
                    .filter(name -> name.endsWith(".json"))
                    .map(name -> name.substring(0, name.length() - 5))
                    .sorted(String.CASE_INSENSITIVE_ORDER)
                    .toArray(String[]::new);
        }
    }

    private Path resolveProfile(String profileName) {
        if (profileName == null || !profileName.matches("[a-zA-Z0-9_-]{1,40}")) {
            throw new IllegalArgumentException("Profile names may contain only letters, numbers, '_' and '-'.");
        }
        return profilesDirectory.resolve(profileName + ".json").normalize();
    }

    private static void moveAtomically(Path source, Path destination) throws IOException {
        try {
            Files.move(source, destination, java.nio.file.StandardCopyOption.REPLACE_EXISTING,
                    java.nio.file.StandardCopyOption.ATOMIC_MOVE);
        } catch (IOException atomicMoveUnavailable) {
            Files.move(source, destination, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        }
    }
}
