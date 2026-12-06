# OpenPolinex 当前交接

- 集成：`codex/handoff-progress-2026-11-15`。R2023 证据产生基线 `229beb4`；入库提交从 Git 查询。仅在 `<workspace>` 内工作，不使用外部工作树或临时目录。保留预存未提交改动，特别是 `polinex-src/build.gradle`。
- 事实源：本地原 jar 与 JNIC PE；原 jar SHA-256 `d85398cfd774781e888a3f36cfbfa87a4cf04235f8459bb6a00437a5d3c48a26`。最新实测 PXDyn 360、`native_decl_like` 189；文本计数可纳入注释，不判定功能完成度。

## 当前唯一切片：启动 `f()V` 的依赖闭合

- [R2008](../evidence/r2008-startup-f/manifest.json)：原 `f()` 先调用单例 `d()`，再调用两个工具类的静态 `a()`。托管正文已恢复但不接入。原 `onInitialize()` 调 `a,b,c,d,e,f`，不包括 `g`。
- 第一个静态目标：[异步提交 R2009](../evidence/r2009-startup-submit/manifest.json)、[缓存回调 R2010](../evidence/r2010-cache-init-callback/manifest.json)、[标签 R2011](../evidence/r2011-cache-enum-labels/manifest.json)、[缓存解析 R2017](../evidence/r2017-cache-resolver/manifest.json)。HTTP 仍只是隔离夹具；原/重建 `Enum.name()` 和 `a(String)` 有差异，不要造成功 fallback。
- [R2018](../evidence/r2018-macro-scheduler/manifest.json)：第二个静态目标 `a()V`（`0xaa135`）及线程工厂、周期任务已托管化。隔离原版对照通过：创建 daemon、立刻跑首轮、每五分钟固定频率、重复启动不关闭旧 executor。原周期 `b()V` 只有 return；创建的 `Function1` 被丢弃，不要补注册。全树 javac、离线 Gradle 通过。
- [R2019](../evidence/r2019-macro-initializer/manifest.json)：恢复第二个静态目标的 `$jnicClinit()V`。原版隔离冷初始化和重入均匹配：46 个驻留字符串、46 个空缓存槽、15 个新分配的宏别名对及其顺序；重置标志和时间戳，不改写执行器或超时。全树 javac、离线 Gradle 通过。
- [R2020](../evidence/r2020-macro-decoder/manifest.json)：恢复 `a(II)Ljava/lang/String;`。全部 256 个 native 掩码分支与 Java 表一致；隔离对照匹配 2,094 次冷解码、4,188 次热缓存调用，以及三个无效输入异常。空种子早期探针作废并已重测；反射破坏整个缓存数组时原生 JVM 崩溃，Java 不模拟此异常状态。全树 javac、离线 Gradle 通过。
- [R2021](../evidence/r2021-macro-status-parser/manifest.json)：按完整字节码修复状态枚举 `b(String)`；原版隔离 48 个用例、全树 javac、离线 Gradle 通过。
- [R2022](../evidence/r2022-macro-json/manifest.json)：恢复 `lambda$init$1`、`a(JsonObject)` 和通知格式化。隔离对照匹配 JSON 进出、顺序先行写入、状态迁移、通知顺序与异常中断。全树 javac、离线 Gradle 通过；原 `Function1` 构造后丢弃，不补注册。
- [R2023](../evidence/r2023-startup-registration/manifest.json)：对齐 `f()` 第一处调用（ItemParser 单例 `d()V`），匹配关闭守卫时的同值写、真实总线两个监听器、异常身份和失败后重试；全树 javac、离线 Gradle 通过。
- 下一步：核对 `onInitialize()` 的 `f()` 调用位置和实际 Minecraft `gameDirectory` 前置条件，再按原入口接入并用独立工作区内游戏目录试运行，观察 ItemParser 注册、Pathfinder 初始化任务及宏调度器。不得启用原 JNI 注册表；缓存消费者和真实服务器仍分别验收。

## 已知验收缺口

- [旧启动进单人世界证据](../evidence/r2004-build-run-verification/manifest.json) 不替代本切片运行。正常关闭、真实 HTTP、缓存消费者、空缓存构建均未验收。
- ClickGUI 设置保存与重载、真实 Pathfinder 请求→执行→停止、Powder/Commission 状态机和真实服务器登录/交互/断开/重连仍开放。R2023 没有关闭新增用户功能。
