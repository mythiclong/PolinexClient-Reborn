# OpenPolinex 当前交接

- 集成：`codex/handoff-progress-2026-11-15`。R2030 证据产生基线 `f41791b`，入库提交从 Git 查询。仅在指定集成目录内产生文件，包括临时、Gradle/JVM 与游戏目录。保留预存改动，特别是 `polinex-src/build.gradle`。

## 当前唯一切片：Pathfinder 启动注册 → 玩家列表 → 地区缓存

- [R2030](../evidence/r2030-packet-dispatch/manifest.json)：恢复连接收发派发，原字节码两个完整方法逐指令匹配。全树编译、离线 Gradle 通过。夹具验证两次入站地区更新和一次出站挥手事件，但同时直接观察到 Tab 与地区监听器均未注册，Tab 原始表没有地区标签、地区缓存未加载。先前三次观察器因自带字段名错误作废。恢复派发还暴露另一监听器 `ArrayList.removeIf` 空谓词异常；原计分板和退出异常仍未解决。
- [R2029](../evidence/r2029-region-input/manifest.json) 已恢复地区注册表初始状态、空 sidebar 分支和 Tab 包条目读取；[R2028](../evidence/r2028-region-tick/manifest.json)、[R2027](../evidence/r2027-legacy-cache/manifest.json)、[R2026](../evidence/r2026-pathfinder-cache-event/manifest.json) 是下游隔离通过证据，不代表正常入口验收。
- 下一步：按原 `Polinex.d()V` 完整恢复启动路径。已解码 RVA `0x42141` 前缀：JNI 调用 `0x42241 / 0x42278 / 0x422aa` 依次调用 utility registrar 所在类的 `b()V / d()V / c()V`。原 registrar `b()V` 在索引 0/8 取地区/Tab 单例，然后经总线注册；现启动没有这条调用。核对并恢复其余 native 操作、依赖、副作用和异常顺序，不临时直注册这两个类冒充验收。之后重跑地区和缓存夹具，再检查路线请求→执行→停止。

## 仍开放的验收

- 计分板渲染、恢复派发后暴露的空谓词异常、正常退出/配置读写、ClickGUI 设置闭环、Pathfinder 路线、Powder/Commission、空缓存构建、授权真实服务器登录/交互/断开/重连。
