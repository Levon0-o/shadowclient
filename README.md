# ShadowClient

Fabric client utility project targeting **Minecraft Java 26.3**.

## Stage 2 foundation

- Fabric client entrypoint and `/shadow` command.
- Module categories, registration and independent enable states.
- JSON persistence at `.minecraft/config/shadowclient.json`.
- ClickGUI with category navigation, scrolling and working module toggles.
- Initial informational modules: Sprint state, Coordinates, FPS and Direction.

## Pinned toolchain

| Component | Version |
|---|---|
| Minecraft | 26.3 |
| Java | 25 |
| Fabric Loader | 0.20.1 |
| Fabric API | 0.167.0+26.3 |
| Fabric Loom | 1.19-SNAPSHOT |
| Gradle | 9.8.2 |

## Build

Install JDK 25 and Gradle 9.8.2, then run `gradle build --no-daemon`. Output is in `build/libs/`. The Gradle wrapper scripts are not included yet.

Install Fabric Loader for Minecraft 26.3, copy the built jar into the instance `mods` directory, launch and run `/shadow`.

## Current scope

This repository is currently a client utility framework. It does not contain combat automation or weapon-related assistance.

The GUI currently supports category navigation, scrolling and module toggles. JSON persistence stores module enabled states, key codes and registered settings. Per-setting controls, theme editing, HUD layout editing and live overlay rendering are not yet implemented.

## Limitations

- Stage 2 foundation only; this is not the complete feature set.
- The initial HUD-oriented modules currently expose data in the module detail model; draggable HUD editing and live HUD rendering are subsequent work.
- Build verification is performed by the GitHub Actions workflow. Check the latest run before treating a revision as build-passing.
