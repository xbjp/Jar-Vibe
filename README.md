# JarVibe

A Lunar Client–style Fabric mod for **Minecraft 1.21.11** (Java 21): a clean HUD overlay and a ClickGUI module menu.

> Cosmetic/utility only — no gameplay-affecting (cheat) features.

## Features

- **HUD modules** (draggable in ClickGUI, positions saved):
  - Watermark, FPS, Coordinates, Ping, Clock, Keystrokes (WASD + mouse buttons), CPS
- **ClickGUI** — open with **Right Shift**; draggable category panels, click-to-toggle modules
- Dark "client" theme with lime accent, rounded panels, blur-friendly colors

## Install

1. Install the [Fabric Loader](https://fabricmc.net/use/) for 1.21.11.
2. Download [Fabric API](https://modrinth.com/mod/fabric-api) for 1.21.11 and put it in your `mods/` folder.
3. Drop `jarvibe-1.0.0.jar` (from `releases/`) into `mods/`.

## Build

```bash
./gradlew build
# jar at build/libs/jarvibe-1.0.0.jar
```

## Keys

| Key | Action |
| --- | ------ |
| Right Shift | Open/close ClickGUI |
| (in GUI) drag module headers | Move HUD modules |

## License

MIT
