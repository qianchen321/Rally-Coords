# Rally Coords

**English** | [简体中文](doc/README.zh-CN.md)

Rally Coords is a lightweight Fabric client mod for **Minecraft Java Edition 1.21**. Use it to check your coordinates in-game, convert them to Nether coordinates, or share your location with friends. The server and other players do not need to install the mod.

## Controls

| Action | What it does |
| --- | --- |
| `G` | Opens the coordinate menu. You can change the keybind in the game's Controls settings. |
| Click a menu button | Shows the selected coordinates in your own chat only. The current position message color-codes your player name, X/Y/Z coordinates, and dimension. |
| `Shift` + click a menu button | Shares the selected coordinates as plain text in public chat. |
| `Shift` + `G` | Shares your current position in public chat without opening the menu. |

Nether coordinate conversion is available only in the Overworld. It divides X and Z by 8 and rounds down to the nearest integer; Y is not converted. The result is a coordinate estimate, not a prediction of where a portal will place you.

## Installation and builds

- **Requirements:** Minecraft Java Edition 1.21, Java 21, Fabric Loader 0.15.11 or a compatible newer version, and Fabric API for Minecraft 1.21.
- Put `rally-coords-0.1.0.jar` in your game instance's `mods` folder. Do not install the `-sources.jar`.
- To build from source, run `.\gradlew.bat build` on Windows or `./gradlew build` on Linux/macOS from the repository root. The output is in `build/libs/`.

## Credits and license

- Rally Coords is licensed under the [MIT License](LICENSE). The project started from Fabric's [official 1.21 example mod](https://github.com/FabricMC/fabric-example-mod/tree/4f46d427ec951cd0ccbd7fbe7e09fd03afbd1802), which is released under CC0.
- Inspired by [Chat Coords](https://github.com/MrBoogyBam/Chat-Coords). Rally Coords is an independent implementation, not a fork or an official continuation.
- Generative AI was used during development to help set up the project, write some UI code, and prepare this documentation. The mod does not use AI at runtime.

NOT AN OFFICIAL MINECRAFT PRODUCT. NOT APPROVED BY OR ASSOCIATED WITH MOJANG OR MICROSOFT.
