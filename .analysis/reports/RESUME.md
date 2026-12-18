# OpenPolinex 当前交接

## Pathfinder 的 WALK 执行器

集成分支 `codex/handoff-progress-2026-11-15`。[R2056](../evidence/r2056-walk-worker/manifest.json) 产生于 `01adb82` 和工作树，入库提交以 Git 历史为准。工作目录固定在项目仓库。保留预存的 `build.gradle` 与 R2031–R2034 本地候选源码。

- 原版 Ghost Macro 的 WALK 使用单独的执行器，通过默认参数桥发出请求。[R2056 测试](../evidence/r2056-walk-worker/WalkWorkerRegression.java) 提取原版和重建的 worker 方法，在同一组替身上对照 8 个场景。异步任务启动、过期结果处理、路线复制、已加载范围和预计算推进已恢复。全树 javac 和本地离线 Gradle 通过。
- WALK 的两个订阅方法仍只有反编译注释。下一步先还原移动 tick 的完整字节码，随后处理另一事件入口，补充映射和隔离对照。任务启动、客户端碰撞、移动、停止和按键释放仍需实机验证。
- [R2046](../evidence/r2046-pathfinder-target-simulation/manifest.json) 对另一个执行器的直接请求验证了近距停止和前进键释放。[R2055](../evidence/r2055-ghost-recovery-gate/manifest.json) 纠正了 Ghost Macro 启用解读，`onEnable` 仍有状态工具原生方法缺失。此问题待单独恢复，当前可推进 WALK 核心。

## 仍开放

完整 Pathfinder 调用图、可读版本的构建回归、ClickGUI、Route Editor、Powder、Commission、空缓存构建以及授权真实服务器测试。公开仓历史树仍有旧归档、DLL 和日志，发布检查尚未完成。
