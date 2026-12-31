# OpenPolinex 交接

## 基线

2026-12-31。私有分支 `codex/handoff-progress-2026-11-15`，公开分支 `main`。本批产生于私有 `b7da2f9` 加工作树、公开父提交 `5246341`。分别用 `git log --diff-filter=A -- .analysis/evidence/restore/routes/movement-20261231.json` 查询入库提交。本机 `build.gradle` 单独保留。构建命令见 README。

## 当前唯一切片

公开产物在 `Polinex.onInitialize → d → 模块初始化` 触发旧 `JNICLoader.<clinit>` 空指针。逐类核对已转 Java 的静态初始化，保留字段、调度和异常行为。先对照宏状态及寻路缓存初始化，再用同一积雪夹具复测实际发布 JAR。严禁恢复旧载荷或让未恢复的业务调用静默通过。

## 有效证据

- [行走与地形](../evidence/restore/routes/movement-20261231.json)包括前瞻 11,366 例、行走 13,511 例、雪层 2,213 例和 667 项内部回归。原版在一层到六层雪时判跳跃，西邻整石胜过东邻两层雪。测试使用真实方块状态，区块存储由夹具提供。第一次启动脚本过晚设置类路径，作废。修正脚本后到达上述初始化失败点。
- 同一记录含公开提交 `5246341` 从 GitHub 全新克隆、空缓存联网构建通过的命令与哈希。两种源码入口的本批离线构建一致。[矿工回调与边界](../evidence/restore/routes/walk-20261231.json)、[求解器](../evidence/restore/routes/grid-20261231.json)和[单人直接请求](../evidence/r2069-walk-local-lifecycle/manifest.json)分别留证。WALK 与网格求解器是不同执行路径。
- [寻路调用表](../evidence/restore/pathfinder-entries.tsv)中的计数差异需要逐分支核对。缓存打开异常在旧重建多执行一次空对象清理，尚无行为差异证据。近距结束无需进入目标方块。ClickGUI 五参签名和旧坐标盲扫无需重做。

## 仍开放

- 主寻路邻点的高度限制和代价分支有静态反转迹象，需整石和半砖同条件对照。宏正常激活、真实地形、取消和保存重载待验收。
- [native 清单](../evidence/restore/native-status.tsv)仍有 31 项原生声明和 5 个未匹配签名。原版整机对照、历史二进制与日志审查、授权服务器登录交互断开重连均未完成。ClickGUI 各页、Route Editor、Powder、Commission、加载屏与航点维持开放。
