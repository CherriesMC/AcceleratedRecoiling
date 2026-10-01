# 加速碰撞 (Accelerated Recoiling)

加速碰撞是一个适用于 LeavesMC 的 Minecraft 服务端实体碰撞优化插件，以保留原版实体推挤和挤压规则为前提，降低碰撞查询开销

官方交流群：1023713677

## 特性

- 保留原版实体查询顺序、推挤调用时机与挤压伤害规则的同时大幅度提升了碰撞筛选的性能。
- 根据 CPU 能力自动选择计算SIMD指令集

## 性能

### 与原版对比

环境: Windows x64、Minecraft 1.21.8 / LeavesMC

实体在 2×2 围栏内持续施加水平速度，保留实体tick 清空AI目标 关闭重力 关闭挤压伤害

| 实体数量 / 布局 | 原版 | AR | 原版耗时 / AR 耗时 |
| --- | ---: | ---: | ---: |
| 1024 / 集中 | 36.021 | 11.523 | 3.13× |
| 1024 / 分组（8）| 16.825 | 8.748 | 1.92× |
| 3072 / 集中 | 593.188 | 28.793 | 20.60× |
| 3072 / 分组（8）| 207.346 | 18.907 | 10.97× |


### 与旧版本的加速碰撞相比

| 实体数量 | FFM后端 | NATIVE_BATCHED | 加速倍率 |
| ---: | ---: | ---: | ---: |
| 2048 | 103.43 | 25.99 | 3.98× |
| 4096 | 450.57 | 68.63 | 6.56× |
| 8192 | 1789.51 | 241.91 | 7.40× |

## 环境与安装

需要 LeavesMC 1.21.8 服务端，并以 `-Dleavesclip.enable.mixin=true` 启动（LeavesMC 自带的 `runLeavesclip` 任务已默认开启）。

将插件 JAR 放入服务端的 `plugins` 目录。

## 配置

首次启动后会在 `plugins/AcceleratedRecoiling/config.yml` 生成配置文件：

```yaml
enable-entity-collision: true
full-bounding-box-ladders: false
```

`enable-entity-collision` 设为 `false` 可关闭优化，恢复原版碰撞流程。

## 构建

使用 JDK 21。

本插件直接以 Mojang 映射编译 NMS，而 `org.leavesmc.leaves:leaves-server` 并未发布到 Maven，因此需要一份本地构建的 Leaves 服务端 jar。先在 LeavesMC 源码中构建出 `leaves-server/build/libs/leaves-server-<version>.jar`，再通过 `gradle.properties` 的 `leaves_server_jar` 指向它（默认 `../LeapMC/leaves-server/build/libs/leaves-server-1.21.8-R0.1-SNAPSHOT.jar`），或使用 `-Pleaves_server_jar=<path>` 覆盖。

```
./gradlew jar
```

Gradle 将下载位于 GitHub Release 中的由 `cpp_toolchain_version` 指定的 `cpptoolchain.zip`，并构建为二进制动态库。产物位于 `build/libs/`。

## 支持与赞助

如果你喜欢 **加速碰撞 (Accelerated Recoiling)**，欢迎来 **[这里](https://github.com/wiyuka-owo/AcceleratedRecoiling/blob/master/3ae91be2c6a1e7447635b7b1b7454ffc.jpeg)** 请wiyuka吃一顿带鱼哦 owo

## 鸣谢与开源协议

本项目基于 **MIT 协议** 开源。
特别感谢以下开发者对本项目的核心思路与代码移植提供的巨大帮助：

*   **[Argon4W](https://github.com/Argon4W)**: 原始构思与核心思路。
*   **[fireboy637](https://github.com/fireboy637)**: Architectury API 移植方案的核心代码。
*   **[hydropuse](https://github.com/hydropuse)**: JDK 22 兼容方案的核心代码。
*   **[wellcoming](https://github.com/wellcoming)**: Docker Ubuntu镜像解决方案。
*   **[grayawa](https://github.com/grayawa)**: Linux 上的构建问题修复
*   **[TomatoPuddin](https://github.com/TomatoPuddin)**: 跨平台构建(Windows/Linux/MacOS/Android) 与 C++ 层的重构
