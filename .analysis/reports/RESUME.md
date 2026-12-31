# OpenPolinex 交接

## 当前基线

2026-12-31。私有分支 `codex/handoff-progress-2026-11-15`，公开分支 `main`。证据生成基线为私有 `eab833d` 加工作树，公开父提交 `75f7e3e`。入库提交由各仓库 `git log --diff-filter=A -- .analysis/evidence/restore/routes/ghost-strafe-20261231.json` 查询。本机 `build.gradle` 单独保留。

## 当前唯一切片

WALK 朝向更新。验证读到目标后发生取消或改向时，单帧仍使用原包读取的目标。核对 150 毫秒计时与三种设置入口，保留并发交错与自然运行的证据边界。

## 有效证据

- [当前批次](../evidence/restore/routes/ghost-strafe-20261231.json)修复左移条件、方向清理和 Ghost 近距追踪。20,470 个隔离用例一致，其中 5,833 个直接进入追踪方法。681 项内部检查通过，两种公开版源码入口产物一致。
- [委托工作线程](../evidence/restore/routes/commission-route-20261231.json)矮人委托 V2 到 WALK 工作线程的 14,827 个隔离用例一致。修复同目标首拒误报成功和默认参数分支。受控求解结果中有 2,220 次装入非空路线。
- [主搜索与负坐标](../evidence/restore/routes/primary-search-20261231.json)覆盖 557 个搜索场景和 768 个净空判定。R2138 旧夹具抑制了 Y 和 Z 符号扩展，已撤回其负坐标结论。改为执行各自的原始坐标辅助类后 17,421 个邻点用例匹配。[单节点与长链回溯](../evidence/restore/routes/primary-20261231.json)匹配 319 例。旧实机对照在世界准备阶段中断，记为 VOID。
- [初始化与实机](../evidence/restore/routes/managed-20261231.json)覆盖带开发依赖的单人世界、八种雪高、最近落脚点和 WALK → JUMP。独立运行缺失 MiniMessage。[空缓存联网构建](../evidence/restore/routes/movement-20261231.json)对应公开提交 `5246341`。
- [主调用表](../evidence/restore/pathfinder-entries.tsv)、[网格求解器](../evidence/restore/routes/grid-20261231.json)、[WALK](../evidence/restore/routes/walk-20261231.json)和[单人直接请求](../evidence/r2069-walk-local-lifecycle/manifest.json)分开留证。近距停止无需进入目标方块。ClickGUI 的五参签名和坐标倍率盲扫无需重做。

## 已知缺陷与后续

- 镜头更新的重复读取可在目标清空时引发异常。空缓存网址与原版叶子函数样本一致，网络下载未验。Discord 断开清理异常和开发身份的 Realms 登录告警单列。
- [native 清单](../evidence/restore/native-status.tsv)仍有 31 个原生声明和 28 个未匹配签名，其中 26 个为旧注册入口。正常宏入口、实体寻路、ClickGUI 配置、Route Editor、Powder、Commission、加载屏、航点、原版整机对照和授权服务器登录交互断开重连均待验收。
