# OpenPolinex 当前交接

> 更新：2026-12-04。活动切片 R2002（客户端启动链恢复），基线 `ec54576`（R2001）。原版行为事实源 `.analysis/cracked.jar` SHA-256：`d85398cfd774781e888a3f36cfbfa87a4cf04235f8459bb6a00437a5d3c48a26`；归档不发布。

## 当前切片：R2003 PXDyn 伪类型批量清理（承接 R2002 启动链）

- 实机 `runClient --quickPlaySingleplayer "New World"` 已可达世界并稳定运行，**日志零 POLINEX ERROR**（`.analysis/run_r2002g.log`，gitignored）。
- `Polinex.a(ClientInitialized)` 与 `a(Close)` 两个 native 订阅者已按 JNIC 原生体转录（RVA 0x43ca9 / 0x472f5）：渲染线程断言、settings.aL()、pt2 日志、渲染管线类初始化触达、15 个元素单例构造、`utils...f()`；关闭时 `Config.g()` 保存 + 执行器关停。`polinex/config.json` 加载延迟到 client-initialized 事件（窗口创建后），消除 PiP 启动 NPE。
- PiP 工具类 `a(II)V` 窗口创建守卫按原字节码纠正（`map != null` 分支），`g()V`/`h()V`（帧捕获）按原完整字节码重写；日志可见 `Picture-in-Picture window opened (854x480 @ 144fps)`。
- 14 处 `throw new RuntimeException("PX-FIX break")` 经逐条 javap 核对为原版 `return` 路径，已改回（IRC、Clipping、PiP 模块及 slayer 模块），三模块加载错误消失。
- 6 处 `PXDyn` 伪类型强转按原 `checkcast` 类型修正（PiP 渲染器 4 处、PiP 渲染路径 2 处；`IIIlIllIIlIIlll...y()` 的 `Integer/PXDyn` 包装一并还原）。
- 证据：`.analysis/evidence/r2002-client-startup/manifest.json`（含源码哈希、构建/运行摘要、日志摘录）。
- R2002/R2003 源码与证据已推送公开仓 `PolinexClient-Reborn/main`（b357e1a，双仓文件 blob 已核对一致）。
- R2005：解码两个最小 `Polinex` 原生启动方法并接入 onInitialize：
  - `c()`（RVA 0x41dd5）= 日志 “Init Polinex Events” + 事件桥 `events.impl.base.IIlllIlIIIllll….a()`（注册 ClientTick/LevelRender/EntityLoad/LevelChange/ChunkLoad/HUD 等 Fabric 回调）；
  - `e()`（RVA 0x42f34）= 日志 “Init Polinex Listeners.” + 监听器注册表 `IlIllIIllIlIlIl….a()`（向模组总线注册 5 个固定监听器）。
  两者此前均无 Java 调用者（仅原生可达），实机日志已见 “Init Polinex Events”/“Registering 5 listeners”/“Listeners initialized”，进入世界零错误。证据：`.analysis/evidence/r2005-event-bridge/manifest.json`。
- `a()`（RVA 0x40106）已解出日志 “Init Polinex Commands”，但后续命令分发器字段/方法操作数尚未完全确认，且仓库内已有命令注册路径，暂不接入以免重复注册。
- R2003：`.analysis/tools/fix_pxdyn_casts.py` 按原版 invokevirtual/invokeinterface 接收者类型批量替换 PXDyn 伪强转 178 处（PXDyn 581→403，65 文件）；随后按“接口优先”策略（Collection/Iterator/List/Map/Number/Comparable/String）再修 39 处（403→362，含两批策略增量），实机复测零错误；无法唯一确定的 172 处保持原样（见 `.analysis/reports/R2003-pxdyn-remaining.json`）；机械替换后编译失败的文件已回退待人工处理；追加的“producer-chain”精度尝试（按表达式来源调用在字节码中配对）也未能通过编译，已放弃，剩余站点须逐处对照原 `checkcast` 人工处理；客户端复测零错误。证据：`.analysis/evidence/r2003-pxdyn-sweep/manifest.json`。

## 环境备注与构建验证（2026-12-04）

- 本机内存压力大（提交余量曾低至 0.2 GB），默认 `gradlew build/runClient` 会因 JVM 无法提交堆内存失败（`hs_err_*`，非代码问题）。
- 已验证可重复的受限内存构建/运行命令（`.analysis/tools/verify_build.sh [run]`）：`JAVA_TOOL_OPTIONS="-Xmx2g -Xms128m"` + `--no-daemon -Dorg.gradle.jvmargs="-Xmx1500m" --max-workers=2`。`build` 在该配置下 `BUILD SUCCESSFUL`；`runClient` 进入世界并零 `POLINEX ERROR`（含 `ec91690` 改动）。证据：`.analysis/evidence/r2004-build-run-verification/manifest.json`。

## 已知开放缺口


- 客户端已能进入单人世界且无启动错误；真实 cache consumer 的读取/切换/失效、worker 生命周期、路线结果→执行→停止/清理闭环仍未验收。
- Pathfinder 正常请求与路线执行仍开放；Powder Macro、Glacite Commission Macro 正常入口/状态机未闭合。
- 兼容服务器登录、交互、断开、重连未验收。
- R2002/R2003 改动与证据已推送私有 openpolinex 进度分支与公开 PolinexClient-Reborn/main（b357e1a）；双仓 Polinex.java blob 哈希一致。原始 JAR/native、凭据及游戏日志不发布。

## 下一步

1. 恢复 `Polinex` 其余 no-arg natives `a()..g()`（RVA 0x40106/0x4057d/0x41dd5/0x42141/0x42f34/0x43203/0x436af），替换 onInitialize 中的手工重建段。
2. 继续清理剩余 403 处 `PXDyn`：先处理批量工具无法唯一确定的 173 处（逐处对照原 `checkcast`），再处理回退的文件；优先 GUI/渲染/PiP 热路径。
3. 用原版同条件复测关闭路径（优雅退出触发 `Config.g()` 保存 + 执行器关停）；`ec91690` 的单点 ItemStack 强转尚未实机复测（GUI 物品提示路径）。
4. 推进 Pathfinder / Powder / Commission 的功能入口验收；服务器项（登录/重连）仍挂起。
