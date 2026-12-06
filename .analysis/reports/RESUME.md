# OpenPolinex 当前交接

- 集成：`codex/handoff-progress-2026-11-15`。R2019 证据产生基线 `07da03b`；入库提交从 Git 查询。复现时保留本地未提交改动，并将临时文件与输出放在自己的项目目录内。
- 事实源：本地原 jar 与 JNIC PE；原 jar SHA-256 `d85398cfd774781e888a3f36cfbfa87a4cf04235f8459bb6a00437a5d3c48a26`。最新实测 PXDyn 360、`native_decl_like` 193；文本计数可纳入注释，不判定功能完成度。

## 当前唯一切片：启动 `f()V` 的依赖闭合

- [R2008](../evidence/r2008-startup-f/manifest.json)：原 `f()` 先调用单例 `d()`，再调用两个工具类的静态 `a()`。托管正文已恢复但不接入。原 `onInitialize()` 调 `a,b,c,d,e,f`，不包括 `g`。
- 第一个静态目标：[异步提交 R2009](../evidence/r2009-startup-submit/manifest.json)、[缓存回调 R2010](../evidence/r2010-cache-init-callback/manifest.json)、[标签 R2011](../evidence/r2011-cache-enum-labels/manifest.json)、[缓存解析 R2017](../evidence/r2017-cache-resolver/manifest.json)。HTTP 仍只是隔离夹具；原/重建 `Enum.name()` 和 `a(String)` 有差异，不要造成功 fallback。
- [R2018](../evidence/r2018-macro-scheduler/manifest.json)：第二个静态目标 `a()V`（`0xaa135`）及线程工厂、周期任务已托管化。隔离原版对照通过：创建 daemon、立刻跑首轮、每五分钟固定频率、重复启动不关闭旧 executor。原周期 `b()V` 只有 return；创建的 `Function1` 被丢弃，不要补注册。全树 javac、离线 Gradle 通过。
- [R2019](../evidence/r2019-macro-initializer/manifest.json)：恢复第二个静态目标的 `$jnicClinit()V`。原版隔离冷初始化和重入均匹配：46 个驻留字符串、46 个空缓存槽、15 个新分配的宏别名对及其顺序；重置标志和时间戳，不改写执行器或超时。全树 javac、离线 Gradle 通过。
- 下一步：核对 `lambda$init$1`（`0xb1a4c`）的 `type` 缺失、无效与匹配分支，以及其 `a(JsonObject)` 下游、`a(II)` 字符串解码。`Function1` 原样丢弃，不补注册。核对 `d()` 和剩余启动依赖再接入 `f()`；不要启用原 JNI 注册表。

## 已知验收缺口

- [旧启动进单人世界证据](../evidence/r2004-build-run-verification/manifest.json) 不替代本切片运行。正常关闭、真实 HTTP、缓存消费者、空缓存构建均未验收。
- ClickGUI 设置保存与重载、真实 Pathfinder 请求→执行→停止、Powder/Commission 状态机和真实服务器登录/交互/断开/重连仍开放。R2019 没有关闭新增用户功能。
