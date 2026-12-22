# ComfyCraft Fabric Client

This is the separate in-game client module. The Tauri launcher remains responsible for installing and managing the mod; Minecraft-side features live here.

## Target

- Minecraft Java Edition 26.3
- Java 25
- Fabric Loader 0.19.5
- Fabric API 0.162.0+26.3
- Fabric Loom 1.17

## Current code foundation

- Fabric client entrypoint
- Feature categories and unique feature IDs
- Central feature registry and state model
- Persistent JSON configuration with atomic replacement
- Initial catalog for visual, HUD, quality-of-life, performance, cosmetic and social modules

The catalog is an implementation inventory, not a claim that every listed module is already active in-game. Each module will be implemented in its own package and connected to the appropriate Minecraft/Fabric events in subsequent coding batches.

## Build

Use JDK 25 and Gradle 9.6.0 or newer as required by the Fabric 26.3 toolchain.

```bash
gradle build
```

The launcher integration and in-game UI are separate follow-up implementation layers.
