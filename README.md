# Simple Charcoal Pit

![Minecraft](https://img.shields.io/badge/Minecraft-1.21.1-62B47A)
![Loader](https://img.shields.io/badge/Loader-NeoForge-E68C2C)
![License](https://img.shields.io/badge/License-MIT-3DA639)
[![Build](https://github.com/BlueShell77/SimpleCharcoalPit/actions/workflows/build.yml/badge.svg)](https://github.com/BlueShell77/SimpleCharcoalPit/actions/workflows/build.yml)

An immersive way to make charcoal in Minecraft: stack logs into a tightly packed
pit, bury them under non-flammable blocks, and set the pile alight. A sealed,
burning pit slowly smolders the logs into charcoal while venting smoke from the
top.

## How it works

1. **Build the pit.** Dig out a hole and pack it with logs (any block tagged
   `#minecraft:logs`), or simply stack logs on the ground.
2. **Cover it up.** Bury the logs completely under non-flammable, solid blocks
   such as dirt, stone, sand, or gravel. Every exposed face of every log must be
   touching either another log or a non-flammable cover block.
3. **Light it.** Right-click any log with **flint and steel** (or a **fire
   charge**). The fire creeps through the touching pile, turning the logs into
   smoldering *Charring Logs*.
4. **Wait.** Once a charring log is fully sealed it begins to char. A working pit
   emits smoke particles from the top surface. After the cook time each log turns
   into a **Charcoal Pile** that drops 1-2 charcoal when dug out (fastest with a
   shovel, and boosted by Fortune).

If a burning log is left uncovered for too long it simply burns away to nothing,
so seal the pit before the fire spreads too far.

## Balance

The pit yields about **1-2 charcoal per log** (averaging ~1.5), on par with a
furnace, but it needs no fuel and processes the whole pile in parallel. Mining a
pile with a **Fortune** tool boosts the drop using the same formula as coal ore.
That convenience is paid for with build effort, flint-and-steel durability,
real-time cooking, and the risk of losing logs if the pit is not sealed. Cook
time is `charringTime + charringTimePerLog * (logs - 1)`, so bigger pits take
longer:

| Pit size | Logs | Approx. cook time |
| -------- | ---- | ----------------- |
| 2x2x2    | 8    | ~95s              |
| 3x3x3    | 27   | ~190s             |
| 5x5x5    | 125  | ~11min            |

Charcoal can still be crafted into a **Block of Charcoal** for storage (and back
into 9 charcoal), mirroring vanilla's block of coal.

## Configuration

The common config (`config/simplecharcoalpit-common.toml`) exposes:

| Option               | Default | Description                                            |
| -------------------- | ------- | ------------------------------------------------------ |
| `charringTime`       | `1200`  | Base ticks for a single-log pit to finish.             |
| `charringTimePerLog` | `100`   | Extra ticks per additional log in the pit.             |
| `burnoutTime`        | `600`   | Ticks an exposed (uncovered) burning log survives.     |
| `requireSturdyCover` | `true`  | Whether only full, solid block faces count as cover.   |

(20 ticks = 1 second.)

## Installation

1. Install [NeoForge](https://neoforged.net/) for Minecraft 1.21.1.
2. Download the latest `simplecharcoalpit-*.jar` from
   [Modrinth](https://modrinth.com/) or the
   [Releases](https://github.com/BlueShell77/SimpleCharcoalPit/releases) page.
3. Drop the jar into your `mods/` folder.

## Building from source

Requires JDK 21.

```bash
./gradlew build        # produces the mod jar in build/libs/
./gradlew runClient    # launches a development client
```

## Contributing

Issues and pull requests are welcome at the
[issue tracker](https://github.com/BlueShell77/SimpleCharcoalPit/issues).

## License

Released under the [MIT License](LICENSE).
