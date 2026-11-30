# ShadowClient

Fabric client utility project targeting **Minecraft Java 26.3**.

## Stage 2 foundation

- Fabric client entrypoint and `/shadow` command.
- Module categories, registration and independent enable states.
- JSON persistence at `.minecraft/config/shadowclient.json`.
- ClickGUI with category navigation, scrolling and working module toggles.
- Initial informational modules: Sprint state, Coordinates, FPS, Direction and nearby End Crystal count.

## Pinned toolchain

| Component | Version |
|---|---|
| Minecraft | 26.3 |
| Java | 25 |
| Fabric Loader | 0.20.1 |
| Fabric API | 0.167.0+26.3 |
| Fabric Loom | 1.19-SNAPSHOT |
| Gradle wrapper | 9.8.2 |

## Build

Install JDK 25 and Gradle 9.8.2, then run `gradle build --no-daemon`. Output is in `build/libs/`. The Gradle wrapper scripts are not included yet.

Install Fabric Loader for Minecraft 26.3, copy the built jar into the instance `mods` directory, launch and run `/shadow`.

## Current scope

The Crystal Counter detects nearby End Crystal entities and displays a count. No automated attack, aim, click, place or break actions are included. Damage prediction and a draggable HUD editor remain future work.

The GUI currently toggles modules and persists enabled states. Per-setting controls, theme editing, HUD layout editing and live overlay rendering are not yet implemented.
