# OpenPolinex 当前交接

## Pathfinder 的 WALK 执行器

集成分支 `codex/handoff-progress-2026-11-15`。[R2057](../evidence/r2057-walk-render/manifest.json) 产生于 `2ad23a9` 和工作树，入库提交以 Git 历史为准。工作目录固定在项目仓库。保留预存的 `build.gradle` 与 R2031–R2034 本地候选源码。

- 原版 Ghost Macro 的 WALK 使用单独的执行器，通过默认参数桥发出请求。[R2056 测试](../evidence/r2056-walk-worker/WalkWorkerRegression.java) 提取原版和重建的 worker 方法，在同一组替身上对照 8 个场景。异步任务启动、过期结果处理、路线复制、已加载范围和预计算推进已恢复。全树 javac 和本地离线 Gradle 通过。
- R2057 恢复 WALK 路线渲染事件。方框、连线和状态清理的调用顺序在 8 个隔离场景与原版一致，游戏内画面仍待验证。
- [R2069](../evidence/r2069-walk-local-lifecycle/manifest.json) 证据基线为 9be8e28 加工作树。恢复失败提示、投影比较和首节点到达回退。单人直接发出两节点 WALK 请求，验证自然完成及持前进键时主动取消，方向与跳跃键已清理。原版清理方法不写冲刺键。下一步恢复 Ghost Macro 启用链并从正常入口验证 WALK。
- [R2070–R2071](../evidence/r2071-ghost-route-dispatch/manifest.json) 恢复 Ghost Macro 的 WALK/WARP 派发和 Ghost Editor 的路线选择。全树 javac、离线 Gradle 通过。启用仍需恢复宏状态函数，之后验证真实路线文件和正常开关入口。
- [R2073](../evidence/r2073-route-file-preservation/manifest.json) 恢复空路线回退时的文件存在性检查。使用同一单人夹具确认损坏 JSON 从被覆盖变为保留原文，有效 WALK 坐标与类型不变。
- [R2046](../evidence/r2046-pathfinder-target-simulation/manifest.json) 对另一个执行器的直接请求验证了近距停止和前进键释放。[R2055](../evidence/r2055-ghost-recovery-gate/manifest.json) 纠正了 Ghost Macro 启用解读，`onEnable` 仍有状态工具原生方法缺失。此问题待单独恢复，当前可推进 WALK 核心。

## 仍开放

完整 Pathfinder 调用图、可读版本的构建回归、ClickGUI、Route Editor、Powder、Commission、空缓存构建以及授权真实服务器测试。公开仓历史树仍有旧归档、DLL 和日志，发布检查尚未完成。
