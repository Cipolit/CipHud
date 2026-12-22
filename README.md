<div align="center">

<img src="src/main/resources/assets/ciphud/icon.png" width="128" alt="CipHud icon">

# CipHud

**Toggle, scale, move and round your Minecraft HUD.**

[![build](https://github.com/Cipolit/CipHud/actions/workflows/build.yml/badge.svg)](https://github.com/Cipolit/CipHud/actions/workflows/build.yml)
![Minecraft](https://img.shields.io/badge/Minecraft-26.4-3C8527)
![Loader](https://img.shields.io/badge/Loader-Fabric-DBD0B4)
[![License](https://img.shields.io/badge/License-AGPL--3.0-blue)](LICENSE)

</div>

## Features

| HUD group | On/Off | Scale | Position | Rounded |
|---|:-:|:-:|:-:|:-:|
| Actionbar | ✅ | ✅ | ✅ | ✅ |
| Hotbar area (hotbar, health, food, armor, XP) | ✅ | ✅ | ✅ | ❌ |
| Chat | ✅ | ✅ | ✅ | ✅ |
| Player list | ✅ | ✅ | ✅ | ✅ |
| Scoreboard | ✅ | ✅ | ✅ | ✅ |
| Subtitles | ✅ | ✅ | ✅ | ✅ |
| Potion effects | ✅ | ✅ | ✅ | ✅ |

- Scale from 0.5x to 2x
- X/Y offset from -800 to 800
- Corner radius from 1 to 8
- English and Indonesian

## Requirements

| | Version |
|---|---|
| Minecraft | 26.4 |
| Fabric Loader | 0.20.1 or newer |
| Java | 25 or newer |
| [Fabric API](https://modrinth.com/mod/fabric-api) | required |
| [YetAnotherConfigLib](https://modrinth.com/mod/yacl) | 3.9.12 or newer |
| [Mod Menu](https://modrinth.com/mod/modmenu) | optional |

## Installation

1. Install Fabric Loader for Minecraft 26.4.
2. Download the `CipHud` artifact from the latest successful [build](https://github.com/Cipolit/CipHud/actions/workflows/build.yml) (GitHub login required) and unzip it.
3. Put the CipHud jar, Fabric API and YetAnotherConfigLib into your `mods` folder.

## Usage

Press **Right Shift** in game, or open CipHud from Mod Menu. Settings are saved to `config/ciphud.json`.

## Building

```bash
./gradlew build
```

The jar is written to `build/libs/`.

## License

[AGPL-3.0](LICENSE) © Cipolit
