# OpenPolinex 交接

## 当前基线

2027-01-01。私有分支 `codex/handoff-progress-2026-11-15`，公开分支 `main`。证据生成基线为私有 `52c749f` 加工作树，公开父提交 `8493ec1`。入库提交由各仓库 `git log --diff-filter=A -- .analysis/evidence/restore/routes/etherwarp-world-20270101.json` 查询。本机 `build.gradle` 单独保留。

## 当前唯一切片

优先修复 Etherwarp Overlay 收到物品使用事件后将整数转成布尔、提交空任务的错误。对照从渲染命中到客户端任务的坐标与动作顺序，再核查宏调用方和瞄点缓存。

## 有效证据

- [当前批次](../evidence/restore/routes/etherwarp-world-20270101.json)Etherwarp 世界射线、净空和命中复制的 6,909 个受控对照通过。旧版 28 个结果差异来自备用复制分支，尚未证明会改变正常传送。当前使用受控区块和 Minecraft 方块状态。720 项内部检查通过，两种公开版源码入口产物一致。
- [Glacite 矿脉](../evidence/restore/routes/glacite-veins-20270101.json)恢复 Glacite 矿脉选择，修正备用分支读取采矿器和候选类型检查的顺序。原包与重建版在 4,599 个受控场景中结果一致，含 6,675 次路线尝试。
- [Powder 方向搜索](../evidence/restore/routes/powder-direction-20261231.json)修复 Powder 采矿路线 [邻域判定](../evidence/restore/routes/powder-neighborhood-20261231.json)和侧路重试、选择。402 个场景共执行 8,135 次搜索尝试，131 次转向。输入为受控缓存，不涉及实际区块和人物运动。
- [发布包依赖](../evidence/restore/routes/runtime-libraries-20261231.json)内嵌 15 个可核验的 Maven 运行库。隔离测试通过 MiniMessage、JSON 服务、命令注解扫描和 92 个调用签名解析。移除 MiniMessage 的负控产生预期异常。
- [WALK 转向](../evidence/restore/routes/rotation-read-20261231.json)修复 WALK 的坐标、角度和激活状态重复读取。7,681 次对照一致，2,650 次受控交错中旧版意外空值问题未再出现。
- [委托工作线程](../evidence/restore/routes/commission-route-20261231.json)矮人委托 V2 到 WALK 工作线程的 14,827 个隔离用例一致。修复同目标首拒误报成功和默认参数分支。受控求解结果中有 2,220 次装入非空路线。
- [主搜索与负坐标](../evidence/restore/routes/primary-search-20261231.json)覆盖 557 个搜索场景和 768 个净空判定。R2138 旧夹具抑制了 Y 和 Z 符号扩展，已撤回其负坐标结论。改为执行各自的原始坐标辅助类后 17,421 个邻点用例匹配。[单节点与长链回溯](../evidence/restore/routes/primary-20261231.json)匹配 319 例。旧实机对照在世界准备阶段中断，记为 VOID。
- [初始化与实机](../evidence/restore/routes/managed-20261231.json)覆盖带开发依赖的单人世界、八种雪高、最近落脚点和 WALK → JUMP。该次独立运行因缺失 MiniMessage 中断。新包待重新启动验收。[空缓存联网构建](../evidence/restore/routes/movement-20261231.json)对应公开提交 `5246341`。[依赖空缓存复测](../evidence/restore/routes/runtime-cold-20261231.json)使用已安装的 Gradle 9.7.1，公开提交 `b4f58b0` 的产物与热缓存一致。此前 Wrapper 下载超时。
- [主调用表](../evidence/restore/pathfinder-entries.tsv)、[网格求解器](../evidence/restore/routes/grid-20261231.json)、[WALK](../evidence/restore/routes/walk-20261231.json)和[单人直接请求](../evidence/r2069-walk-local-lifecycle/manifest.json)分开留证。近距停止无需进入目标方块。ClickGUI 的五参签名和坐标倍率盲扫无需重做。

## 已知缺陷与后续

- WALK 工作线程检查请求代次后仍可能发布过期结果。两侧受控交错均复现。Glacite 同批多个落脚点无效时，按原下标依次删除可能越界。原包与重建版均复现，未改写原算法。最近落脚点的非零备用模式在外循环不前进，原包与重建版限次观察一致，自然可达性未证。空缓存网址与原版叶子函数样本一致，网络下载未验。Discord 断开清理异常和开发身份的 Realms 登录告警单列。
- [native 清单](../evidence/restore/native-status.tsv)仍有 31 个原生声明和 28 个未匹配签名，其中 26 个为旧注册入口。正常宏入口、实体寻路、ClickGUI 配置、Route Editor、Powder、Commission、加载屏、航点、原版整机对照和授权服务器登录交互断开重连均待验收。
