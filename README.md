# BlazeMC Client

Premium legitimate Minecraft client mod for **Minecraft 1.21.11** on **Fabric Loader** with **Java 21**.

## Features

- **Custom main menu** — animated logo, blur, particles, smooth fades
- **Drag-and-drop HUD editor** — FPS, CPS, ping, coordinates, direction, clock, armor, potions, speed, biome, reach, combo, session time, server IP, memory
- **Keystrokes overlay** — WASD, mouse buttons, space, CPS, animations, blur, customization
- **32 legit modules** — toggle sprint/sneak, zoom, freelook, fullbright, cosmetics, performance optimizers, and more
- **Professional settings GUI** — categories, search, favorites, import/export, profiles
- **JSON config** — auto-save with profile support

## Theme

Green accent (`#32D74B`) on dark gray/black with glassmorphism, rounded corners, and smooth animations.

## Build

```bash
./gradlew build
```

Output JAR: `build/libs/blazemc-client-1.0.0.jar`

## Run (development)

```bash
./gradlew runClient
```

## Controls

| Key | Action |
|-----|--------|
| `H` | Toggle HUD editor |
| `O` | Open BlazeMC settings |
| `C` (hold) | Zoom |

## Project structure

```
src/client/java/com/blazemc/client/
├── client/       # Initialization
├── gui/          # Screens & components
├── hud/          # HUD elements & keystrokes
├── mods/         # Legit modules
├── render/       # Rendering utilities
├── config/       # JSON config & profiles
├── event/        # Event bus
├── animation/    # Easing & animated values
├── cosmetics/    # Capes, wings, hats
├── performance/  # Optimizers
├── network/      # Discord bridge
└── mixin/        # Fabric mixins
```

## License

MIT
