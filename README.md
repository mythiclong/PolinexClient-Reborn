<div align="center">

# PolinexClient-Reborn

**Minecraft 26.1.2 · Fabric · Java 25**

[![简体中文](https://img.shields.io/badge/简体中文-当前页面-2463EB?style=for-the-badge)](README.md)
[![Switch to English](https://img.shields.io/badge/English-Switch_language-555B67?style=for-the-badge)](README_EN.md)

[从源码构建](#从源码构建) · [功能进度](#功能进度) · [参与还原](#参与还原) · [交接入口](.analysis/reports/RESUME.md)

</div>

OpenPolinex 是一个社区源码重建工程。我们希望开发者能读懂、修改和构建 Polinex，逐步把原来藏在混淆代码和 native 方法中的行为恢复成可维护的 Java 源码。目前优先处理寻路，再推进 Powder Macro、Glacite Commission Macro 和 ClickGUI。

> **2027-01-01 · 开发快照**<br>
> 两种求解器、路线规划、后处理、WALK 控制器、Etherwarp 控制器和运动模拟器均可从可读源码构建。新打包的 15 个运行库已通过独立 JVM 检查，包含此前缺失的 MiniMessage。**独立安装后进入游戏仍待验证。** 已通过的单人世界测试使用了开发环境，真实服务器尚未验收。

## 从源码构建

安装 JDK 25，确认 `JAVA_HOME` 指向该 JDK。在仓库根目录执行以下命令。请保留 `.analysis/evidence/restore/` 下的测试源码。

```powershell
cd polinex-src
.\gradlew.bat -I gradle/source.init.gradle build
```

macOS 或 Linux 使用 `./gradlew -I gradle/source.init.gradle build`。当前实测平台为 Windows。首次运行会联网获取 Gradle、Fabric 依赖和[锁定版本与 SHA-256 的运行库](polinex-src/gradle/runtime-libraries.tsv)。[公开提交 `5246341` 的联网构建](.analysis/evidence/restore/routes/movement-20261231.json)从全新 GitHub 克隆、空 Gradle 目录和空项目缓存开始，约 23 分钟完成。产物与同一提交的离线构建逐字节一致。[公开提交 `b4f58b0` 的依赖复测](.analysis/evidence/restore/routes/runtime-cold-20261231.json)在本地检出公开提交，使用已安装的 Gradle 9.7.1 和全空依赖缓存，约 10 分钟完成，产物也一致。此前重新下载 Wrapper 发行包超时。当前批次另用已有依赖在干净目录复测。

产物位于 `polinex-src/build/libs/polinex-1.0.0.jar`。保留命令中的 `-I` 参数。构建脚本处理超长内部类名、恢复枚举名，从 [MIT 源码](polinex-src/vendor/occlusionculling) 编译遮挡检测库，并排除旧版加载载荷。编译和源码映射仍使用仓库已有的 `libs/polinex-deps.jar` 解析 5 个类引用的旧加载器。发布包和运行库测试均排除此文件。构建会运行 65 组检查，无需原版 JAR。单独复查寻路和矿区宏的决策逻辑，可在 `polinex-src` 下运行 `.\gradlew.bat -I gradle/source.init.gradle routeRegression`。

### 修改寻路源码

| 可编辑源码 | 名称依据 | 构建选项 |
| --- | --- | --- |
| [主求解器 PackedPathfinder](polinex-src/readable/me/octo/client/utils/player/pathfinder/PackedPathfinder.java)、[落脚面积比较器](polinex-src/readable/me/octo/client/utils/player/pathfinder/SupportAreaComparator.java)、[WALK 控制器](polinex-src/readable/me/octo/client/WalkController.java)和[运动模拟器](polinex-src/readable/me/octo/client/utils/player/pathfinder/MovementSimulator.java) | [13 个类型、219 个方法、137 个字段和 50 个参数](polinex-src/mappings/packed.tsv) | `-PreadablePacked` |
| [网格求解器 GridPathfinder](polinex-src/readable/me/octo/client/utils/player/pathfinder/GridPathfinder.java) | [网格求解器名称对照表](polinex-src/mappings/grid.tsv) | `-PreadableGrid` |
| [路线规划与步型](polinex-src/readable/me/octo/client/utils/player/pathfinder/NativeRoutePlanner.java)、[落脚面积比较](polinex-src/readable/me/octo/client/utils/player/pathfinder/FootprintAreaComparator.java)、[路径后处理](polinex-src/readable/me/octo/client/utils/player/pathfinder/RoutePostProcessor.java)、[移动按键](polinex-src/readable/me/octo/client/utils/player/pathfinder/MovementKeys.java) | [6 个类型、31 个方法、13 个字段和 44 个参数](polinex-src/mappings/routes.tsv) | `-PreadableRoutes` |
| [传送控制器 EtherwarpController](polinex-src/readable/me/octo/client/EtherwarpController.java)、[物品交互队列](polinex-src/readable/me/octo/client/utils/player/PlayerInteractionQueue.java)、[瞄点选择](polinex-src/readable/me/octo/client/utils/player/EtherwarpTargeting.java)、[评分比较器](polinex-src/readable/me/octo/client/utils/player/EtherwarpAimComparator.java)和[落点显示](polinex-src/readable/me/octo/client/EtherwarpOverlay.java) | [11 个类型、70 个方法和 74 个字段](polinex-src/mappings/etherwarp.tsv) | `-PreadableEtherwarp` |
| [宝石宏 Gemstone Macro](polinex-src/readable/me/octo/client/GemstoneMacro.java) | [2 个类型、7 个方法和 12 个字段](polinex-src/mappings/mining.tsv) | `-PreadableMining` |

默认构建读取 `src/main/java`。编辑上表文件后，从 `polinex-src` 运行以下命令。按需保留对应的构建选项。命名依据是原包的字段、签名和调用行为，仍有部分符号沿用混淆名。

```powershell
.\gradlew.bat -I gradle/source.init.gradle -PreadablePacked -PreadableGrid -PreadableRoutes -PreadableEtherwarp -PreadableMining build
```

以路线组为例，`generateReadableRoutes` 从运行时源码生成可读副本，`bindReadableRoutes` 做反向转换。其他组将任务名末尾的 `Routes` 换成 `Packed`、`Grid` 或 `Etherwarp`。各任务写入 `build/generated/sources` 下的独立目录。合并前请比较差异。合并后运行 `.\gradlew.bat -I gradle/source.init.gradle verifyReadableSources`，检查双向转换和参数绑定。参数表按 JVM 局部变量槽编号，实例方法从 1 开始，`long` 和 `double` 各占两个槽。

[模拟器改参实验](.analysis/evidence/restore/routes/walk-names-20270101.json)在隔离副本里把基础起跳速度从 `0.42` 改为 `0.35`。只有 `MovementSimulator` 对应的类发生变化。跳跃提升等级参数为 2 时，首步垂直速度从 `0.62` 降到 `0.55`，5,064 个场景中有 937 个出现差异。撤回改动后，三种构建方式再次生成相同的发布包。

[移动按键改参实验](.analysis/evidence/restore/routes/route-names-20270101.json)在隔离副本中把单目标左移角度从 `90°` 改为 `60°`。只有 `MovementKeys` 对应的类发生变化，20,470 个原包对照中有 281 个结果或事件序列不同。恢复参数后，默认构建、只启用路线组和同时启用三组的 JAR 逐字节一致。

[主求解器改参实验](.analysis/evidence/restore/routes/packed-names-20261231.json)把隔离副本中的对角移动代价从 `1.4` 调到 `1.25`。只有主求解器类发生变化，840 个邻点展开用例和 242 个搜索对照用例出现差异，回归检查如期失败。恢复后，默认、单独替换任一求解器及同时替换两者的 JAR 逐字节相同。

我们在隔离副本中把 `smoothPath` 的拐角偏移从 `0.2` 改为 `0.35`。只有目标类变化，603 个用例中有 15 个路径结果改变，回归检查如期失败。恢复参数后，整个 JAR 的 SHA-256 回到原值。[查看构建、改参和还原记录](.analysis/evidence/restore/routes/grid-20261231.json)

## 功能进度

| 路径 | 已取得的证据 | 仍需验证 |
| --- | --- | --- |
| 网格求解器 | 修正节点转换、裁剪条件与拐角平滑。603 组原包对照一致，其中 384 组留出地图得到 297 条路径和 87 个不可达结果 | 对照替换了部分世界输入。真实地形、实体选点和缓存仍要单独测 |
| 矿工选路与 WALK 到达 | [原包对照](.analysis/evidence/restore/routes/walk-20261231.json)覆盖 792 个回调用例、11,966 个到达判断和 490 个区域配置用例。修正了错误节点类型、过期结果处理、线段投影和九个区域的默认边界 | 玩家和地形等部分输入由测试提供，矿工正常启用和异步调度仍需实测 |
| 前瞻、视角与地形 | [新增对照](.analysis/evidence/restore/routes/movement-20261231.json)覆盖 11,366 个前瞻场景、13,511 次行走检查及 2,213 个地形用例。修正了清理后重新瞄准、特殊节点继续执行和单层雪落脚点偏高的问题 | 本地世界已复测八种高度、最近落脚点和 WALK → JUMP。[三节点转向修复](.analysis/evidence/restore/routes/walk-target-20261231.json)通过 14,772 个隔离检查，含 7,420 次跟随器 tick。游戏内视角待验。 |
| 主寻路器 | [原版对照](.analysis/evidence/restore/routes/primary-search-20261231.json)覆盖 557 个搜索场景、768 个净空判定和 17,421 个邻点用例。修复了普通边跨越 1.5 格高差、地形代价错误、读取特殊连接和[单节点回溯](.analysis/evidence/restore/routes/primary-20261231.json)时报错的问题 | 已纠正旧测试对负坐标的处理。测试提供地形和实体目标，实机障碍路线与模块激活仍待验证 |
| 初始化与安装 | [客户端记录](.analysis/evidence/restore/routes/managed-20261231.json)覆盖三次启动、宏状态、缓存目录和 21 个路线辅助类。`managedInitRegression` 只加载测试类与构建出的 JAR，检查 4 条预设路线的坐标顺序 | 新包尚未在独立 Fabric 客户端中复测。9 个区域的缓存网址为空。原版单独调用也返回空字符串，完整下载流程待验。Discord 未连接时清理报错 |
| 发布包依赖 | [隔离测试](.analysis/evidence/restore/routes/runtime-libraries-20261231.json)从成品 JAR 提取 15 个运行库，校验类和资源，解析 92 种实际调用，验证富文本转换、JSON 服务、12 个带注解的命令类及离线构造 HTTP 客户端。可单独运行 `runtimeLibraryRegression` | 锁定的是通过兼容性检查的版本。尚未在游戏中验证图形初始化、命令执行和联网行为 |
| Ghost Macro 与 WALK | [单人世界直接请求](.analysis/evidence/r2069-walk-local-lifecycle/manifest.json)覆盖自然结束、移动中取消、方向键和跳跃键清理。[派发与选路](.analysis/evidence/r2071-ghost-route-dispatch/manifest.json)已有单独证据。[实体预取修复](.analysis/evidence/restore/routes/ghost-prefetch-20261231.json)通过 12,136 个隔离用例，覆盖从已停止状态装入路径和目标消失时回退 | 从正常模块开关到发出请求、移动、结束的全流程。WALK 使用另一套执行器 |
| Powder Macro | [区域选择对照](.analysis/evidence/restore/routes/powder-region-20261231.json)覆盖四个区域的 16 种组合、边界、默认参数和 1,154 次宏决策。修复了只选 Jungle 时在东侧直接采矿的问题 | 隔离测试记录了行程请求的目标与延迟。实际传送、后续寻路、采矿与收益待验 |
| Glacite Commission Macro | [状态分派对照](.analysis/evidence/restore/routes/glacite-dispatch-20261231.json)覆盖 49 个状态、31 个目的地索引及 17,745 个用例。修复四个分派分支，入口与矿脉两类寻路请求恢复 | 用例记录目标、视角、参数、黑名单和挖矿调用。正常领取任务、实地移动与交付待验 |
| WALK 可达性与路径列表 | [3,697 个隔离用例](.analysis/evidence/restore/routes/walk-search-20261231.json)覆盖 2,200 次搜索、528 次扩展、768 种净空输入和 201 条前驱链。修复代价类型、前驱缺失时的停止条件与提示开关 | 两条预设传送边均以代价 5 入队，访问上限和消息顺序已对照。实际传送与聊天显示待验 |
| 寻路消息 | 修正异步任务和纯文本消息调用了错误方法的问题，恢复追加文字的前缀与空值检查。[2,196 个对照用例](.analysis/evidence/restore/routes/route-messages-20261231.json)记录了 1,430 个排队任务和 272 次内存输出 | 已核对线程、回调顺序、提示开关和异常传播。实际文本转换与游戏内显示待验 |
| GhostPath 卡住重算 | 修正行动代价，只有 ETHERWARP 的目标节点加 6。两格 WALK 的代价由 8 恢复为 2，在上限 7 时能采用新路线。[7,780 个隔离用例](.analysis/evidence/restore/routes/ghost-replan-20261231.json)覆盖异步重算、停止、过期结果与计时器 | 使用受控地图和碰撞结果。实际地形卡住、重新规划及脱困待验 |
| Ghost Macro 选点 | 恢复两片矿区的带电苦力怕筛选、临时排除和距离与视角评分。主区 `(131,75,56)` 的合法目标不再被拒绝。[18,302 个隔离用例](.analysis/evidence/restore/routes/ghost-target-20261231.json)覆盖近距同分、预取排序、回退及异常 | 实体、视角和时钟由测试控制，尚未在游戏中验证追踪和攻击 |
| Dwarven Commission V2 | 备选点全部被占时等待 750 毫秒再重算。钛矿复评保留同分首项，修正使者识别及特殊实体的类型转换。[20,286 个隔离用例](.analysis/evidence/restore/routes/dwarven-dispatch-20261231.json)覆盖完整 tick 和三张状态表 | [14,827 个委托到 WALK 用例](.analysis/evidence/restore/routes/commission-route-20261231.json)校正首次拒绝返回值、重试和默认参数。受控求解器提供结果，2,220 次装入非空路线。实地移动、交互与交付待验 |
| Ghost Macro 近距追踪 | 恢复左移键的按下和释放。距离不超过 3.4 格时清除四向移动并松开疾跑键，超过 4.9 格才疾跑。[20,470 个原包对照用例](.analysis/evidence/restore/routes/ghost-strafe-20261231.json)覆盖同哈希键名、八向选键、旧路线停止及距离边界 | 控制了实体、视角和按键对象。正常启用、实地追踪和攻击仍待验 |
| WALK 视角更新 | 取消或切换目标时，当前帧继续使用已经读取的坐标或角度。修正 150 毫秒的时间比较。[7,681 个原包对照用例](.analysis/evidence/restore/routes/rotation-read-20261231.json)包括 2,650 次受控交错，旧版 710 个意外空值错误均已消失 | 测试指定了中断时机。实际调度频率、屏幕转向和玩家输入仍需实机验证 |
| Powder 采矿寻路 | 修复邻域评分提前返回、侧路重试和选中路线被误转型。[4,672 个评分用例](.analysis/evidence/restore/routes/powder-neighborhood-20261231.json)与[402 个完整方向搜索场景](.analysis/evidence/restore/routes/powder-direction-20261231.json)对照原包。实际执行队列、扩展、回溯和选路，返回 217 条路径，其中 131 次选择侧路 | 测试提供落脚点与地形缓存。实际区块识别、宏启动和玩家跟随仍待实机验证 |
| 委托选择 | 修复选中委托后把任务对象强转成数字导致的异常。单条任务直接选中，多条则比较各任务的最近矿点距离，同分保留首个。[9,316 个场景](.analysis/evidence/restore/routes/commission-pick-20261231.json)对照了选择、区域回调和委托菜单处理 | 测试提供解析后的任务和距离。实机菜单、前往矿区、开采及交付仍待验证 |
| 委托矿点 | 恢复从落脚点按 Y、X、Z 顺序收集附近可采目标的逻辑。原先即使正上方有磨制闪长岩，也会返回空列表。[1,725 个场景](.analysis/evidence/restore/routes/commission-ore-20261231.json)比对了方块读取顺序、重叠区域和采矿初始化 | 受控地形。实际采集进度、瞄准和交付待验 |
| 采集进度与精准瞄准 | 修复持续开采反复重置进度、粒子高度修正和射线检测参数错误。[10,880 个对照场景](.analysis/evidence/restore/routes/mining-feedback-20261231.json)覆盖两种进度计算和精准瞄准，旧版多出的 560 次空值异常已消失 | 测试控制工具属性、地形和射线命中结果。游戏内破坏方块、连续挖矿和真实粒子反馈待验 |
| 委托完成 | 修复收到完成消息后误读计时器的问题，恢复两次等待和状态复核。[4,246 个场景](.analysis/evidence/restore/routes/commission-completion-20261231.json)包含 15 个真实 JVM 工作线程场景。110 次由下一次游戏更新处理完成标志，其中 42 次选择返回 | 输入为测试消息。游戏中的任务交付、返回路线及下一条委托待验 |
| Ghost 近身避让 | 水平距离不超过 0.75 格或碰撞箱相交时触发避让。选择 Ignore 时保留当前路线，关闭调试也能重置 OneTap 的 30 秒计时器。[9,184 个对照场景](.analysis/evidence/restore/routes/ghost-movement-20261231.json)覆盖方向键、取消行走、清空预取队列和计时边界 | 输入和按键由测试控制，游戏内避让、持续追踪与取消待验 |
| Ghost OneTap 追踪 | 恢复目标位置预测、斜向选键和高度差修正。目标在左前方时可以同时按下前进和左移，近距离仰俯偏差也会影响是否后退。[8,311 个原包对照场景](.analysis/evidence/restore/routes/ghost-steering-20270101.json)包含跨帧追踪和切换目标 | 测试控制了实体、准星与时钟。游戏内持续追踪待验 |
| 公共宏停滞检测 | 恢复按阶段采样、界面暂停、超时回调和重复失败停机。十分钟内已重置两次时，第三次会发出停止请求。[983 个对照场景](.analysis/evidence/restore/routes/macro-stuck-20270101.json)覆盖全部 49 个阶段和时间边界 | 通过事件处理方法执行，时钟、进度和外部操作由测试控制。实际委托恢复待验 |
| Glacite 区域起点 | 玩家或任务缺失时提前返回。切换阶段时保留原任务的候选点，向当前任务写入结果。单点直接采用，多点按距离选取。[3,342 个对照场景](.analysis/evidence/restore/routes/glacite-area-20270101.json)包括 702 次向替换任务写入 | 通过受控任务与坐标验证，实际前往矿区待验 |
| Glacite 矿脉选择 | 恢复采矿器读取顺序与黑名单检查，按批次比较路线并写入任务目标。[4,599 个场景](.analysis/evidence/restore/routes/glacite-veins-20270101.json)与原包一致，含 2,350 次选中 | 区块、落脚点和求解结果受控。两版均有 525 次删除无效落脚点时下标越界，实机流程待验 |
| WALK 移动方向 | 修复丢弃目标偏差和避障右移条件反转。面朝正 Z 时，正 X 目标选左移，正后方远目标选后退。[5,194 个受控场景](.analysis/evidence/restore/routes/walk-direction-20270101.json)中，修复前 3,585 个最终按键状态不符，修复后全部匹配 | 执行按键派发、向量和距离计算。地形、碰撞预测和输入设备由测试控制，实机转向待验 |
| WALK 运动模拟 | 恢复逐轴碰撞、跨台阶与跳跃，使用 Minecraft 碰撞形状对照 [5,064 个场景](.analysis/evidence/restore/routes/walk-physics-20270101.json)，13,122 个状态样本全部一致 | 原有 66 处差异只涉及备用参数分支与非有限数。世界与玩家属性受控，实机运动待验 |
| WALK 连续预测 | 恢复反向按键重复读取、玩家快照短路、首次碰撞与空采样重试。[8,714 个场景](.analysis/evidence/restore/routes/walk-forecast-20270101.json)中，返回值或最终运动状态的差异从 1,180 降到零 | 已调用实际模拟器。按键变化、地形和玩家属性由测试控制，实机待验 |
| WALK 窄道与采样 | 恢复路段选择、两侧空间判断和可达采样点筛选。[5,689 个场景](.analysis/evidence/restore/routes/walk-segments-20270101.json)均匹配，含 39,880 次碰撞查询 | 修复前的 11 处差异均为备用分支异常。使用受控玩家与地形，实机待验 |
| WALK 按键与跳跃 | 串联移动派发、方向评分、横向偏移与逐步碰撞预测。[6,636 个受控场景](.analysis/evidence/restore/routes/walk-dispatch-20270101.json)中，51 处调用或结果差异降至零，其中 9 处影响最终按键 | 修复集中在备用分支的侧移判断与跳跃默认参数。真实键盘及游戏内路径待验 |
| WALK 路线绘制 | 恢复绘制入口的状态读取和备用分支，整理曲线插值与六面裁剪。[4,097 个场景](.analysis/evidence/restore/routes/walk-overlay-20270101.json)中比对了 89,656 次顶点颜色写入及异常清理 | 24 个备用场景的结果或调用发生变化。普通分支顶点已一致，游戏内画面未验 |
| WALK 传送前移动 | 只用首个 ETHERWARP 之前的连续步行节点选方向。恢复单点按键、最近八次方向判断和历史读取顺序。[68,802 个受控用例](.analysis/evidence/restore/routes/walk-approach-20270101.json)与原包一致 | 修复了传送后路线让角色在传送前误向左移的情况。未实测游戏内传送 |
| WALK 直达缓存与跳点 | 修复复用缓存时延后重算的问题。障碍出现后，距上次模拟恰好 100 毫秒时仍复用，101 毫秒时重算。[4,711 次对照](.analysis/evidence/restore/routes/walk-progress-20270101.json)一致 | 旧版有 330 项返回值差异，其中常规分支 311 项。未测游戏内连续行走 |
| 主求解器步型与平滑 | 还原步行、跳跃和传送分类，直行检测使用原有模拟器接收者。覆盖障碍、区块边界和四层支撑扫描。[2,082 个场景](.analysis/evidence/restore/routes/packed-smoothing-20270101.json)一致 | 修复 28 个 NaN 高差输入的步型偏差。未见有限高差的步型错误。真实地形能否产生 NaN 未证实 |
| ETHERWARP 连接 | 整理分段步行采样、候选逆序和同格命中判定。[849 个场景](.analysis/evidence/restore/routes/packed-links-20270101.json)中有 201 个延后出现视野的成功连接 | 整理前后结果均一致。限制为首个采样或反转候选顺序的负控分别改变 253 和 42 个结果。实际射线与传送待验 |
| WALK 接收路线 | 恢复首次求解、过期请求重试、路线接收和游标推进。核对 66 个字段并恢复 14 个 `final` | [3,422 项对照](.analysis/evidence/restore/routes/walk-handoff-20270101.json)一致。修复的 585 处结果差异均来自备用分支。任务队列顺序执行，实际线程交错待验 |
| WALK 移动进度 | 修正备用分支混用移动计时器的问题。整理水平投影、越过节点的判断和路线接入点选择 | [7,524 项对照](.analysis/evidence/restore/routes/walk-stall-20270101.json)一致。原先有 202 处备用分支差异，另有 1 处影响下一帧。普通分支单独运行未见差异 |
| WALK 遇阻重算 | 恢复连续受阻、动态重算、代价比较和新路线发布的可读源码。核对两个时机下的 16 次双线程交错 | [3,421 项对照](.analysis/evidence/restore/routes/walk-repath-20270101.json)整理前后均一致。原包在代次检查后仍可能发布过期结果，保留此行为。实际调度待验 |
| WALK 视线与瞄准 | 恢复射线容差判断与前视选点的可读调用，接入 Minecraft 的方块遍历和碰撞形状求交 | [3,786 项对照](.analysis/evidence/restore/routes/walk-sight-20270101.json)整理前后均一致。墙出现后复用两帧，第 3 帧重新选点。改变命中边界或缓存时长分别影响 9 和 336 个结果 |
| WALK 到达节点 | 恢复起步段和后续段的不同判定，保留越点后的三次独立速度读取 | [5,279 项对照](.analysis/evidence/restore/routes/walk-endpoint-20270101.json)整理前后均一致，含 21,701 步运动模拟。复用上次速度的负控改变 1,104 条轨迹，其中两项判断改变 |
| WALK 实体转向 | 核对狭窄通道、可见目标的七格边界以及遮挡时的转向队列清理 | [1,856 项对照](.analysis/evidence/restore/routes/walk-focus-20270101.json)整理前后均一致。排除恰好七格的目标会改变 40 条轨迹，反转清理条件会改变 436 条 |
| WALK 请求与逐帧执行 | 恢复两条请求入口的可读流程，确认特殊节点沿用请求时从物品说明中查到的快捷栏槽位 | [3,350 项对照](.analysis/evidence/restore/routes/walk-warp-slot-20270101.json)一致。原包只扫描 0 至 7 号槽。4,452 次受控 tick 中记录 4,316 次动作调用，尚未实机传送 |
| 主寻路器地形代价 | 修复备用分支读到错误类型时误写缓存，保留水平对角每格 1.4 的双精度运算 | [9,587 项对照](.analysis/evidence/restore/routes/packed-penalty-20270101.json)中，旧版 48 项异常输入偏差已消除。改变对角权重或落差边界分别影响 2,760 和 163 条轨迹 |
| 区块读取与地形分类 | 还原负坐标、空区块和方块分类。原主表缺键返回 −1，回退表缺键返回 0 | [5,322 项对照](.analysis/evidence/restore/routes/packed-chunks-20270101.json)一致，覆盖 25 种 Minecraft 方块状态、900 次主表命中及 1,979 次回退。使用受控区块 |
| 换区与缓存 | 恢复换区回调、校验、文件映射、损坏清理和链接转换。修复 43 次多读和一次打开失败后多余的关闭调用 | [274 项对照](.analysis/evidence/restore/routes/packed-cache-20270101.json)一致，使用 106 个临时文件和受控调度。实机切区仍待验 |
| 寻路入口与统计 | 还原玩家起点、显式起点的默认参数和统计消息。备用分支原包传 2 或 4，Java 传 1，按非零判定一致 | [2,954 项对照](.analysis/evidence/restore/routes/packed-entry-20270101.json)中 232 次返回路径，核对 1,398 行消息。未观察到旧差异影响普通路线 |
| 落脚点与净空 | 还原纵向搜索、附近候选排序、实体脚下四角面积和梯子回退。单列向下 20 格，脚下探测含偏移 0 至 256 | [4,997 项对照](.analysis/evidence/restore/routes/packed-support-20270101.json)一致。使用受控地形和包围盒，备用模式的循环由测试限次 |
| 搜索队列与节点评分 | 还原二叉堆、位置索引和评分写入顺序。子节点同分先选左侧，更新行进代价才重算总分 | [26,197 次操作](.analysis/evidence/restore/routes/packed-heap-20270101.json)一致，逐步核对 1,750 个队列。覆盖重复键、浮点边界和中断后的状态 |
| WALK 传送步骤 | 恢复 Etherwarp 入口、默认选槽、瞄点保留、到达和超时重置，按原包把四个计时器引用改为只读 | [8,192 次调用](.analysis/evidence/restore/routes/etherwarp-tick-20270101.json)与原包一致。公开包能按原名反射访问 9 个字段和重置方法。物品使用与移动由测试替身记录 |
| Etherwarp 瞄准和物品使用 | 恢复精确与邻近命中、侧移、失败重试和物品使用队列。修复待处理标志的重复读取 | [12,288 个场景](.analysis/evidence/restore/routes/etherwarp-action-20270101.json)一致。1,024 次受控交错中，旧版会提前一次事件处理请求。1,858 个物品使用包只交给内存监听器 |
| Etherwarp 瞄点选择 | 恢复六面网格、粗细两次搜索、命中评分和同分排序。补齐空网格检查，恢复回退时先验空再转型的顺序 | [7,646 个对照](.analysis/evidence/restore/routes/etherwarp-target-20270101.json)一致。旧版有 382 处执行过程差异，选点结果相同。世界射线由测试提供 |
| Etherwarp 世界射线 | 连接瞄点搜索、角度取整、逐格射线和两格净空检查。修正命中对象的默认复制分支与未命中取值路径 | [6,909 个对照](.analysis/evidence/restore/routes/etherwarp-world-20270101.json)一致。测试使用 Minecraft 的方块状态和受控区块，尚未实机传送 |
| Etherwarp Overlay | 修复使用物品时把整数标签转为布尔值的异常。恢复渲染命中向客户端任务传递落点，以及按执行时玩家状态更新位置和速度的顺序 | [5,568 个对照](.analysis/evidence/restore/routes/etherwarp-overlay-20270101.json)一致，旧包的 1,886 次类型转换异常消失。996 个任务仅在受控环境中执行，未连服 |
| Gemstone Macro 路线 | 恢复下一传送点不可见时的回退、采矿器启动与等待、完成后推进，以及降温优先级 | [17,592 个对照](.analysis/evidence/restore/routes/gemstone-route-20270101.json)一致。无 WARP 的单点路线在两版中均触及夹具的读取上限，未验证正常入口能否生成该路线 |
| 路线与配置 | 恢复路线列表读写、伴生对象初始化、资源标识符和[错误 JSON 保留](.analysis/evidence/r2073-route-file-preservation/manifest.json)。原包与重建的列表引用和修改行为通过独立 JVM 对照 | Route Editor 正常导入、编辑、保存、重开，以及 ClickGUI 各页的显示和输入 |
| 渲染依赖 | 从 6 个上游 Java 文件重建遮挡检测库。3,840 次查询的结果、方块读取、清理和缓存行为与参考库一致 | 游戏内可见性和最终画面 |
| 其他模块 | [历史测试索引](.analysis/evidence/restore/history-batch.json)保留设置、命令、事件、矿区和馆藏等场景的构建与测试边界 | 其他 Commission 变体、加载屏、航点以及其他用户入口仍有缺口。真实服务器登录、交互、断开和重连尚未验收 |

内部全树回归通过 **722 项**。这些检查依赖另行保存的原始样本和测试环境。仓库自带的五个 Gradle 回归任务可独立运行。各阶段的结果只适用于对应源码与测试条件。

## 参与还原

- [寻路调用表](.analysis/evidence/restore/pathfinder-entries.tsv)列出其他包调用寻路包的实际指令、调用双方和 JVM 描述符。优先检查默认参数桥、节点读取与状态清理。调用次数变化需要结合分支判断。
- [native 对照表](.analysis/evidence/restore/native-status.tsv)按签名区分已有 Java 方法体、仍为 native 和缺少同签名实现。340 个不同的原 native 签名中，281 个有 Java 方法体，31 个仍是 native，28 个没有同签名声明。后者包含 26 个旧注册入口。此前移除其中 23 个，另有 14 个仅用于注册的静态初始化块随之消失，计入 60 个缺少同签名的原 Java 方法。方法体存在并不能证明功能等价。
- [字节码索引器](polinex-src/tools/RecoveryIndex.java)和[调用链工具](polinex-src/tools/recovery.py)可用于本地核对。请使用有权分析的参考样本，按完整类名、方法名与 JVM 描述符检查分支、接收者、默认参数、异常和状态变化。提交可复核的输入、预期与实际结果、源码哈希和构建命令。
- 原始样本、原生业务载荷、游戏日志、账号和访问凭据请留在本地。上游组件沿用各自许可。本工程未为原始 Polinex 或其二进制授予许可。

## 致谢

感谢鲨鱼神（QQ 1127367472）破解 Polinex，感谢猪圈中转站提供支持。有需要的朋友可以通过[我的邀请链接注册](https://api.pigcode.org/register?invite=N9SM4PWP)。

项目先后使用了 DeepSeek V4 Flash、DeepSeek V4.1 Flash、DeepSeek V4 Pro、Kimi K3、Kimi K3.1 Pro、Opus 5.5、Opus 4.8、GPT-6 Luna、GPT-6 Sol、GPT-6.1 Sol 和 GPT-6.1 Terra。仅 DeepSeek V4.1 Flash 的累计消耗就超过 **300 亿 tokens**。个人精力和预算有限，欢迎接手一条你熟悉的功能路径，带着可复核的结果继续推进。
