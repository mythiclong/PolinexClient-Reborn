# OpenPolinex 当前交接

## 当前唯一切片 · Pathfinder 的 Ghost Macro 启动

集成分支为 `codex/handoff-progress-2026-11-15`。[R2054–R2055 记录](../evidence/r2055-ghost-recovery-gate/manifest.json) 产生于 `d1fdf6c` 加工作树。入库提交由该文件的 Git 历史定位。R2031–R2034 的本地候选源码及预存的 `polinex-src/build.gradle` 参与了实测，未随本批提交。内容摘要见记录中的 `tested_r2055`。所有工作和缓存留在集成目录，恢复归档仅限本地。

- 纠正 [R2052](../evidence/r2052-ghost-macro-start-travel/manifest.json) 至 [R2053](../evidence/r2053-forge-position-packet/manifest.json) 的启用结论。反射调用已注册模块的 `E()V` 后开关为 true，但四次日志均记录 `Ghost Macro.onEnable threw`。首次失败位于宏基类 `aM` 调用宏状态工具 `a(Ljava/lang/String;)V`，抛出 `UnsatisfiedLinkError`。全限定名见 R2055 的 `regression.excerpts`。
- 本次恢复 `be()V` 的就绪条件、区域映射数组类型、状态写入、事件和大厅恢复计时逻辑。R2054 服务器接受 7 次传送。R2055 在 Hub → The Park → Unknown 的观察期内无传送，仍有 1 次启用错误。全树 javac 和离线 Gradle 退出码为 0，世界已保存。未验证实际到达分支或从大厅恢复成功。
- 位置包基本类型修复仍有效。到达指定坐标时地区为 Dwarven Camp。旧夹具读的是 `bO()`，WALK 用的是另一个执行器，不能用旧样本断言没有步行。[R2046](../evidence/r2046-pathfinder-target-simulation/manifest.json) 只证明直接请求下的近距停止及前进键释放。原版调试命令未自动注册，不强行添加。

## 下一步

1. 从 [R2022 宏状态更新](../evidence/r2022-macro-json/manifest.json) 继续，依据原版方法、原生体和隔离探针对照恢复报错的状态方法。复测同一单人场景，要求启用异常消失，核对缺少路线时的原版行为。
2. 用真实编辑器路线和正常入口检查 WALK 的实际执行器、请求、自然完成、持键时取消及松键。分别记录直接夹具、用户路径和原版实机对照。

## 仍开放

ClickGUI 页面与设置保存重载、Route editor 导入、Powder 和 Commission、原生逻辑与构建依赖、空缓存构建和授权真实服务器全流程仍待验收。公开仓历史树含原始归档、DLL 和日志，尚未通过发布检查。
