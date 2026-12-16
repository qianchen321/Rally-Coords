# Rally Coords · 集合坐标

一个面向 Minecraft Java **1.21** 的 Fabric 客户端小模组：在游戏里查看坐标、换算下界位置，也可以把位置发给一起玩的朋友。服务端无需安装此模组。

## 使用方法

| 操作 | 效果 |
| --- | --- |
| `G` | 打开坐标菜单，可在游戏的按键设置里改键 |
| 普通点击菜单按钮 | 只在自己的聊天栏显示坐标 |
| `Shift` + 点击 | 把所选坐标以纯文本发到公共聊天 |
| `Shift` + `G` | 不开菜单，直接把当前位置发到公共聊天 |

下界坐标换算只在主世界启用：将 X 和 Z 分别除以 8 并向下取整，不换算 Y；它不是对传送门实际落点的预测。

## 安装与构建

- 客户端：Minecraft Java 1.21、Java 21、Fabric Loader 0.15.11 或兼容版本，以及适用于 1.21 的 Fabric API。
- 将构建生成的 `rally-coords-0.1.0.jar` 放进游戏实例的 `mods` 目录，不要使用 `-sources.jar`。
- 在项目根目录运行 `./gradlew.bat build`（Windows）或 `./gradlew build`（Linux/macOS）。产物在 `build/libs/`。

## 来源与许可证

- 项目使用 [MIT 许可证](LICENSE)。工程起步于 [Fabric 官方 1.21 示例](https://github.com/FabricMC/fabric-example-mod/tree/4f46d427ec951cd0ccbd7fbe7e09fd03afbd1802)（CC0）。
- 功能灵感来自 [Chat Coords](https://github.com/MrBoogyBam/Chat-Coords)，这是独立实现，不是它的 fork 或官方续作。
- 开发过程中使用了生成式 AI 协助搭建工程、编写部分界面代码和整理本文档；模组运行时不使用 AI。

NOT AN OFFICIAL MINECRAFT PRODUCT. NOT APPROVED BY OR ASSOCIATED WITH MOJANG OR MICROSOFT.
