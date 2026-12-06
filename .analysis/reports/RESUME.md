# OpenPolinex 当前交接

- 集成：`codex/handoff-progress-2026-11-15`。R2031 证据产生基线 `a98709c`；候选源文件 `Polinex.java` 和玩家工具初始化器保留于本地工作树，证据提交不包含它们。保留 `polinex-src/build.gradle` 等预存改动。所有新文件限定在 指定集成目录。

## 当前唯一切片：Pathfinder 启动注册与运行回归

- [R2031](../evidence/r2031-startup-registration/manifest.json)：恢复 `Polinex.d()V` 的 JNI 调用次序。JDI 证实玩家工具 `<clinit>` 的错误重载清空共用状态，随后 registrar `d()V` 将模块/编辑器 gate 写为非空；原 `<clinit>` `@20` 调的是本类 `b(Ljava/lang/String;)V`，应仅写入本类字符串字段，不能强改 gate。
- 改正后全树 javac 与离线 Gradle 成功，13 个编辑器进入注册列表、模块 loader 完成 170 个；无 JDWP 的单人夹具中，正常客户端事件链完成 Tab → Hub/其缓存 → The Park/其缓存 → 移除 sidebar 后地区 Unknown。观察器未写地区或 gate；不是原版同条件运行对照，也不是路线执行通过。
- 未通过：新达到的回调出现 `Integer→Boolean`、玩家工具 `<clinit>` NPE/后继 `NoClassDefFoundError`、`String→ArrayList`、空 `CompoundTag`；原计分板 Float 桥、包历史 `removeIf` 空谓词及退出 `ValuesView→PXDyn` 仍复现。`BUILD SUCCESSFUL` 不代表运行验收。Java 17 误选的启动未进入客户端，按环境失败剔除。R2030 基线是 [连接包派发恢复](../evidence/r2030-packet-dispatch/manifest.json)。
- 下一步：按 `final-client.log` 各首发异常的原版描述符及完整方法排查，先处理每 tick 重复的类初始化与 Boolean 强转，再修包历史谓词（两个 `removeIf` 原版各用 Kotlin `Function1` 桥接；先核 `BootstrapMethods` 和谓词分支）。保持原版注册路径，修复后复跑同一单人场景，再继续路线请求→执行→停止。不得用禁用监听器来达成无异常。

## 仍开放的验收

- Pathfinder 路线，正常退出和非空配置读写，ClickGUI 设置闭环，Route editor，Powder/Commission，空缓存构建，授权真实服务器登录/交互/断开/重连。
