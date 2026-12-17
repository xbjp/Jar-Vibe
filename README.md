# JarVibe

A client-style Fabric mod for **Minecraft 1.21.11** (Java 21): full-screen client menu, HUD overlay and FPS boost stack. Built to fit small/mobile screens (PojavLauncher and friends).

> Cosmetic/utility only — no gameplay-affecting (cheat) features.

## Features

### Full-screen client menu (Right Shift)
- Header bar ("JARVIBE"), tabs (**Modules / Performance / Settings**), scrollable module rows with descriptions
- ON/OFF toggles and per-module keybind boxes — fits any screen size, drag or scroll wheel to move
- **Settings tab**: accent color picker, "Reset HUD Layout" button
- **JarVibe Menu button** on the in-game pause menu (Esc) — keybind still works for fast open

### HUD modules (14)
Watermark · FPS · Coordinates · Ping · Clock · CPS · Armor · Speed · Server · Biome · World Time · Durability · Session · Keystrokes
Health · Hunger · Saturation · Air · XP Level · XP Progress · Held Item · Offhand · Item Count · Arrows · Totems
Compass · Look · Block Light · Block Below · Block XYZ · Chunk · Nether Coords · Dimension · Entities · Players
Game Mode · Team · Weather · Effects · RAM · Date

All HUD elements are clamped to the screen — nothing goes off-screen on mobile.

### Performance (for weak PCs)
- **FPS Boost** — vsync off + 260fps cap
- **Low Spec Mode** — Fast graphics, no entity shadows, biome blend 1, entity distance 0.75x, no vignette, no improved transparency, opaque leaves
- **Clouds Off**, **Particles Off**
- Every boost snapshots + restores your real settings; snapshots survive restarts/crashes

### Look
- Dark warm-black theme with **Sunset orange** accent (6 more accents in Settings)
- **Custom Menu** wallpaper: drop a PNG in `.minecraft/config/jar-vibe/wallpaper.png`, enable Custom Menu in Performance

## Install

1. Install the [Fabric Loader](https://fabricmc.net/use/) for 1.21.11.
2. Download [Fabric API](https://modrinth.com/mod/fabric-api) for 1.21.11 into `mods/`.
3. Drop `jarvibe-2.1.0.jar` (from the releases page or `releases/`) into `mods/`.

## Config

Everything (module states, keybinds, accent, boost snapshots, menu tab) is stored in `.minecraft/config/jar-vibe/config.json` — created on first launch, never deleted by the mod, so it survives reinstalling or updating the jar. The wallpaper lives in the same `jar-vibe/` folder.

## Keys

| Key | Action |
| --- | ------ |
| Right Shift | Open/close the client menu |
| Esc menu → "JarVibe Menu" button | Open the client menu |
| (in menu) bind box → press key | Bind a toggle key to a module |

## Build

```bash
./gradlew build
# jar at build/libs/jarvibe-2.1.0.jar
```

## License

MIT
