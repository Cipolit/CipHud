# CipHud

Client-side Fabric mod for Minecraft 26.4: toggle, scale, move and round HUD elements.

## Features
- Groups: actionbar, hotbar area, chat, tab list, scoreboard, subtitles, potion effects
- Per group: on/off, scale (0.5x to 2x), X/Y offset
- Rounded backgrounds (radius 1 to 8) for all groups except the hotbar area
- English and Indonesian
- Config screen opens with Right Shift or from Mod Menu (optional); saved to `config/ciphud.json`

## Requirements
Fabric Loader 0.20.1+, Fabric API, YetAnotherConfigLib 3.9.12+, Java 25

## Build
`./gradlew build`, output in `build/libs/`.
