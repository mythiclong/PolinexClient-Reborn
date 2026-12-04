# OpenPolinex 当前交接

> 更新：2026-12-04。活动切片 R2002（客户端启动链恢复），基线 `ec54576`（R2001）。原版行为事实源 `.analysis/cracked.jar` SHA-256：`d85398cfd774781e888a3f36cfbfa87a4cf04235f8459bb6a00437a5d3c48a26`；归档不发布。

## 当前切片：R2003 PXDyn 伪类型批量清理（承接 R2002 启动链）

- 实机 `runClient --quickPlaySingleplayer "New World"` 已可达世界并稳定运行，**日志零 POLINEX ERROR**（`.analysis/run_r2002g.log`，gitignored）。
- `Polinex.a(ClientInitialized)` 与 `a(Close)` 两个 native 订阅者已按 JNIC 原生体转录（RVA 0x43ca9 / 0x472f5）：渲染线程断言、settings.aL()、pt2 日志、渲染管线类初始化触达、15 个元素单例构造、`utils...f()`；关闭时 `Config.g()` 保存 + 执行器关停。`polinex/config.json` 加载延迟到 client-initialized 事件（窗口创建后），消除 PiP 启动 NPE。
- PiP 工具类 `a(II)V` 窗口创建守卫按原字节码纠正（`map != null` 分支），`g()V`/`h()V`（帧捕获）按原完整字节码重写；日志可见 `Picture-in-Picture window opened (854x480 @ 144fps)`。
- 14 处 `throw new RuntimeException("PX-FIX break")` 经逐条 javap 核对为原版 `return` 路径，已改回（IRC、Clipping、PiP 模块及 slayer 模块），三模块加载错误消失。
- 6 处 `PXDyn` 伪类型强转按原 `checkcast` 类型修正（PiP 渲染器 4 处、PiP 渲染路径 2 处；`IIIlIllIIlIIlll...y()` 的 `Integer/PXDyn` 包装一并还原）。
- 证据：`.analysis/evidence/r2002-client-startup/manifest.json`（含源码哈希、构建/运行摘要、日志摘录）。
- R2003：`.analysis/tools/fix_pxdyn_casts.py` 按原版 invokevirtual/invokeinterface 接收者类型批量替换 PXDyn 伪强转 178 处（PXDyn 581→403，65 文件）；无法唯一确定的 173 处保持原样；机械替换后编译失败的文件已回退待人工处理；客户端复测零错误。证据：`.analysis/evidence/r2003-pxdyn-sweep/manifest.json`。

## 已知开放缺口


- 客户端已能进入单人世界且无启动错误；真实 cache consumer 的读取/切换/失效、worker 生命周期、路线结果→执行→停止/清理闭环仍未验收。
- Pathfinder 正常请求与路线执行仍开放；Powder Macro、Glacite Commission Macro 正常入口/状态机未闭合。
- 兼容服务器登录、交互、断开、重连未验收。
- R2002 改动与证据已提交至私有 openpolinex 进度分支（本轮提交，见 git log）；公开 PolinexClient-Reborn/main 的同步待双仓核验后推送。原始 JAR/native、凭据及游戏日志不发布。

## 下一步

1. 恢复 `Polinex` 其余 no-arg natives `a()..g()`（RVA 0x40106/0x4057d/0x41dd5/0x42141/0x42f34/0x43203/0x436af），替换 onInitialize 中的手工重建段。
2. 继续清理剩余 403 处 `PXDyn`：先处理批量工具无法唯一确定的 173 处（逐处对照原 `checkcast`），再处理回退的文件；优先 GUI/渲染/PiP 热路径。
3. 用原版同条件复测关闭路径（优雅退出触发 `Config.g()` 保存 + 执行器关停）。
4. 推进 Pathfinder / Powder / Commission 的功能入口验收；服务器项（登录/重连）仍挂起。
