# OpenPolinex 当前交接

- 集成：`codex/handoff-progress-2026-11-15`。R2032–R2033 证据产生基线 `a7019eb`，R2031 基线 `a98709c`；候选源码仍在本地工作树，证据提交不包含候选源码。保留 `polinex-src/build.gradle` 等预存改动；所有新文件限定在指定集成目录。

## 当前唯一切片：Pathfinder 启动注册与运行回归

- [R2031](../evidence/r2031-startup-registration/manifest.json) 恢复启动注册顺序并纠正错误重载；单人正常入口实现 Tab → Hub/缓存 → The Park/缓存 → 移除 sidebar 后地区 Unknown。原版同条件对照与正常路线仍未验收。
- [R2032](../evidence/r2032-player-cache-init/manifest.json) 恢复缓存工具初始化器的 `b([I)V` 及 `joinToString` mask 30、原版枚举转换函数。针对该类的 NBT 空参、空前缀及后续 `NoClassDefFoundError` 未再复现。
- [R2033](../evidence/r2033-player-movement-tick/manifest.json) 按 `a(ClientTick)` 完整字节码恢复 primitive 状态和分支。3,227 个抽象用例的调用及字段写入逐项一致；全树 javac、离线 Gradle 和有外部观察器的单人缓存场景通过，`Integer→Boolean` 未再出现。没有实机验证所有移动分支，也没有用户路线执行或停止清理证据。
- 仍未通过：`String→ArrayList` 位于 scoreboard 观察工具 `b()Ljava/lang/Double;` 中，现把迭代元素先转成 `ArrayList` 再转 `String`；下一步对照完整原版解析与返回分支、replace 默认参数后修复。计分板 Float 桥、包历史 `removeIf` 空谓词及退出 `ValuesView→PXDyn` 仍复现。包历史两个 `removeIf` 的原 bootstrap 已核实，按真实谓词与边界回归。不要禁用监听器来达成无异常。

## 仍开放的验收

- Pathfinder 路线请求→执行→停止、非空配置读写、ClickGUI 设置闭环、Route editor、Powder/Commission、空缓存构建、授权真实服务器登录/交互/断开/重连。
