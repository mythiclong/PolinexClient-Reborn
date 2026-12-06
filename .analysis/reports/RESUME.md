# OpenPolinex 当前交接

- 集成：`codex/handoff-progress-2026-11-15`。R2017 证据产生基线 `3e0273c`；入库提交从 Git 查询。复现时保留本地未提交改动，并将临时文件与输出放在自己的项目目录内。
- 原版行为事实源为本地未发布的原 jar 与 JNIC PE；原 jar SHA-256 `d85398cfd774781e888a3f36cfbfa87a4cf04235f8459bb6a00437a5d3c48a26`。现场指标：PXDyn 360、`native_decl_like` 197；两个 `native*` 匹配都会纳入部分注释，不用它们判定完成度。

## 当前唯一切片：启动 `f()V` 的依赖闭合

- R2008 已按 RVA `0x43203` 完整转录 `Polinex.f()V`：读固定静态单例并调 `d()V`，依次调两个工具类的静态 `a()V`。通过字节码操作数比对、全树 javac、Gradle build。未接入启动，未实机验收。[机器证据](../evidence/r2008-startup-f/manifest.json)
- [R2009](../evidence/r2009-startup-submit/manifest.json) 恢复第一个静态目标的异步提交；[R2010](../evidence/r2010-cache-init-callback/manifest.json) 恢复其 Pathfinder 缓存回调：`c()I` 只读一次，零值处理首项后结束，非零遍历全部，`Exception` 记录后走同一循环分支，`Error` 外传。全树构建和六项隔离用例通过，未执行原版 native 回调或真实文件操作。
- [R2011](../evidence/r2011-cache-enum-labels/manifest.json) 恢复九项 `b()` 标签；原版与重建的值及 intern 对象一致，隔离回调现按原标签记录异常。`Enum.name()` 仍不同；隔离 JDK 中原包 `a("HUB")` 因无标准 `values()` 而报 `is not an enum class`，重建则报 `No enum constant`。不改混淆字段，也不把失败解释为应增加成功 fallback。
- [R2012](../evidence/r2012-cache-resolver-dispatch/manifest.json): `a(enum)File` `[0xfb52b,0x101cb4)` has gate-zero `File.exists()` at `0xfbc23` (true reads `enum.b()` at `0xfbf76`; false reaches state `-164` after `0xfcf70`) and gate-nonzero `a(File)` then `b(enum,String)` before state `-80`. Resolver next: trace from `-164`, the post-label string-concat sequence, `-80`, and the Throwable handler destinations. The second static target `0xaa135` is still open.
- [R2013](../evidence/r2013-cache-helpers/manifest.json): restored `a(enum,String)`, `b(enum,String)`, and `a(Throwable)`. The archived native allocates a fresh empty string for all inputs; `b` passes it to the existing HTTP helper; Throwable is identity. Differential leaf checks and isolated forwarding/propagation passed with full javac and Gradle. No network or cache test.
- [R2014](../evidence/r2014-cache-clinit/manifest.json): replaced the empty `$jnicClinit()` with the recovered two-segment loop and four field stores. Unmodified original native initialization and managed body matched on missing and existing/Unicode game-directory fixtures; no cache I/O or client started. The original loader registers nine entries, but the managed `$jnicLoader()` is a placeholder, not that registration code. Do not reactivate the original table or wire `f()` while `a(enum)File` and the second startup target remain unresolved.
- [R2015](../evidence/r2015-cache-decoder/manifest.json)：`a(II)Ljava/lang/String;` 已托管化。全部 256 项 mask 来自原版分派及汇合路径；2,063 次冷解码、4,126 次热查询及空串、越界、null 三种隔离用例与原版一致。全树 javac 与本地离线 Gradle 通过。
- [R2016](../evidence/r2016-cache-hash/manifest.json)：恢复 `a(Ljava/io/File;)Ljava/lang/String;` 的文件门控、SHA-256、逐字节格式化及异常边界。原版差分 30 组通过（含目录、缺失、受控摘要提供者和错误传播）；全树 javac、离线 Gradle 通过。
- R2017（证据产生基线 `3e0273c`）恢复 `a(enum)File`；按原版门控保留子路径/基路径、JSON/Base64、关闭与异常路径。86 组文件/响应及 9 组故障注入差分通过；全树 javac、离线 Gradle 通过。真实 HTTP、正常客户端启动及缓存消费者尚未验收。[证据](../evidence/r2017-cache-resolver/manifest.json)
- 下一步：从 `Polinex.f()V` 的第二个静态目标 RVA `0xaa135` 核对完整本体和下游依赖；确认后再接入 `f()`，不要开启原注册表。
- 原版 `onInitialize` 按序调用 `a,b,c,d,e,f`，不包括 `g`；不要把未恢复的依赖接入。
- [R2007](../evidence/r2007-command-bootstrap/manifest.json)：命令初始化 `a()V` 已转录但未接入。助手在 `0x31e3c` 启动 daemon，正文 `[0x326bb,0x3f0a8)`；前缀反射 `net.minecraft.client.Minecraft` / `getInstance`，用途未判定。保留原列表空门控，不能再注册一个命令回调。

## 已知验收缺口

- [启动进单人世界旧证据](../evidence/r2004-build-run-verification/manifest.json) 不替代本切片运行，也未证明优雅退出、配置保存及关停。空缓存构建仍未验收。
- ClickGUI 设置保存与重载、真实 Pathfinder 请求→执行→停止、缓存消费者生命周期、Powder/Commission 状态机和真实服务器登录/交互/断开/重连仍开放。
- 本批是静态恢复，尚无新增可关闭的用户功能。公开同步只在可发布检查通过后进行；不发布原 jar、native 输入、运行日志或凭据。
