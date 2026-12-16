# JarVibe

A Lunar Client–style Fabric mod for **Minecraft 1.21.11** (Java 21): a clean HUD overlay and a ClickGUI module menu.

> Cosmetic/utility only — no gameplay-affecting (cheat) features.

## Features

- **HUD modules** (draggable in ClickGUI, positions saved):
  - Watermark, FPS, Coordinates, Ping, Clock, CPS, Armor, Speed, Server, Biome, World Time, Durability, Session, Keystrokes (WASD + mouse buttons)
- **ClickGUI** — open with **Right Shift**:
  - two draggable panels: **Modules** (HUD) and **Performance**
  - hover a row for a description
  - toggle toasts appear top-right when modules flip (GUI or keybind)
  - click a module row to toggle it
  - click the bind box on a row, then press any key to give the module a toggle keybind (ESC clears it)
  - click the accent swatch to cycle theme colors
  - drag HUD modules live while the GUI is open
- **FPS Boost** — disables vsync and caps framerate at 260 while enabled (restores your settings when disabled)
- **Low Spec Mode** — one toggle for weak PCs: Fast graphics, no entity shadows, biome blend 1, entity distance 0.75x, no vignette, no improved transparency, opaque leaves
- **Clouds Off** — sets clouds to OFF while enabled (restores your setting when disabled)
- **Particles Off** — blocks world particles for extra FPS
- Boost restore settings survive game restarts (stored in `config/jarvibe.json`)
- **Custom Menu** — replaces the main-menu panorama with `config/jarvibe/wallpaper.png` (PNG, reloaded when the file changes)
- Dark "client" theme with accent color picker, rounded-panel styling

## Install

1. Install the [Fabric Loader](https://fabricmc.net/use/) for 1.21.11.
2. Download [Fabric API](https://modrinth.com/mod/fabric-api) for 1.21.11 and put it in your `mods/` folder.
3. Drop `jarvibe-1.3.0.jar` (from the releases page or `releases/`) into `mods/`.
4. Optional: put a `wallpaper.png` in `.minecraft/config/jarvibe/` and enable **Custom Menu** in the ClickGUI.

## Build

```bash
./gradlew build
# jar at build/libs/jarvibe-1.3.0.jar
```

## Keys

| Key | Action |
| --- | ------ |
| Right Shift | Open/close ClickGUI |
| (in GUI) click bind box, press key | Bind a toggle key to a module |
| (in GUI) drag module headers | Move HUD modules |

## License

MIT
