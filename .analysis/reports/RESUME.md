# OpenPolinex 当前交接

- 集成：`codex/handoff-progress-2026-11-15`。R2021 证据产生基线 `ff91167`；入库提交从 Git 查询。仅在 `<workspace>` 内工作，不使用外部工作树或临时目录。保留预存未提交改动，特别是 `polinex-src/build.gradle`。
- 事实源：本地原 jar 与 JNIC PE；原 jar SHA-256 `d85398cfd774781e888a3f36cfbfa87a4cf04235f8459bb6a00437a5d3c48a26`。最新实测 PXDyn 360、`native_decl_like` 192；文本计数可纳入注释，不判定功能完成度。

## 当前唯一切片：启动 `f()V` 的依赖闭合

- [R2008](../evidence/r2008-startup-f/manifest.json)：原 `f()` 先调用单例 `d()`，再调用两个工具类的静态 `a()`。托管正文已恢复但不接入。原 `onInitialize()` 调 `a,b,c,d,e,f`，不包括 `g`。
- 第一个静态目标：[异步提交 R2009](../evidence/r2009-startup-submit/manifest.json)、[缓存回调 R2010](../evidence/r2010-cache-init-callback/manifest.json)、[标签 R2011](../evidence/r2011-cache-enum-labels/manifest.json)、[缓存解析 R2017](../evidence/r2017-cache-resolver/manifest.json)。HTTP 仍只是隔离夹具；原/重建 `Enum.name()` 和 `a(String)` 有差异，不要造成功 fallback。
- [R2018](../evidence/r2018-macro-scheduler/manifest.json)：第二个静态目标 `a()V`（`0xaa135`）及线程工厂、周期任务已托管化。隔离原版对照通过：创建 daemon、立刻跑首轮、每五分钟固定频率、重复启动不关闭旧 executor。原周期 `b()V` 只有 return；创建的 `Function1` 被丢弃，不要补注册。全树 javac、离线 Gradle 通过。
- [R2019](../evidence/r2019-macro-initializer/manifest.json)：恢复第二个静态目标的 `$jnicClinit()V`。原版隔离冷初始化和重入均匹配：46 个驻留字符串、46 个空缓存槽、15 个新分配的宏别名对及其顺序；重置标志和时间戳，不改写执行器或超时。全树 javac、离线 Gradle 通过。
- [R2020](../evidence/r2020-macro-decoder/manifest.json)：恢复 `a(II)Ljava/lang/String;`。全部 256 个 native 掩码分支与 Java 表一致；隔离对照匹配 2,094 次冷解码、4,188 次热缓存调用，以及三个无效输入异常。空种子早期探针作废并已重测；反射破坏整个缓存数组时原生 JVM 崩溃，Java 不模拟此异常状态。全树 javac、离线 Gradle 通过。
- [R2021](../evidence/r2021-macro-status-parser/manifest.json)：按完整字节码修复状态枚举 `b(String)`；原版隔离 48 个用例、全树 javac、离线 Gradle 通过。
- 原版 JSON 旁路已验证：`order` 在解析 `macros` 条目前写入；后者解析失败不会回滚顺序，常规更新不清除未出现的 ID。JVMTI 跟踪证实首轮 `putAll`、后续逐项 `get`/`put`、全局监听器及宏别名回调确实存在。未改 JSON 处理源码，调试会话无事件的两次 JDI 实验为 VOID。
- 下一步：用原版对照确定状态通知的触发真值表、别名回调格式、异常中断和处理顺序，并对应 `a(JsonObject)` 完整 native 路径；随后与 `lambda$init$1` 同步重建。`Function1` 原样丢弃，不补注册；核对 `d()` 和剩余启动依赖再接入 `f()`，不要启用原 JNI 注册表。

## 已知验收缺口

- [旧启动进单人世界证据](../evidence/r2004-build-run-verification/manifest.json) 不替代本切片运行。正常关闭、真实 HTTP、缓存消费者、空缓存构建均未验收。
- ClickGUI 设置保存与重载、真实 Pathfinder 请求→执行→停止、Powder/Commission 状态机和真实服务器登录/交互/断开/重连仍开放。R2021 没有关闭新增用户功能。
