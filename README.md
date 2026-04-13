# Create-Like-Placement

A Minecraft mod that aims to bring Create-style assisted placement to vanilla connectable blocks (fences, walls, and glass panes).

## Current State

This repository now includes a NeoForge + Gradle mod scaffold with Create as a dependency and starter hook classes for placement logic.

## Target Stack

- Minecraft: `1.21.1`
- Loader: `NeoForge 21.1.x`
- Java: `21`
- Create: `6.0.6+`

## Quick Start

1. Install Java 21.
2. Open this folder in VS Code.
3. Run the client:

	```powershell
	.\gradlew runClient
	```

4. Build the mod:

	```powershell
	.\gradlew build
	```

5. Use the generated jar in `build/libs/`.

## Project Layout

- `build.gradle`: NeoForge ModDevGradle setup and dependencies.
- `gradle.properties`: Mod metadata and JVM settings.
- `settings.gradle`: Project naming and plugin repositories.
- `src/main/java/.../CreateLikePlacementMod.java`: main mod entrypoint.
- `src/main/java/.../CommonPlacementEvents.java`: right-click hook placeholder.
- `src/main/java/.../PlacementAssistLogic.java`: starter search logic for chained placement.
- `src/main/templates/META-INF/neoforge.mods.toml`: NeoForge mod metadata template.

## Next Implementation Steps

1. Wire Create client preview APIs for ghost block + direction arrow.
2. Replace placeholder placement logic with a robust `UseOnContext` flow.
3. Add per-block-family helpers for fences, walls, and panes.
4. Add config options (assist range, creative-only extras).
