# OpenPolinex 当前交接

- 集成：`codex/handoff-progress-2026-11-15`。R2024 证据产生基线 `1f1212b`；入库提交从 Git 查询。仅在 集成工作区 内工作，不使用外部工作树或临时目录。保留预存未提交改动，特别是 `polinex-src/build.gradle`。
- 事实源：本地原 jar 与 JNIC PE；原 jar SHA-256 `d85398cfd774781e888a3f36cfbfa87a4cf04235f8459bb6a00437a5d3c48a26`。最新实测 PXDyn 360；业务 native 声明未变。文本计数不是功能完成度。

## 当前唯一切片：Pathfinder 真实缓存消费者

- [R2024](../evidence/r2024-startup-f-entry/manifest.json)：按原 `onInitialize()V` 最后一步接入 `this.f()`，保留其余混合启动正文。全树 javac 和离线 Gradle 通过。正常 Fabric 入口创建 Pathfinder 缓存目录、启动宏 daemon 并进入隔离单人世界。改前对照未创建缓存目录或调度线程，仍可进世界；两版都有相同的世界渲染空引用、退出 `PXDyn` 强转异常，未生成配置。
- [R2017](../evidence/r2017-cache-resolver/manifest.json) 用文件／HTTP 替身测过缓存解析分支；R2024 正常客户端的 9 个地区均因空 URL 报 `MalformedURLException`，没有有效缓存。严禁添加成功 fallback。[R2023](../evidence/r2023-startup-registration/manifest.json) 单独证明 ItemParser 的真实总线注册分支；[R2018](../evidence/r2018-macro-scheduler/manifest.json) 单独证明调度语义。原调度任务为 return-only；原 `Function1` 构造后丢弃，不补注册。
- 下一步：从 Pathfinder 用户请求入口定位原版消费者，对照完整 JVM 描述符、调用目标和接收者，再以来源已知的有效离线缓存夹具验收读取、请求、执行和停止；把远程缓存数据和授权服务器验收分开。

## 仍开放的验收

- 同场景零异常进世界及干净退出、配置保存和重载未通过；世界渲染 `PXEvMid` 空引用与退出 `ConcurrentHashMap$ValuesView → PXDyn` 的位置见 R2024。不要在复测时压掉这些错误。
- ClickGUI 设置闭环、Pathfinder 请求→执行→停止、Powder/Commission、空缓存构建、授权真实服务器登录/交互/断开/重连均未验收；R2024 没有关闭新增用户功能。
