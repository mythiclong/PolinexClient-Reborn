# OpenPolinex 当前交接

- 集成：`codex/handoff-progress-2026-11-15`。R2028 证据产生基线 `73afdb5`；入库提交从 Git 查询。仅在 集成工作区 内工作，不使用外部工作树或临时目录。保留预存未提交改动，特别是 `polinex-src/build.gradle`。
- 事实源：本地原 jar 与 JNIC PE；原 jar SHA-256 `d85398cfd774781e888a3f36cfbfa87a4cf04235f8459bb6a00437a5d3c48a26`。最新实测 PXDyn 360；业务 native 声明未变。文本计数不是功能完成度。

## 当前唯一切片：Pathfinder 正常路径接通缓存

- [R2028](../evidence/r2028-region-tick/manifest.json)：恢复原地区探测 tick 与 31 个标签，按原版比较地区写入、限时和通知顺序。23,040 组 tick 与全部标签的隔离对照通过。无探针单人启动/存档通过，未见地区切换或有效缓存；已知退出强转重现，未保存配置。
- [R2027](../evidence/r2027-legacy-cache/manifest.json)：执行原版和现有构建中提取的旧版读取器，对 13 组真实本地文件夹具检验实际键值、就绪、非法文件及异常恢复，全部相符。替换了地区/索引安装等外部依赖，未触发正常客户端事件；无生产源码改动。
- [R2026](../evidence/r2026-pathfinder-cache-event/manifest.json)：恢复缓存刷新事件的两条地区门控及同值回写，保持缓存清空→发布→异步提交顺序；2,016 组原版对照全通过，执行器为替身、不执行加载任务。正常单人启动可进世界，未观察到有效缓存加载，关闭时 R2024 的 `ValuesView → PXDyn` 再次复现（13 次）；未写配置。
- [R2025](../evidence/r2025-raycast-entry/manifest.json)：恢复玩家射线 `a(D)` 的显式 singleton、mask 8 桥接及未命中伴生对象初始化。隔离原版对照通过；无探针客户端进入单人世界约 28 秒，原异常未重现，正常关闭后存档成功。退出强转异常本次也未重现，但未改其源码，配置文件仍未生成。
- [R2024](../evidence/r2024-startup-f-entry/manifest.json)：按原 `onInitialize()V` 最后一步接入 `this.f()`，保留其余混合启动正文。全树 javac 和离线 Gradle 通过。正常 Fabric 入口创建 Pathfinder 缓存目录、启动宏 daemon 并进入隔离单人世界。改前对照未创建缓存目录或调度线程，仍可进世界；两版都有相同的世界渲染空引用、退出 `PXDyn` 强转异常，未生成配置。
- [R2017](../evidence/r2017-cache-resolver/manifest.json) 用文件／HTTP 替身测过缓存解析分支；R2024 正常客户端的 9 个地区均因空 URL 报 `MalformedURLException`，没有有效缓存。严禁添加成功 fallback。[R2023](../evidence/r2023-startup-registration/manifest.json) 单独证明 ItemParser 的真实总线注册分支；[R2018](../evidence/r2018-macro-scheduler/manifest.json) 单独证明调度语义。原调度任务为 return-only；原 `Function1` 构造后丢弃，不补注册。
- 下一步：用隔离客户端的本地测试世界和实际 scoreboard/tablist 数据触发地区变化，观察两种缓存对象、异步读取和就绪状态。若未触发，分别核对 scoreboard 检测和玩家列表包到地区解析器的正常入口，不直接写地区字段代替验收。之后验证真实路线请求→执行→停止。

## 仍开放的验收

- R2025 后仍需命中/未命中实际射线对照，以及配置保存和重载。R2024 退出强转错误已于 R2026 再现，干净退出和配置保存仍未通过。
- ClickGUI 设置闭环、Pathfinder 请求→执行→停止、Powder/Commission、空缓存构建、授权真实服务器登录/交互/断开/重连均未验收；缓存事件隔离通过，不代表寻路或宏已闭环。
