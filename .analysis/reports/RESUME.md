# OpenPolinex 交接

## 当前基线

2026-12-31。私有分支 `codex/handoff-progress-2026-11-15`，公开分支 `main`。证据生成基线为私有 `b8eb85e` 加工作树，公开父提交 `b6fe4d5`。入库提交由各仓库 `git log --diff-filter=A -- .analysis/evidence/restore/routes/glacite-dispatch-20261231.json` 查询。本机 `build.gradle` 单独保留。

## 当前唯一切片

WALK 可达性预检与返回路径列表的搜索。核对提示开关、普通与特殊边、父链缺口、符号坐标、默认参数和 20,000 个已访问点的上限。用两个预设传送点和相同起终点做对照，分别记录出队、成本、前驱和消息。

## 有效证据

- [当前批次](../evidence/restore/routes/glacite-dispatch-20261231.json)修复 Glacite Commission 的四个状态分派分支、位置读取顺序和距离条件。17,745 个 tick 隔离用例匹配。包括入口、矿脉和采矿回调，未操作真实角色。672 项内部检查通过，两种公开版源码入口产物一致。
- [主搜索与负坐标](../evidence/restore/routes/primary-search-20261231.json)覆盖 557 个搜索场景和 768 个净空判定。R2138 旧夹具抑制了 Y 和 Z 符号扩展，已撤回其负坐标结论。改为执行各自的原始坐标辅助类后 17,421 个邻点用例匹配。[单节点与长链回溯](../evidence/restore/routes/primary-20261231.json)匹配 319 例。旧实机对照在世界准备阶段中断，记为 VOID。
- [初始化与实机](../evidence/restore/routes/managed-20261231.json)覆盖带开发依赖的单人世界、八种雪高、最近落脚点和 WALK → JUMP。独立运行缺失 MiniMessage。[空缓存联网构建](../evidence/restore/routes/movement-20261231.json)对应公开提交 `5246341`。
- [主调用表](../evidence/restore/pathfinder-entries.tsv)、[网格求解器](../evidence/restore/routes/grid-20261231.json)、[WALK](../evidence/restore/routes/walk-20261231.json)和[单人直接请求](../evidence/r2069-walk-local-lifecycle/manifest.json)分开留证。近距停止无需进入目标方块。ClickGUI 的五参签名和坐标倍率盲扫无需重做。

## 已知缺陷与后续

- 异步回调、WALK 提示与重算、短路径转向、实体预取装路和特殊移动边有静态疑点，待逐项对照。空缓存网址与原版叶子函数样本一致，网络下载未验。Discord 断开清理异常和开发身份的 Realms 登录告警单列。
- [native 清单](../evidence/restore/native-status.tsv)仍有 31 个原生声明和 28 个未匹配签名，其中 26 个为旧注册入口。正常宏入口、实体寻路、ClickGUI 配置、Route Editor、Powder、Commission、加载屏、航点、原版整机对照和授权服务器登录交互断开重连均待验收。
