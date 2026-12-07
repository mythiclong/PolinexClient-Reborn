# OpenPolinex 当前交接

- 集成：`codex/handoff-progress-2026-11-15`。R2037 证据基线 `6cca9dd`；R2036 证据基线 `9379a31`；R2035 证据基线 `7773f53`，包历史源码独立提交；R2034 基线 `40361a5`；R2032–R2033 证据产生基线 `a7019eb`，R2031 基线 `a98709c`；R2031–R2034 候选源码仍在本地工作树。保留 `polinex-src/build.gradle` 等预存改动；所有新文件限定在指定集成目录。

## 当前唯一切片：Pathfinder 执行器到达与正常入口

- [R2031](../evidence/r2031-startup-registration/manifest.json) 恢复启动注册顺序并纠正错误重载；单人正常入口实现 Tab → Hub/缓存 → The Park/缓存 → 移除 sidebar 后地区 Unknown。原版同条件对照与正常路线仍未验收。
- [R2032](../evidence/r2032-player-cache-init/manifest.json) 恢复缓存工具初始化器的 `b([I)V` 及 `joinToString` mask 30、原版枚举转换函数。针对该类的 NBT 空参、空前缀及后续 `NoClassDefFoundError` 未再复现。
- [R2033](../evidence/r2033-player-movement-tick/manifest.json) 按 `a(ClientTick)` 完整字节码恢复 primitive 状态和分支。3,227 个抽象用例的调用及字段写入逐项一致；全树 javac、离线 Gradle 和有外部观察器的单人缓存场景通过，`Integer→Boolean` 未再出现。没有实机验证所有移动分支，也没有用户路线执行或停止清理证据。
- [R2034](../evidence/r2034-sidebar-balance/manifest.json) 按原版先空值检查再转 `String`，去掉错误的 `ArrayList` 转换；原版 Kotlin 默认参数已核对。全树编译、离线 Gradle 及单人夹具的余额 1234 → 1334 → 不匹配仍保留 1334 和地区缓存通过。未比较原版实机或验证余额事件载荷；候选源码未合入。
- [R2035](../evidence/r2035-packet-history/manifest.json) 恢复两个 `removeIf` 的原版谓词与不溢出的 signed compare。隔离原版通过，旧版本分别复现溢出与空谓词。单人正常位置包进入真实历史列表，目标异常不再出现，先前地区与余额断言通过。
- [R2036](../evidence/r2036-sidebar-width-draw/manifest.json) 恢复计分板的类型化宽度桥；第一次实机暴露 HUD 的三处 List→段数组错误，按原版迭代后复测通过双行和单行布局、余额、地区及包历史。没有原版实机画面对照。启动缓存下载仍有空 URL，测试命中的是本地缓存。
- [R2037](../evidence/r2037-watcher-shutdown/manifest.json) 恢复退出 `G()V`。隔离原版与重建通过正常/非空门控、单键取消失败和关闭失败日志四组；使用真实 WatchService。单人正常退出无 `ValuesView→PXDyn`，世界保存通过；非空配置重载未验收。
- [R2038](../evidence/r2038-pathfind-entry/manifest.json)（证据产生基线 `68029d9`）：单人地形、地区缓存及停机断言通过，活跃命令树无 `/pathfind`，没有发出请求。两个原版归档的调试 provider 均无自动扫描所需的标记，不强行注册。首次夹具编译因 Fabric API 名称错误作废，已重编。
- [R2039](../evidence/r2039-pathfinder-expansion-callback/manifest.json)（证据产生基线 `f762931`）：恢复原版 `Function3` 邻居展开回调，全树编译与离线 Gradle 通过。修复后同一单人夹具请求不再抛出异常，但仍返回空值，未验证可达路线。首次修后运行因 Windows 内存提交失败作废；Quick Play 两次未进入世界后改用独立夹具调用 vanilla WorldOpenFlows；真请求移除了原异常，同时暴露系统聊天事件→String 的既有错误，不算零错误通过。
- [R2040](../evidence/r2040-pathfinder-support-target-and-chat-event/manifest.json)（证据产生基线 `de1dab1`）：恢复系统聊天事件发布；三条真实包经正常接收链只发布一个匹配载荷。寻路起点支撑块 y=149、同高度目标距五格，实际进入路径后处理，复现 `Byte→Boolean`（solver `a` 第 938 行，由 `b` 第 540 行调用）。
- [R2041](../evidence/r2041-pathfinder-postprocess-support-byte/manifest.json)（证据产生基线 `3123e25`）：原版 primitive 支撑块判断恢复，直接夹具返回两个节点且起终点匹配；首次因失焦暂停、没有请求而作废。
- [R2042](../evidence/r2042-pathfinder-executor-movement-bridge/manifest.json)（证据产生基线 `4a32117`）：全树编译、离线 Gradle、单人世界保存通过；先前两处拆箱异常在最终日志未见。直接夹具观察到真实位移；100 tick 未到达后显式停止。随后路线已清空，方向与跳跃键均未按下，不代表先前持键或自动完成。
- R2043：基线夹具中前进与后退持续同时按下，坐标不变。
- [R2044](../evidence/r2044-pathfinder-rotation-timer/manifest.json)（证据产生基线 `4c0ccb3`）：恢复转向事件的原版计时结果判断，全树编译及离线 Gradle 通过。实机恢复转向与位移，路线和按键在第 20 tick、夹具显式停止前已清空，但未进入目标方块。两次为新世界，绝对坐标不同，均为五格平坦 X 轴场景。
- [R2046](../evidence/r2046-pathfinder-target-simulation/manifest.json)（证据产生基线 `dfec15f`）：R2045 外置探针确认近距完成分支。恢复水平 / 高度组合条件与有符号上升判断，全树编译与离线 Gradle 通过。修后仍走原版近距完成分支，第 22 tick 路线清空、前进键从按下变为抬起；未踏入精确目标方块。
- [R2052](../evidence/r2052-ghost-macro-start-travel/manifest.json)（证据产生基线 `ee002d0`）：恢复状态分发、共用开关和传送目标工厂；启用后传送对象空值、玩家错转文字、历史数据错转数组三类异常在最终测试均未见。全树编译、离线 Gradle 与世界保存通过。直接调用已注册模块的开关使其启用并真正发送 `/warp forge`，但 vanilla 单人服务器拒绝。没有验证 UI、到达 Forge、模块生成路线或移动中取消。
- [R2053](../evidence/r2053-forge-position-packet/manifest.json)（证据产生基线 `e69c631`）：位置包基本类型修复后，原 `Integer→Boolean` 不再出现；夹具响应 7 次，位置匹配，地区 Dwarven Camp，仍重试且无路线。失焦前未触发模块的运行不计入功能验收。
- 下一步：对照 Ghost Macro `be()V`：原版在非空门控下 `aK()` 为 false 才返回；源码反了，且将原 `int[]` 当 `Object[]`。确认实际状态进入该方法分别需要哪些条件，不把位置包异常当成重试原因。

## 仍开放的验收

- Pathfinder 路线请求→执行→停止、非空配置读写、ClickGUI 设置闭环、Route editor、Powder/Commission、空缓存构建、授权真实服务器登录/交互/断开/重连。
