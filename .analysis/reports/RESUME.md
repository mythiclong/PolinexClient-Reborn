# OpenPolinex 当前交接

- 集成：`codex/handoff-progress-2026-11-15`。R2036 证据基线 `9379a31`；R2035 证据基线 `7773f53`，包历史源码独立提交；R2034 基线 `40361a5`；R2032–R2033 证据产生基线 `a7019eb`，R2031 基线 `a98709c`；R2031–R2034 候选源码仍在本地工作树。保留 `polinex-src/build.gradle` 等预存改动；所有新文件限定在指定集成目录。

## 当前唯一切片：Pathfinder 启动注册与运行回归

- [R2031](../evidence/r2031-startup-registration/manifest.json) 恢复启动注册顺序并纠正错误重载；单人正常入口实现 Tab → Hub/缓存 → The Park/缓存 → 移除 sidebar 后地区 Unknown。原版同条件对照与正常路线仍未验收。
- [R2032](../evidence/r2032-player-cache-init/manifest.json) 恢复缓存工具初始化器的 `b([I)V` 及 `joinToString` mask 30、原版枚举转换函数。针对该类的 NBT 空参、空前缀及后续 `NoClassDefFoundError` 未再复现。
- [R2033](../evidence/r2033-player-movement-tick/manifest.json) 按 `a(ClientTick)` 完整字节码恢复 primitive 状态和分支。3,227 个抽象用例的调用及字段写入逐项一致；全树 javac、离线 Gradle 和有外部观察器的单人缓存场景通过，`Integer→Boolean` 未再出现。没有实机验证所有移动分支，也没有用户路线执行或停止清理证据。
- [R2034](../evidence/r2034-sidebar-balance/manifest.json) 按原版先空值检查再转 `String`，去掉错误的 `ArrayList` 转换；原版 Kotlin 默认参数已核对。全树编译、离线 Gradle 及单人夹具的余额 1234 → 1334 → 不匹配仍保留 1334 和地区缓存通过。未比较原版实机或验证余额事件载荷；候选源码未合入。
- [R2035](../evidence/r2035-packet-history/manifest.json) 恢复两个 `removeIf` 的原版谓词与不溢出的 signed compare。隔离原版通过，旧版本分别复现溢出与空谓词。单人正常位置包进入真实历史列表，目标异常不再出现，先前地区与余额断言通过。
- [R2036](../evidence/r2036-sidebar-width-draw/manifest.json) 恢复计分板的类型化宽度桥；第一次实机暴露 HUD 的三处 List→段数组错误，按原版迭代后复测通过双行和单行布局、余额、地区及包历史。没有原版实机画面对照。启动缓存下载仍有空 URL，测试命中的是本地缓存。
- 当前判定点：文件监听器退出 `G()V`。原版按顺序取消两个 Job/Scope，迭代取消 WatchKey，清映射并关闭 WatchService；现有 `ValuesView→PXDyn` 误转阻断后半段。下一步按完整异常表和 Kotlin 默认桥恢复取消、关闭与失败报告，再验证实际退出资源。随后走 Pathfinder 正常路线请求、执行及停止。

## 仍开放的验收

- Pathfinder 路线请求→执行→停止、非空配置读写、ClickGUI 设置闭环、Route editor、Powder/Commission、空缓存构建、授权真实服务器登录/交互/断开/重连。
