# OpenPolinex 交接

## 基线

2026-12-31。私有分支 `codex/handoff-progress-2026-11-15`，公开分支 `main`。本批产生于私有 `d4b6d49` 加工作树、公开父提交 `44dccda`。各仓库执行 `git log --diff-filter=A -- .analysis/evidence/restore/routes/managed-20261231.json` 查询入库提交。本机 `build.gradle` 单独保留，不纳入提交。

## 当前唯一切片

主求解器邻点评分 `a(Node,Node,D,Z)Unit`。原版偏移 38–50 限制普通边上升不超过 1 格，92–105 只对特殊边加 2。核对上坡、下坡、同类地表、已有节点降价和重新入队。用半砖到高一格整石与整石到整石作对照，比较实际队列、累计代价和前驱。普通边由直邻及斜邻展开处传 false。

## 有效证据

- [初始化与实机](../evidence/restore/routes/managed-20261231.json)记录旧加载器失败、保留开发依赖时新 JAR 进入单人世界并正常存档退出，以及独立运行缺失 MiniMessage。实测 8 种雪高，最近落脚点两次均为西邻整石，向六层雪移动的动作判为 JUMP。[独立夹具](../evidence/restore/ore/SnowTerrainWorld.java)只可用于一次性新建测试世界。没有验证宏开关或真实服务器。
- 23 个已转 Java 的类移除旧注册入口，保留 9 个业务初始化调用。232 个保留方法在统一常量池并排除调试信息后与上个重建版本一致。667 项内部检查通过，公开构建的两种源码入口产物相同。[空缓存联网构建](../evidence/restore/routes/movement-20261231.json)针对公开提交 `5246341`。
- [主调用表](../evidence/restore/pathfinder-entries.tsv)、[网格求解器](../evidence/restore/routes/grid-20261231.json)、[WALK](../evidence/restore/routes/walk-20261231.json)和[单人直接请求](../evidence/r2069-walk-local-lifecycle/manifest.json)分别留证。调用次数差异需结合分支判断。近距停止无需进入目标方块。ClickGUI 旧五参签名和倍率盲扫无需重做。

## 已知缺陷与后续

- 运行依赖仍需拆分。9 个区域缓存 URL 为空，Discord 断开清理报空指针。开发身份的 Realms 登录告警单列。不要把缓存失败视作联网验证。
- [native 清单](../evidence/restore/native-status.tsv)仍有 31 个原生声明，28 个原 native 签名未匹配，其中 26 个为旧注册入口。正常宏入口、实体寻路、ClickGUI 配置、Route Editor、Powder、Commission、加载屏与航点均待验收。历史二进制与日志审查、原版整机对照和授权服务器登录交互断开重连仍开放。
