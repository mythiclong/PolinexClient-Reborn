# OpenPolinex 交接

## 基线

2026-12-31。私有分支 `codex/handoff-progress-2026-11-15`，公开分支 `main`。本批证据产生于 `5107c1f` 加工作树，公开父提交为 `47f59b2`。两边的入库提交分别用 `git log --diff-filter=A -- .analysis/evidence/restore/routes/grid-20261231.json` 查询。未提交的本机 `build.gradle` 单独保留。构建使用仓库自带的 `-I gradle/source.init.gradle`。

## 当前唯一切片

核对[寻路包外层调用](../evidence/restore/pathfinder-entries.tsv)中以 `BlockPos`、`int` 和模块实例为参数、返回 `kotlin.Unit` 的回调。原件调用默认参数桥并读取节点位置，重建调用了普通重载。读取双方完整方法、核对 mask 和结果使用，做同输入的正反例。统计差异本身不能判定行为偏差。

## 有效证据

- [求解器和构建](../evidence/restore/routes/grid-20261231.json)记录了路线目录读写、603 个求解器对照、3,840 个遮挡查询、661 项内部回归。两种源码入口从隔离检出目录构建出同一 JAR。可读版只覆盖网格求解器。隔离改参影响 15 个用例，复原后产物哈希一致。
- [WALK 直接请求](../evidence/r2069-walk-local-lifecycle/manifest.json)已覆盖单人世界完成、移动中取消与按键清理。[宏派发](../evidence/r2071-ghost-route-dispatch/manifest.json)和[非法路线文件保留](../evidence/r2073-route-file-preservation/manifest.json)单列。网格求解器的六个类未发现其他类直接调用，不能把它的对照结果算到 WALK。
- [历史构建索引](../evidence/restore/history-batch.json)区分旧版单人夹具和本次打包。R2031 至 R2034 的启动、缓存、移动及余额候选经后续针对性复核一起纳入，仍无完整启动等价结论。

## 仍开放

- 逐项复核寻路入口差异、雪层选点、真实地形及宏正常启用。原版近距停止不要求进入目标方块。
- [native 清单](../evidence/restore/native-status.tsv)仍有 31 个原生声明、5 个缺失签名。入口初始化可达旧加载器，公开构建的游戏启动未验收。空依赖缓存构建、公开历史中既有二进制和日志的发布审查、授权真实服务器四步验收均待完成。
- ClickGUI 的五参签名和现有点击坐标转换已有对照。不得按旧候选点扫屏，先识别当前控件和展开状态。各页显示、设置保存重载、Route Editor、Powder、Commission、加载屏及航点维持开放。
