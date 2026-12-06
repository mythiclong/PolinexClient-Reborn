# OpenPolinex 当前交接

- 集成：`codex/handoff-progress-2026-11-15`。R2029 证据产生基线 `84c6043`，入库提交从 Git 查询。仅在指定集成目录内产生文件（包括临时目录、Gradle/JVM 缓存和游戏目录）；保留预存改动，特别是 `polinex-src/build.gradle`。

## 当前唯一切片：Pathfinder 玩家列表更新 → 地区识别 → 缓存

- [R2029](../evidence/r2029-region-input/manifest.json)：恢复地区类初始化、空计分板判定与玩家列表条目类型。全树 javac、离线 Gradle 通过；164 包、36 判定和 112 项初始字符串与原版隔离对照一致。集成服务器发送两次真实包，客户端看到 sidebar 变化但未看到 `Area:` 行、地区未变，两个缓存均未加载；观察器自身无异常。计分板渲染空引用、退出强转再次复现，配置未写入。
- 有效前置证据：[R2028 地区 tick/标签](../evidence/r2028-region-tick/manifest.json)、[R2027 本地缓存 IO](../evidence/r2027-legacy-cache/manifest.json)、[R2026 缓存事件](../evidence/r2026-pathfinder-cache-event/manifest.json)。隔离对照不能替代运行验收。R2029 已排除「地区注册表初始为 null 造成观察器中断」这一当前阻断，不等于修好实际事件分发。
- 下一步：完整对照 `ConnectionMixin.onReceive`、事件总线注册和 Tab 列表读写方法，查明玩家列表包为何不出现在地区检测输入中。先区分监听器未注册、分发未到或写入后读出失败；不直接写地区字段代替验收。之后重跑地区和缓存夹具，再检查正常路线请求→执行→停止。

## 仍开放的验收

- 计分板渲染、正常退出/配置读写、ClickGUI 设置闭环、Pathfinder 路线、Powder/Commission、空缓存构建、授权真实服务器登录/交互/断开/重连。没有一项因编译或隔离通过而自动关闭。
