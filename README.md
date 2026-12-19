# Polinex Source Restoration

这是 Minecraft 26.1.2 Fabric 模组的托管源码重建工程。目标是恢复原有功能，让开发者能够自行构建、修改和运行。当前阶段集中恢复 Pathfinder、Powder Macro、Glacite Commission Macro 及其必需依赖。项目仍在进行中；源码库存、编译成功和静态匹配都不等于功能已经完整或行为等价。

<p align="center">
  <a href="README.md"><img src="https://img.shields.io/badge/语言-简体中文-lightgrey?style=for-the-badge" alt="简体中文"></a>
  <a href="README_EN.md"><img src="https://img.shields.io/badge/Language-English-blue?style=for-the-badge" alt="切换至英文"></a>
</p>


## 启动链恢复（R2007–R2009）

按原版 JNIC 方法体恢复了 `Polinex.a()V`（命令初始化）和 `Polinex.f()V` 的调用顺序。两者均未接入 `onInitialize()`：命令后台任务仍是 native。`f()` 的第一个工具入口已恢复为向执行器提交任务；第二个工具入口仍是 native。全树 javac 与 Gradle 构建通过；本批未实机验证，不代表启动功能等价。见 [R2007](.analysis/evidence/r2007-command-bootstrap/manifest.json) 、[R2008](.analysis/evidence/r2008-startup-f/manifest.json) 和 [R2009](.analysis/evidence/r2009-startup-submit/manifest.json)。

R2010 恢复了第一段 Pathfinder 缓存初始化回调的循环、异常记录与退出分支。全树构建和隔离回调探针通过；枚举字段顺序与序号已核对。R2011 恢复了九项缓存标签，但底层 `Enum.name()` 和 `a(String)` 仍与原版不同。实际文件解析、缓存读写和客户端入口尚未验证。见 [R2010](.analysis/evidence/r2010-cache-init-callback/manifest.json) 和 [R2011](.analysis/evidence/r2011-cache-enum-labels/manifest.json)。

R2012 静态解码了 Pathfinder 缓存文件解析器的首个门控：零值调用 `File.exists()`，存在时进入读取枚举 `b()` 标签的分支；非零值先调用 `a(File)`，再将结果和原枚举参数传给 `b(enum,String)`。仅静态证据，未替换 native，未实测文件副作用或客户端。 [R2012](.analysis/evidence/r2012-cache-resolver-dispatch/manifest.json)

R2013 按参考包的 native 实现恢复了三个 Pathfinder 缓存助手：分配新的空字符串、将结果转给 HTTP 助手、原样返回异常对象。全树 javac 和 Gradle 构建通过；两个叶子方法经原生体差分探针验证，HTTP 转发仅用隔离夹具测试。未发出网络请求，未接入启动，实际缓存读写仍待验证。 [R2013](.analysis/evidence/r2013-cache-helpers/manifest.json)

R2014 恢复了 Pathfinder 缓存类初始化：15 项字符串池、延迟数组、路径后缀和默认 Gson。原版原生初始化与重建理辑在两种目录夹具下一致；全树 javac 与 Gradle 通过。未启动 Minecraft，未进行缓存文件读写。 [R2014](.analysis/evidence/r2014-cache-clinit/manifest.json)

R2015 恢复 Pathfinder 缓存字符串的延迟解码和缓存复用。静态核对全部 256 项分派；隔离原版对照通过 2,063 次冷解码、4,126 次热查询和三种无效输入。全树 javac 与 Gradle 本机构建通过。尚未接入启动，也未验收缓存文件生命周期、游戏内寻路或服务器。见 [R2015](.analysis/evidence/r2015-cache-decoder/manifest.json)。

R2016 恢复 Pathfinder 缓存文件的 SHA-256 计算。原版门控为零时检查普通文件并返回完整摘要；非零时只检查存在性，且最多格式化摘要的第一个字节。30 组隔离用例核对了文件访问顺序、返回、异常和诊断输出；全树 javac 与本地离线 Gradle 通过。尚未接入启动，也未验收游戏内寻路或服务器。见 [R2016](.analysis/evidence/r2016-cache-hash/manifest.json)。

R2017 恢复 Pathfinder 缓存文件解析器：保留原版两个门控分支的路径、JSON/Base64 写入和异常行为。86 组文件/响应夹具及 9 组解析、写入和关闭故障注入结果与原版一致；全树 javac 与本地离线 Gradle 通过。测试未发出真实 HTTP 请求、未启动客户端，寻路启动接入、游戏内路径执行和服务器验收仍未完成。见 [R2017](.analysis/evidence/r2017-cache-resolver/manifest.json)。

R2018 恢复 `Polinex.f()` 的第二个静态启动调用：创建单线程 daemon 执行器，立即执行首轮任务，之后每 5 分钟执行一次；原版周期任务本身不做操作。隔离测试中，两次启动的线程、任务周期和执行器替换行为与原版一致；全树 javac 与本地离线 Gradle 通过。尚未接入 `f()`，这不代表宏、游戏内寻路或服务器功能已验收。见 [R2018](.analysis/evidence/r2018-macro-scheduler/manifest.json)。

R2019 恢复宏状态类的初始化：按原版解出 46 个驻留字符串、分配 46 个惰性缓存槽，并按原顺序填入 15 项宏名映射。隔离冷启动和再次初始化均与原版一致，包括对象身份、状态重置，以及不改写现有执行器和超时值。全树 javac 与本地离线 Gradle 通过。未启动客户端或请求真实网络；宏、寻路与服务器仍未验收。见 [R2019](.analysis/evidence/r2019-macro-initializer/manifest.json)。

R2020 将宏状态的 JNI 字符串解码器重建为 Java。静态核对覆盖全部 256 个掩码分支；隔离原版对照通过 2,094 次冷缓存解码和 4,188 次热缓存调用；全树 javac 与本地离线 Gradle 通过。启动链仍未接入，未验证游戏内寻路或服务器。见 [R2020](.analysis/evidence/r2020-macro-decoder/manifest.json)。

R2021 修复宏状态字符串到枚举的分派。隔离原版对照通过 48 个用例，覆盖状态枚举、土耳其语大小写、哈希碰撞及守卫分支；全树 javac 与本地离线 Gradle 通过。JSON 状态更新和游戏内功能仍未验收。见 [R2021](.analysis/evidence/r2021-macro-status-parser/manifest.json)。

R2022 将宏状态 JSON 入口、状态更新和通知格式迁移到 Java。隔离原版对照匹配合法／无效输入、顺序部分写入、状态迁移矩阵、回调顺序和异常传播；全树 javac 与本地离线 Gradle 通过。启动链仍未接入，游戏内宏和寻路未验收。见 [R2022](.analysis/evidence/r2022-macro-json/manifest.json)。

**Pathfinder WALK 异步计算 · [R2056](.analysis/evidence/r2056-walk-worker/manifest.json)**

恢复 WALK 执行器的任务启动、过期请求处理、路线发布和预计算推进。原版与重建的 worker 字节码在共用测试替身上通过 8 个用例。游戏内 WALK 与真实服务器待验收。

**WALK 路线渲染 · [R2057](.analysis/evidence/r2057-walk-render/manifest.json)**

恢复节点方框、相邻节点连线及绘制状态清理。原版与重建的渲染事件方法在同一组替身上通过 8 个场景，绘制参数和调用顺序一致。游戏内画面待验证。

**WALK 移动执行 · [R2062](.analysis/evidence/r2062-walk-tick/manifest.json)**

已恢复移动 tick、重算计时、节点推进、方向键评分、跳跃和朝向前瞻。全树 javac、离线 Gradle 与既有路线计算和渲染回归通过。[R2068–R2069](.analysis/evidence/r2069-walk-local-lifecycle/manifest.json) 在单人夹具中确认了两节点 WALK 的实际移动、自然结束和移动中主动取消。停止后方向键与跳跃键抬起，冲刺键保留原清理方法的行为。Ghost Macro 正常入口与真实服务器仍待验证。

[R2070–R2071](.analysis/evidence/r2071-ghost-route-dispatch/manifest.json) 按原版恢复 Ghost Macro 路线派发，并明确 Ghost Editor 的路线选择顺序。全树 javac 和离线 Gradle 通过。正常启用仍待实机验证。

[R2073](.analysis/evidence/r2073-route-file-preservation/manifest.json) 恢复路线文件存在性检查。单人夹具确认有效 WALK JSON 保留类型和支撑块坐标，损坏 JSON 返回空路线且保留原文。ClickGUI 导入仍待验证。

**Pathfinder 当前进度 · [R2054–R2055](.analysis/evidence/r2055-ghost-recovery-gate/manifest.json)**

Ghost Macro 仍在初始化时失败。复查 [R2052](.analysis/evidence/r2052-ghost-macro-start-travel/manifest.json) 和 [R2053](.analysis/evidence/r2053-forge-position-packet/manifest.json) 日志发现，开关变为启用时，`onEnable` 已因宏状态方法缺失抛出 `UnsatisfiedLinkError`。此前观察到的 `/warp forge` 不能证明模块正常启动。位置包修复仍有效，客户端到达了指定坐标，地区显示为 Dwarven Camp。

本次修正了状态写入、大厅恢复重试和到达判断。单人测试中，修复前服务器接受了 7 次传送，修复后在观察期内为 0 次。两次运行时长不同。全树编译、离线 Gradle 构建和世界保存通过。旧测试观察了另一个执行器，尚需用真实 WALK 路线验证模块请求、移动和取消。

**R2046：** 按原版恢复近距完成使用的移动模拟判断。单人直接请求中，已确认执行器自行进入近距完成分支、清空路线并释放此前按住的前进键；角色未踏入目标方块。正常模块入口、原版实机及真实服务器仍未验收。见 [R2046 证据](.analysis/evidence/r2046-pathfinder-target-simulation/manifest.json)。

**R2044：** 按原版恢复转向事件对计时器返回值的判断。单人测试恢复转向及移动；路线与按键在第 20 tick 自行清空，早于第 100 tick 的夹具停止，但未进入目标方块，停止原因仍待核对。见 [R2044 证据](.analysis/evidence/r2044-pathfinder-rotation-timer/manifest.json)。

**R2042：** 恢复寻路执行器的类型化移动调用和可空实体目标处理。单人夹具观察到实际位移；显式停止后路线清空、方向和跳跃按键均未按下。100 tick 内未到达目标，尚未验证模块入口、自动完成或真实服务器。见 [R2042 证据](.analysis/evidence/r2042-pathfinder-executor-movement-bridge/manifest.json)。

**R2041：** 按原版修复路径后处理中支撑块的字节判断。相同单人夹具在五格平坦石面返回两个节点，起终点均匹配；全树编译和离线 Gradle 通过。尚未验证模块入口、移动和取消。见 [R2041 证据](.analysis/evidence/r2041-pathfinder-postprocess-support-byte/manifest.json)。

**R2040：** 修复系统聊天事件发布；单人服务器发出三条测试消息，客户端只发布一条匹配事件，未再出现事件类型转换错误。寻路以真实支撑方块为目标后进入路径后处理，但仍在 `Byte → Boolean` 转换处失败。见 [R2040 证据](.analysis/evidence/r2040-pathfinder-support-target-and-chat-event/manifest.json)。

**R2039：** 按原 jar 恢复 Pathfinder 搜索的邻居展开回调，移除已复现的空回调崩溃。全树编译和离线 Gradle 构建通过。修复后同一单人夹具请求不再抛出异常，但仍返回空值，未验证可达路线。夹具还暴露了既有的系统聊天事件类型转换错误。正常模块入口、移动和取消未验收。见 [R2039 证据](.analysis/evidence/r2039-pathfinder-expansion-callback/manifest.json)。

**R2038：** 单人世界中，测试地形与地区缓存已就绪，但 Fabric 客户端命令树没有注册 `/pathfind`。原 jar 的调试命令也没有自动发现所需的注解，因此没有强行注册它。本轮没有发出寻路请求，未验证计算、移动或停止。见 [R2038 证据](.analysis/evidence/r2038-pathfind-entry/manifest.json)。

**R2037：** 恢复退出时文件监听器的取消与关闭。隔离原版对照通过正常退出、非空门控、单个 WatchKey 失败和关闭失败报告；全树编译、离线 Gradle 及单人世界正常退出也通过，未再出现监听器类型转换异常。非空配置保存/重载、完整路线和真实服务器仍未验收。见 [R2037](.analysis/evidence/r2037-watcher-shutdown/manifest.json)。

**R2036：** 恢复计分板文字宽度的字体接收者和默认参数，并修复 HUD 把文本段列表当数组的问题。全树编译、离线 Gradle 通过；单人实际渲染路径连续通过两组双行和一组单行布局断言，目标异常未再出现。未做原版画面对照；退出和完整路线仍待验证。见 [R2036](.analysis/evidence/r2036-sidebar-width-draw/manifest.json)。

**R2035：** 恢复包历史写入和读取的过期清理，修复空谓词与极端时间戳下的溢出。隔离原版对照通过；全树编译、离线 Gradle 和单人世界中的入站位置包留存通过。计分板绘制、退出清理和完整路线仍未验收。见 [R2035](.analysis/evidence/r2035-packet-history/manifest.json)。

**R2034（本地候选）：** 修复计分板余额解析把文本行误转成列表的问题。全树编译和离线 Gradle 通过；单人服务器夹具验证余额 `1234 → 1334`，移除匹配行后仍保留 `1334`，地区缓存回归通过。本次只同步证据；计分板绘制、包历史、退出和正常路线执行仍未验收。见 [R2034](.analysis/evidence/r2034-sidebar-balance/manifest.json)。

**R2032–R2033（本地候选）：** 修复 Pathfinder 缓存类初始化错误，并恢复移动 tick 的原版计数、按键优先级、方向采样和计时调用。原版与重建字节码在 3,227 个抽象用例中产生相同调用与字段写入；这不是实机路线对照。全树编译、离线 Gradle 及同一单人地区缓存夹具通过，目标初始化异常和 `Integer→Boolean` 未再复现。其他回调和退出异常仍在；本次同步证据而非候选源码。见 [R2032](.analysis/evidence/r2032-player-cache-init/manifest.json) 和 [R2033](.analysis/evidence/r2033-player-movement-tick/manifest.json)。

**R2031（本地候选，源码尚未合入）：** 恢复原版启动注册顺序并纠正玩家工具静态初始化的错误重载。全树编译及离线 Gradle 通过。单人夹具走正常包处理与客户端 tick，验证 Hub → The Park 两次缓存切换与移除计分板后的地区回退；注册列表有 13 个编辑器，加载了 170 个模块。重新接通监听器后出现类型转换、类初始化等运行异常，故只同步证据，不合入候选源码。路线执行、停止清理及真实服务器未验收。见 [R2031](.analysis/evidence/r2031-startup-registration/manifest.json)。

**R2030：** 按原版恢复连接收发钩子的事件派发；此前误调用了注销监听器的方法。完整方法字节码对照一致；单人夹具在总线上观察到两次入站地区包和一次出站挥手包。Tab 与地区监听器未注册，地区缓存仍未加载；恢复派发后还暴露了另一监听器的空谓词异常。见 [R2030](.analysis/evidence/r2030-packet-dispatch/manifest.json)。

**R2029：** 恢复 Pathfinder 地区注册表初始状态、空计分板判定和玩家列表包的条目类型。全树 javac、离线 Gradle 通过；164 组包、36 组判定及 112 项初始字符串与原版隔离对照一致。单人测试服发出了 Hub / The Park 更新，但客户端未观察到地区切换或载入缓存，计分板渲染异常仍在。寻路执行和真实服务器未验收。见 [R2029](.analysis/evidence/r2029-region-input/manifest.json)。

**R2028：** 恢复 Pathfinder 上游的地区检测 tick（原重建路径为空）及 31 个地区标签。原版对照的 23,040 组 tick 和 31 个标签全部匹配；全树 javac、离线 Gradle 和无探针单人进世界通过。真实地区切换、缓存加载和路线执行仍未验收；已知退出强转异常仍存在。见 [R2028](.analysis/evidence/r2028-region-tick/manifest.json)。

**R2027：** 用真实本地文件执行原版和构建产物中提取的旧版寻路缓存读取器；13 组隔离用例全部一致，包括有效键值写入、两种门控、坏文件删除与异常恢复。未改生产源码；真实地区切换、缓存下载和路线执行仍未验收。见 [R2027](.analysis/evidence/r2027-legacy-cache/manifest.json)。

**R2026：** 恢复 Pathfinder 缓存刷新事件的地区门控、就绪标志和任务提交顺序。原版与最终产物的 2,016 个隔离用例全部一致；全树 javac 和离线 Gradle 通过。单人启动可进世界，退出时已知 `PXDyn` 强转异常仍会复现。有效缓存文件的消费与路径执行还未验收。见 [R2026](.analysis/evidence/r2026-pathfinder-cache-event/manifest.json)。

**R2025：** 修复玩家射线入口误调用空壳重载、以及未命中结果的伴生对象未写入静态字段。原版隔离对照验证了共享未命中对象；全树 javac 与离线 Gradle 通过。单人世界复测约 28 秒，未再出现此前的射线渲染异常，窗口正常关闭，世界存档写入；仍未验证配置保存、有效寻路缓存、路径执行或服务器。见 [R2025](.analysis/evidence/r2025-raycast-entry/manifest.json)。

**R2024：** 将 `Polinex.f()` 接到 Fabric 正常启动入口，保持它是 `onInitialize()` 最后一步。全树 javac 与本地离线 Gradle 通过；隔离客户端创建 Pathfinder 缓存目录、启动宏 daemon，并进入单人世界。9 个地区均遇到空 URL，未加载有效缓存。改前与改后都复现渲染和退出异常，不能判定运行或配置验收通过。未验证真实服务器。见 [R2024](.analysis/evidence/r2024-startup-f-entry/manifest.json)。

R2023 对齐启动时 ItemParser 的事件注册分支。隔离原版对照使用真实事件总线，验证首次注册两个监听器、重复调用不重复注册、关闭守卫时回写原值，以及注册抛异常后的重试。全树 javac 与本地离线 Gradle 通过。完整客户端启动链仍待接入验收。见 [R2023](.analysis/evidence/r2023-startup-registration/manifest.json)。

## R2006：实体射线名称

恢复原版实体名称读取并移除两处 `PXDyn`。全树 javac 和 Gradle 构建通过，实机射线未验收。 [R2006](.analysis/evidence/r2006-raycast-name/manifest.json)

## 当前进度（2026-11-23 UTC）

R2001 恢复了 Pathfinder v2 缓存生成器的文件枚举、chunk 读取、合并与聚合写出路径，并按完整原版 descriptor 修正非空 chunk 合并循环。Temurin JDK 25 强制全树编译和两个离线探针均 exit 0：原版/当前编译类对 9-chunk 零值与稀疏夹具结果一致；稀疏合并记录 SHA-256 为 `9280978275a7f4584556dee1d876c55ca411312c6bfc47abbaceada7a738f514`。生成器夹具读入 18 个文件，零值维度按原版行为不产出聚合文件；稀疏维度产出 5 个状态、27 字节记录并捕获一次 `Generated` 消息。离线隔离时用仅用于测试的 shim 替代需要 Minecraft 单例初始化的坐标索引宿主，并捕获聊天日志；这不等于客户端、有效世界或真实 cache consumer 验收。Pathfinder 正常请求/路线执行、缓存加载与失效生命周期、Powder Macro 和 Commission Macro 仍未闭环。见 [R2001 机器记录](.analysis/evidence/mining/r2001-pathfinder-v2-cache-generation/manifest.json)、[静态复核](.analysis/evidence/mining/r2001-pathfinder-v2-cache-generation/static-review.txt)、[实际构建与探针输出](.analysis/evidence/mining/r2001-pathfinder-v2-cache-generation/run-r2001-combined.log)。


R1999 对 Pathfinder 磁盘缓存文件校验 helper `polinex$validPathfinderCache(File):boolean` 做原版归档类与当前编译类的隔离差分。15 个具名边界/损坏样本、4,096 个固定种子随机字节文件、目录和 null 输入共 8,226 条断言全部一致；Temurin JDK 25 `compileJava --rerun-tasks` exit 0。此切片没有生产源码改动，只关闭被测 helper 的有界文件输入行为；没有运行真实 cache loader 生命周期、Minecraft 客户端/有效世界或服务器，不代表 Pathfinder 功能等价。证据：[静态复核](.analysis/evidence/mining/r1999-pathfinder-cache-file-validator/static-review.txt)、[机器记录](.analysis/evidence/mining/r1999-pathfinder-cache-file-validator/manifest.json)、[运行输出](.analysis/evidence/mining/r1999-pathfinder-cache-file-validator/run-randomized-v2.log)、[构建摘要](.analysis/evidence/mining/r1999-pathfinder-cache-file-validator/build-summary.txt)。

R1998 修复 Pathfinder chunk-capture worker 的中断异常语义。按完整原版 descriptor 对照，原版 worker 调用 `Thread.sleep(J)V`，没有异常表处理或 `RuntimeException` 包装；重建源码之前把 Java 必须捕获的 `InterruptedException` 包成了新的 `RuntimeException`。现改为泛型异常转发，编译字节码从 catch 分支把同一个异常对象直接 `athrow`。原版/当前字节码契约验证通过，Temurin JDK 25 强制全树 Gradle build exit 0（4 个任务执行，测试 `NO-SOURCE`）。没有运行客户端、世界或中断时序探针；这不等于 chunk worker、缓存生命周期或 Pathfinder 的运行时验收。证据：[静态复核](.analysis/evidence/mining/r1998-pathfinder-worker-interrupt-propagation/static-review.txt)、[字节码契约验证](.analysis/evidence/mining/r1998-pathfinder-worker-interrupt-propagation/contract-verification.json)、[构建摘要](.analysis/evidence/mining/r1998-pathfinder-worker-interrupt-propagation/build-summary.txt)、[机器记录](.analysis/evidence/mining/r1998-pathfinder-worker-interrupt-propagation/manifest.json)、[双仓同步记录](.analysis/reports/SYNC-20261120-PATHFINDER-R1998.json)。

R1997 扩展 Pathfinder 的 `NativePathFinder` 纯 Java 助手差分测试：分别隔离加载原版归档类与当前构建类，705 条断言/轨迹覆盖坐标打包、全部 byte 状态归一化、chunk/cache 边界、高度缓存清除、72 个确定性随机 3D 障碍图的寻路与可达性，以及 Etherwarp 射线。两侧轨迹 SHA-256 完全一致；运行器 `javac` 与 Java 进程退出码均为 0。此切片没有修改生产源码，也没有重新构建全树；不覆盖 Minecraft 世界碰撞、正常请求/执行入口、磁盘缓存事件或宏行为，不代表 Pathfinder 功能闭环。证据见 [R1997 运行输出](.analysis/evidence/mining/r1997-native-pathfinder-extended-golden/run.stdout.txt)、[运行器源码](.analysis/evidence/mining/r1997-native-pathfinder-extended-golden/NativePathfinderExtendedGolden.java)和[机器记录](.analysis/evidence/mining/r1997-native-pathfinder-extended-golden/manifest.json)；双仓核验见 [R1997 同步记录](.analysis/reports/SYNC-20261120-PATHFINDER-R1997.json)。

R1996 沿 Pathfinder 路线完成/停止链修复两处由完整原版字节码确认的偏差：`g(List):boolean` 改为仅在全局 gate 存在时比较活动路线游标与 `List.size()`，不再用另一条 look-ahead 缓存游标判定完成；`d(boolean):void` 现在始终重置原版第四个停止计时器，而前三个仍只在 gate 存在且参数为 true 时重置。核对了 `h(List)` 的“游标递增→完成判断→停止”、`v()` 到 `d(false)`/路线清理/输入清理的顺序。六个完整 descriptor 的原版/编译指令数分别为 19/13、47/38、76/70、25/25、7/7、5/5；52 条离线源码契约/建模断言通过，Temurin JDK 25 全树构建 exit 0。此批仅有静态、离线和构建证据；没有启动客户端或有效世界，真实寻路、停止/取消、磁盘缓存读写失效、Powder Macro 与 Commission Macro 正常入口仍开放，不宣称运行时等价或 Pathfinder 闭环。详见 [R1996 静态复核](.analysis/evidence/mining/r1996-pathfinder-route-completion-and-stop-reset/static-review.txt)、[离线断言](.analysis/evidence/mining/r1996-pathfinder-route-completion-and-stop-reset/offline-assertions.json)、[构建摘要](.analysis/evidence/mining/r1996-pathfinder-route-completion-and-stop-reset/build-summary.txt)和[机器记录](.analysis/evidence/mining/r1996-pathfinder-route-completion-and-stop-reset/manifest.json)；本批双仓同步核验见 [R1996 同步记录](.analysis/reports/SYNC-20261120-PATHFINDER-R1996.json)。

R1995 复核 Pathfinder 候选评分 `b(BlockPos):BlockPos`，依据完整原版 descriptor 恢复四项契约：全局 gate 为空时先返回；非空目标优先转换为候选评分起点，转换失败或目标为空时才回退玩家位置；范围按独立的 `distance < min || distance > max` 拒绝条件处理（边界包含、NaN 行为与原版一致）；碰撞默认桥 mask=368 的 double 参数根据原版 `c()I` 状态在 0.0/1.0 间选择，不再假设默认分支总会生效。完整原版/编译方法分别为 443/278 条指令，默认桥完整 descriptor 已复核；21 条静态及离线断言通过，Temurin JDK 25 全树构建 exit 0。没有启动客户端或运行有效世界：正常 Pathfinder 路线、碰撞执行、停止/取消/缓存生命周期，以及 Powder Macro 与 Glacite Commission Macro 入口仍未验收；本切片不宣称运行时等价或功能闭环。详见 [R1995 静态复核](.analysis/evidence/mining/r1995-pathfinder-route-start-scoring/static-review.txt)、[离线断言](.analysis/evidence/mining/r1995-pathfinder-route-start-scoring/offline-assertions.json)、[构建摘要](.analysis/evidence/mining/r1995-pathfinder-route-start-scoring/build-summary.txt)和[机器记录](.analysis/evidence/mining/r1995-pathfinder-route-start-scoring/manifest.json)，双仓提交核验见[同步记录](.analysis/reports/SYNC-20261120-PATHFINDER-R1995.json)。

R1994 恢复 Pathfinder 预计算路线入口 `a(Object, List, Vec3, boolean, boolean):boolean` 的原版契约：在任何控制器状态写入前检查 `prefetchedPath` 非空；仅当捕获的全局 gate 非空时读取玩家位置、解析目标类型及执行对应的目标/路线验证；保留 gate 为空时原版不寻常的 `Entity`→`BlockPos` cast 分支、`Vec3.ZERO` 回退和不同返回路径。完整 descriptor 对照中，28 个有序字段引用、排除 11 个 identity throwable relay 后的 17 个业务调用及 3 个行为字符串按序一致；原版两处 monitor cleanup 在编译版保留。Temurin JDK 25 全树 Gradle 构建 exit 0，4 个 actionable tasks；测试为 `NO-SOURCE`，有 18 条既有 `Unsafe` 警告及既有 deprecation/unchecked 提示。静态调用者 `bG()` 的 bridge 实参生产路径已核对，但这不代表运行时调用。未启动客户端、未使用有效世界/玩家、未走预计算路线或停止/缓存生命周期，也未测试兼容服务器；不宣称运行时等价或 Pathfinder 闭环。详见 [R1994 静态复核](.analysis/evidence/mining/r1994-pathfinder-prefetched-route-contract/static-review.txt)、[构建摘要](.analysis/evidence/mining/r1994-pathfinder-prefetched-route-contract/build-summary.txt)、[机器记录](.analysis/evidence/mining/r1994-pathfinder-prefetched-route-contract/manifest.json)及[双仓同步记录](.analysis/reports/SYNC-20261120-PATHFINDER-R1994.json)。

R1993 恢复 Pathfinder controller owner 的路线入口 `a(Object, Vec3, boolean, boolean):boolean` 两个遗漏的原版 gate 分支：返回的 `global.l()` gate 非空时才读取 `Minecraft.player`/玩家位置，也只有该 gate 非空时才校验目标并写入 target/start 字段；gate 为空则按原版使用带 Kotlin `ZERO` 空值检查的 `Vec3.ZERO` 回退，并继续后续状态流程。原版完整 descriptor 为 184 条指令、编译后 145 条；22 个有序字段引用及排除 11 个 identity 异常转发后的 14 个业务调用顺序一致。原版 13 个异常表项（11 个 identity relay、2 个监视器清理），编译后保留相同的 2 个监视器清理项。真实调用者字节码确认 3 个 synthetic bridge invoke 点。Temurin JDK 25 全树 Gradle build exit 0（4 个 actionable tasks，测试 `NO-SOURCE`，18 条既有 `Unsafe` 警告）。这是静态对照与构建证据：未运行客户端、有效世界/实体、正常寻路路线、停止/缓存生命周期或兼容服务器，不宣称运行时等价或 Pathfinder 闭环。详见 [R1993 静态复核](.analysis/evidence/mining/r1993-pathfinder-route-entry-gate/static-review.txt)、[构建摘要](.analysis/evidence/mining/r1993-pathfinder-route-entry-gate/build-summary.txt)、[机器记录](.analysis/evidence/mining/r1993-pathfinder-route-entry-gate/manifest.json)。R1993 源码与证据已发布至私有 `openpolinex` 进度分支（`28be418`）和公开 `PolinexClient-Reborn/main`（`e0d1207`）；本次更新的当前进度、中英文 README 与交接信息作为后续文档提交同步至两仓，校验记录见[双仓同步记录](.analysis/reports/SYNC-20261120-PATHFINDER-R1993.json)。
R1992 完成 Glacite Commission Macro 库存目标扫描 `b(event):Integer` 的一处源码恢复：按原版先读取 Powder Macro 控制门，再访问事件背包；恢复两处 `Collection.isEmpty()` 快路径、`Iterable.iterator()` receiver、两个 Kotlin 空值检查和 singleton/getter 的求值顺序，按槽位 9–16 查找大小写敏感的 `COMPLETED` 描述并返回槽位索引。原版 179 条指令、12 个 identity 异常 handler 与最终编译方法做完整 descriptor 对照；排除只原样重抛的 handler、将 Kotlin `contains$default` mask=2 归一为显式 `ignoreCase=false` 后，26 个有序方法/字段事件一致。控制 helper 隔离 golden 7/7 通过；Temurin JDK 25 全树构建 exit 0（18 条既有 `Unsafe` 警告，测试 `NO-SOURCE`）。这是静态和 helper 级证据，不是有效库存、Commission 正常流程或完整宏验收；未运行客户端/服务器，不宣称功能等价。详见 [R1992 静态复核](.analysis/evidence/mining/r1992-commission-inventory-scan-gate/static-review.txt)、[构建摘要](.analysis/evidence/mining/r1992-commission-inventory-scan-gate/build-summary.txt)、[机器记录](.analysis/evidence/mining/r1992-commission-inventory-scan-gate/manifest.json)和[双仓同步记录](.analysis/reports/SYNC-20261120-COMMISSION-R1992.json)。 R1992 源码、证据及中英文 README 已快进同步至私有 `openpolinex` 进度分支（`220f2c0`）和公开 `PolinexClient-Reborn/main`（`946bdd5`）；远端 refs 与 9 个共享文件 blob 已核验。

R1991 沿 Pathfinder 路线生命周期修复两个有原版字节码依据的控制流缺口：`h(List):boolean` 递增路线索引后仅在完成谓词为 true 时停止，避免有效节点被提前终止或完成时访问越界；`g():void` 先检查共享 gate 与待处理路线列表，再读取目标和清理 volatile 状态，保留异步结果尚未完整发布时的原版状态。最终编译方法的字段读写顺序与原版一致，支撑的停止/清理方法也完成完整 descriptor 复核。Temurin JDK 25 全树构建 exit 0（主机内存不足的前三次尝试未产生源码诊断，降低并行度后通过；18 条既有 `Unsafe` 警告，测试 `NO-SOURCE`）。目前只有静态复核与构建证据；未运行客户端、有效世界、正常路线、停止/取消或磁盘缓存，不宣称运行时等价或 Pathfinder 闭环。详见 [R1991 静态复核](.analysis/evidence/mining/r1991-pathfinder-route-lifecycle/static-review.txt)、[构建摘要](.analysis/evidence/mining/r1991-pathfinder-route-lifecycle/build-summary.txt)、[机器记录](.analysis/evidence/mining/r1991-pathfinder-route-lifecycle/manifest.json)和[双仓同步记录](.analysis/reports/SYNC-20261120-PATHFINDER-R1991.json)。

R1990 按完整原版 descriptor 恢复 Pathfinder 外层事件处理器 `a(event):void` 遗漏的 gate/null 分支、volatile 读取次序及三个 Kotlin 空值契约；同时把可变实体 ID 与目标方块位置各读取一次。原版 768 条指令、77 个 identity 异常表项与最终编译方法完成对照：91 个有序调用目标、50 个有序字段引用和归一化后的 39 个行为常量一致；30 处差异仅是同一 `private final` 调用的 Kotlin/Javac opcode lowering。Temurin JDK 25 全树 `build --rerun-tasks` exit 0（18 条既有 `Unsafe` 警告，测试 `NO-SOURCE`）。仅静态复核与构建通过；没有运行客户端、有效世界、正常寻路事件或服务器，不宣称运行时等价/Pathfinder 闭环。详见 [R1990 静态复核](.analysis/evidence/mining/r1990-pathfinder-event-handler/static-review.txt)、[构建摘要](.analysis/evidence/mining/r1990-pathfinder-event-handler/build-summary.txt)、[机器记录](.analysis/evidence/mining/r1990-pathfinder-event-handler/manifest.json)和[双仓同步记录](.analysis/reports/SYNC-20261120-PATHFINDER-R1990.json)。

R1989 按原版完整 descriptor 修复 Pathfinder 使用的玩家路径/输入辅助方法 `a(Vec3, Vec3, boolean, double):void`：设置 100 现在直接走 `a(Number):boolean` 并保留 gate-null 的全局状态分支；方向开关条件恢复为 primitive boolean，不再把 Boolean/Integer 强转 Byte。原版与编译产物的 36 个有序调用目标一致；两处分支副作用已逐路径核对。Java 编译器将原版一次汇合写入改为 null 分支独立写入，行为路径一致但线性字段访问数为 19/20，已在证据中注明。Temurin JDK 25 全树构建 exit 0（18 条既有 `Unsafe` 警告，测试 `NO-SOURCE`）。仅静态复核与构建通过；未运行客户端、有效世界、正常寻路、停止/缓存生命周期或兼容服务器，不宣称 Pathfinder 功能闭环或运行时等价。详见 [R1989 静态复核](.analysis/evidence/mining/r1989-pathfinder-player-input-helper/static-review.txt)、[构建摘要](.analysis/evidence/mining/r1989-pathfinder-player-input-helper/build-summary.txt)和[机器记录](.analysis/evidence/mining/r1989-pathfinder-player-input-helper/manifest.json)。

R1979 完成 Pathfinder 碰撞位移路线包装器 `a(ArrayList<Vec3>, Vec3, Vec3):ArrayList<Vec3>` 的完整原版 descriptor 审计（offset 0–173、4 个异常表项），将迭代器与输出集合的真实调用 receiver 对齐到原版 `Iterable.iterator()` / `Collection.add()`，保留 gate、空列表、碰撞偏移为空时返回原列表及成功时新建列表的顺序。最终编译 owner 的 9 个 invoke 目标和 13 个规范化引用与原版一致；唯一已记录差异是 Java 编译器对同一 `private final g(...)` 调用使用 `invokevirtual` 而非 Kotlin 的 `invokespecial`。Temurin JDK 25 全树 `build --rerun-tasks` exit 0。未做有效世界、正常游戏路径或兼容服务器验收，不宣称运行时等价。详见 [R1979 证据](.analysis/evidence/mining/r1979-pathfinder-collision-route-wrapper/manifest.json)。

R1980 完成 Pathfinder 二段 AABB 碰撞谓词 `b(Vec3):boolean` 的完整原版 descriptor 审计（offset 0–293、5 个异常表项），修复遗漏的 gate-null 早退，使其在读取 player/level 前返回 false。原版与最终编译产物的 14 个非异常 helper 调用、16 个字段引用、9 个行为数值常量和 2 个 Kotlin 空值检查消息按序一致；Java 因 `LocalPlayer` 静态子类型省略了两处冗余 `Entity` checkcast。Temurin JDK 25 全树 `build --rerun-tasks --no-daemon` exit 0（18 条既有警告，测试任务为 `NO-SOURCE`）。未做有效世界、正常玩家路径或兼容服务器验收；不宣称运行时等价。详见 [R1980 证据](.analysis/evidence/mining/r1980-pathfinder-collision-gate/manifest.json)。

R1981 完成 Pathfinder 障碍/前进可行性谓词 `o():boolean` 的完整 descriptor 审计（offset 0–507、25 个异常表项），恢复 gate-null 时先于 player 读取返回 false、空 Collection 的 `isEmpty()` 快路径，以及实际 `Iterable.iterator()` 调用接收者。原版与最终编译产物 17 个非异常 helper 调用和 6 个字段引用按序一致；7 个私有 helper 仅有 Kotlin/Javac invoke opcode lowering 差异，原版冗余 Iterable checkcast 被安全省略。Temurin JDK 25 全树 `build --rerun-tasks --no-daemon` exit 0（18 条既有警告，测试 `NO-SOURCE`）。无有效玩家/世界、正常路线或兼容服务器验收，不宣称运行时等价。详见 [R1981 证据](.analysis/evidence/mining/r1981-pathfinder-obstacle-check/manifest.json)。

R1982 完成 Pathfinder 前进输入谓词 `p():boolean` 的完整原版 descriptor/控制流复核（原版 offset 0–143、73 条指令、7 个异常表项）。修复原源码把 `forward` 输入取反、导致 gate 非空时分支相反的问题；gate-null 分支仍按原版先读取输入、再绕过该早退。最终编译方法 65 条指令，调用目标、接收者、字段读取顺序、行为常量、分支和异常传播均已核对；`d(List)` 唯一正常调用点也完成静态核对。Temurin JDK 25 全树 `build --rerun-tasks --no-daemon` exit 0（18 条既有警告，测试任务为 `NO-SOURCE`）。未做有效玩家/世界、正常游戏路径或兼容服务器验收，不宣称运行时等价。详见 [R1982 证据](.analysis/evidence/mining/r1982-pathfinder-forward-predicate/manifest.json)。

R1983 完成 Pathfinder 双输入谓词 `n():boolean` 的完整 descriptor 复核（原版 offset 0–103、55 条指令、5 个异常表项）。恢复原源码遗漏的 gate 读取及 gate-null 分支；gate 非空时沿用“两输入同时为零则 false，否则调用 helper”，gate 为空时原版则是“两输入同时非零才 false”。唯一直接调用点 `d(List)` 会先在 gate-null 时返回，因此本切片没有证明常规游戏路径出现差异。最终编译产物的有序调用、receiver、字段读取、分支和异常传播与原版核对通过。Temurin JDK 25 全树 `build --rerun-tasks --no-daemon` exit 0（18 条既有警告，测试 `NO-SOURCE`）。没有客户端、有效世界、正常用户路径或兼容服务器验收，不宣称运行时等价。详见 [R1983 证据](.analysis/evidence/mining/r1983-pathfinder-dual-input-predicate/manifest.json)。

R1984 对照 Pathfinder `h():double` 的完整原版 descriptor 与输入调用链，修复 gate-null 分支选错按键的问题：原版以 `backward` 状态决定返回 0 或 -1，旧源码误用 `forward`。`i():double` 及直接 caller 一并静态复核；原版部分分支会重复读取按键，托管源码仍按一次快照计算，因此只确认稳定输入状态下的返回分支，不声称逐次 getter 调用完全相同。Temurin JDK 25 全树构建 exit 0（18 条警告，测试 `NO-SOURCE`）。未做客户端、有效世界、正常用户路径或兼容服务器验收；普通路径是否出现 gate-null 差异仍未证明。详见 [R1984 证据](.analysis/evidence/mining/r1984-pathfinder-forward-input-gate-null/manifest.json)。

R1985 完成 Pathfinder 方向轴与步进 helper 的 gate 分支静态恢复：修正 `a([Z)D`、`b([Z)D`、`a(ID)Z`、`a(DDID)Integer`；并恢复有符号 `newY - oldY > 0.05` 判断及 gate-null 时不返回步进索引的路径。完整核对了候选方向、直接 caller 与默认参数桥。Temurin JDK 25 全树构建 exit 0（18 条警告，测试 `NO-SOURCE`）。未做直接运行探针、客户端、有效世界/正常寻路或兼容服务器验收，不宣称运行时等价。详见 [R1985 证据](.analysis/evidence/mining/r1985-pathfinder-axis-and-step-gates/manifest.json)和[双仓同步记录](.analysis/reports/SYNC-20261119-PATHFINDER-R1985.json)。

R1986 对照完整原版 descriptor 恢复 Pathfinder bounded-step helper `a(DDZI)Integer` 的调用契约：将 `param5 && index != 1` 改为原版的 `param5 && index == 1`，并改回调用原版默认参数桥，保留 singleton 读取顺序、显式 `true`、mask 32 与 `0.0` 默认值。Temurin JDK 25 全树构建 exit 0（18 条警告，测试 `NO-SOURCE`）。源码、证据和双语 README 已同步到两个仓库并核对所列共享文件 blobs；两个仓库的完整 Git tree 不同。尚未运行客户端、有效玩家/世界、正常寻路或兼容服务器；不宣称运行时等价。详见 [R1986 静态复核](.analysis/evidence/mining/r1986-pathfinder-step-default-bridge/static-review.txt)、[构建摘要](.analysis/evidence/mining/r1986-pathfinder-step-default-bridge/build-summary.txt)、[机器记录](.analysis/evidence/mining/r1986-pathfinder-step-default-bridge/manifest.json)和[双仓同步记录](.analysis/reports/SYNC-20261119-PATHFINDER-R1986.json)。

R1987 按完整原版 descriptor 恢复 Pathfinder trajectory-check helper `a(Vec3,Vec3,Vec3,IZDZZD):boolean` 的状态构造、包含上限的步进循环、guard/`k()`/碰撞与垂直阈值分支；并修复真实路线键调用者 `a(List,int)` 调用到返回 null 的泛型 Object 占位重载，恢复 typed default bridge 和 mask 508。Temurin JDK 25 全树构建 exit 0（18 条既有警告，测试 `NO-SOURCE`）。源码、证据和双语 README 已阶段性同步到两个仓库，所列共享文件 blobs 与远端 refs 已核验。没有离线有效世界探针、客户端、正常寻路入口或停止/缓存生命周期验收，不宣称 Pathfinder 闭环或运行时等价。详见 [R1987 静态复核](.analysis/evidence/mining/r1987-pathfinder-trajectory-helper/static-review.txt)、[构建摘要](.analysis/evidence/mining/r1987-pathfinder-trajectory-helper/build-summary.txt)、[机器记录](.analysis/evidence/mining/r1987-pathfinder-trajectory-helper/manifest.json)和[双仓同步记录](.analysis/reports/SYNC-20261120-PATHFINDER-R1987.json)。

R1988 对照完整原版 descriptor 修复 Glacite Commission Macro 的 `aC()V` 与 `bs()V`：恢复 Kotlin enum switch-map 分派及 `Number.intValue()` 数据流，保留 `d()I` 控制值为 109 时的原版早退/状态清理顺序，并核对目标扫描分支、字段写入和异常 identity pass-through。Temurin JDK 25 全树构建 exit 0（18 条既有 `Unsafe` 警告，测试 `NO-SOURCE`）。异常表布局仍与 Kotlin 原始字节码不同，但所有 `NoSuchElementException` handler 均只原样重抛；未做客户端、有效世界、Commission 正常用户路径或兼容服务器验收，不宣称宏功能等价。详见 [R1988 静态复核](.analysis/evidence/mining/r1988-glacite-commission-tick-scan/static-review.txt)、[构建摘要](.analysis/evidence/mining/r1988-glacite-commission-tick-scan/build-summary.txt)和[机器记录](.analysis/evidence/mining/r1988-glacite-commission-tick-scan/manifest.json)。

- **A* 主搜索与候选节点**：R1947 按完整原版字节码恢复候选节点 gate、遍历及空值契约；R1948 修正节点分配顺序和 `Function2` 回调编译形式。
- **路线与碰撞 helper**：R1955 修复路线转换器两处 `0.5625`/NaN 分支，并恢复 `g(BlockPos)` 的 gate、调用顺序及 fallback；Temurin 25 全树 Gradle `build` 通过。
- **R1956 碰撞 gate 静态复核**：确认原版 `$llII…` 与当前 `$PXEvMid` 是同一状态持有者的源码重命名；getter、setter、初始化及 `a(BlockPos, ClientLevel): boolean` 的分支语义未发现确认差异。有效世界碰撞仍未验收。
- **R1957–R1961 `NativePathFinder` 差分**：原版与当前编译产物在隔离 classloader 中通过 `normalizeState(B)B` 的 256 个输入、`processChunk` 的 2,049 个长度、`loadCache` 的 2,049 个长度、`updateChunk` 的 34,324 组边界组合，以及 `updateHeights` 的 384 组边界/短整型样本。各测试检查真实缓存副作用；完整范围与限制见每份 manifest。
- **R1962 `isWalkable` / `findPath`**：完整 descriptor 静态对照未发现确认偏差；隔离 classloader 对 3×3 网格的 512 种障碍掩码、移动类型、12 个节点上限和 8 个浮点参数完成 98,304 组差分。保存的结果日志为 PASS，但未保留精确启动命令和进程退出码；详情及限制见 manifest。
- **R1963 路线 API gate 字节码校正**：完整操作数栈显示原版保留 `arraylength` 跨越 gate 分支；当 `gate=0 && route.length>0` 或 `gate!=0 && route.length=0` 时返回 null，其余组合才调用 converter。早先“非零 gate 的空路线会进入 converter”的说明已撤回；当前源码和编译字节码匹配原版。`b(Entity): BlockPos` 的独立静态复核未发现其他确认差异。
- **R1964 正常路线事件消费者**：修复 x/y/z 和 `option` 配置值先强转 `String[]`、后做 `instanceof` 的异常路径；现在对 `Object` 先做原版 `Integer`/`String` 类型检查，再转换。七种模式的 Pathfinder 调用目标、八处状态写入顺序保持不变。该结论为静态字节码核对，未在游戏事件中复现。
- **R1965 Pathfinder `/pathfind` 命令入口**：原版配置方法的完整字节码在 offset 127 捕获当前 provider，并把 `Function1` 绑定到已有的 `a(Self, RouteContext): Unit` 路线处理 helper。当前源码此前传入 null；原版 builder 会在 executor 和 subcommand 都缺失时抛 `IllegalArgumentException`。现已恢复可调用闭包。最终 Java 编译产物通过 synthetic adapter 调用同一 helper；没有宣称 bootstrap 字节码形状与 Kotlin 原版完全相同。详情见 [R1965 静态复核与构建证据](.analysis/evidence/mining/r1965-pathfind-command-executor/manifest.json)。
- **本批次边界**：修复 1 个 Pathfinder 命令 provider 源文件；Temurin 25 全树 `build --rerun-tasks` 成功。第一次构建因继承的 `JAVA_HOME` 指向 Java 17，在 Gradle 配置阶段失败、未编译源码；显式选择 Temurin 25 后成功。未启动 Minecraft、未从正常入口分发命令、未进入有效世界或兼容服务器。
- **R1966 Pathfinder tick 执行器**：恢复 1 个 `a(PathNode, List): void` 方法。完整原版 CFG 显示筛选节点后，满足条件时调用 `a(List,false)`；若 sentinel 非空则跳过目标朝向输入；除 player-null 早退外始终查询 option 150，再按 sentinel 决定 sneak。最终源码全树 build `--rerun-tasks` 通过。两次中间构建曾通过，但完整分支复核后发现并修正了求值顺序/门控分支，故它们不作为最终验证。未做直接探针、正常玩家路径、有效世界或兼容服务器测试。详见 [R1966 证据](.analysis/evidence/mining/r1966-pathfinder-executor-reconstruction/manifest.json)。
- **R1967 Pathfinder 历史输入判定 `q(): boolean`**：按完整原版 `()Z` CFG 恢复最近八条记录的分类与计数；正/负分类各至少两次，且只在已有非零分类后遇到方向变化时累加变化数，三项阈值均满足才返回 true。保留了 gate-null 的索引/早退分支、列表取值空值检查及 `a()`/`d()` getter 调用目标。首次原版差分暴露“首个非零值不算方向变化”的误读，已据原始 CFG 修正；最终隔离 classloader 对全部 **65,536** 组八条布尔记录、gate-null/非空的 0–9 条边界比较均 PASS。Temurin 25 全树 build `--rerun-tasks` 通过。此探针不使用 Minecraft 世界；正常玩家路径、有效世界和服务器仍未验收。详见 [R1967 证据](.analysis/evidence/mining/r1967-pathfinder-history-predicate/manifest.json)。
- **R1968 Pathfinder 实体路线处理**：按原版完整 descriptor/CFG 恢复 `a(Entity, List, Vec3): void` 的碰撞/卡滞计数、配置阈值与计时门控、精确路线请求 overload `(false, true)`、成功后的计时器/计数器副作用及可选 GhostPath 提示。完整 Temurin 25 `build --rerun-tasks` 成功；该方法依赖实际玩家与世界碰撞，未做无效空对象探针，也未进行客户端/正常玩家路径/服务器验收。`d(List)` 的三个 invoke 点已在原版字节码中全部映射，详见 [R1968 静态复核与构建证据](.analysis/evidence/mining/r1968-pathfinder-entity-route/manifest.json)。
- **R1969 Pathfinder `d(List): void`**：从完整原版 descriptor/CFG（偏移 0–410、19 个异常表项）恢复 gate/player 早退、`b(list,false)` 空结果处理、option 700 与 `e/n/p/o/a(ID)` 判定、距离阈值、friction flag 及最终 `jump` 键写入；确认异常 helper 为 identity，没有吞异常。全树 Temurin 25 构建最终以 exit code 0 通过（18 条现有 Unsafe/deprecation/unchecked warnings）。两次 C2 native-memory 失败及一次未记录退出码的成功输出均如实保留，最终成功构建使用受限 JVM 编译/GC 参数。未做直接探针、游戏内正常路径或兼容服务器验收。详见 [R1969 静态复核与构建证据](.analysis/evidence/mining/r1969-pathfinder-d-list/manifest.json)。
- **R1970 Pathfinder `b(List, boolean)`**：复核完整原版 descriptor/CFG（偏移 0–347、14 个异常表项），发现原源码在循环条件中每轮重新获取列表末索引，而原版在循环前缓存一次；现已按原版调用时序恢复固定的 inclusive 上界。核对 guard/player/空列表分支、起始索引 clamp、位置及距离 helper、累计距离/垂直阈值、布尔模式、枚举身份比较、返回和异常传播；identity 异常 helper 未吞异常。Temurin JDK 25 全树 `build --rerun-tasks` exit code 0，18 条既有 Unsafe/deprecation/unchecked warnings。没有直接探针、游戏内玩家/世界路径或兼容服务器验收。详见 [R1970 静态复核与构建证据](.analysis/evidence/mining/r1970-pathfinder-route-boundary/manifest.json)。
- **R1971 Pathfinder `b(List): ArrayList`**：完整复核原版 descriptor/CFG（偏移 0–1230、51 个异常表项），发现并修复 gate array 被忽略导致的分支差异：原版 gate 为 null 时不读取 `Minecraft.player`，fallback 迭代最多消费并强转首个列表元素，但不访问节点坐标、不添加点，最后以 mode 1 调用 smoother；非空 gate 且 player-null 则映射全部节点位置。非空 gate/player 路径的路线缓存、move-key、Pair、几何调用和转向状态副作用按原版顺序保留。JDK 25 全树 `build --rerun-tasks` 最终 exit code 0；首个 Java 17 尝试只在 Gradle 配置阶段失败，未编译源码。未做游戏、有效世界、正常玩家路径或服务器验收。详见 [R1971 静态复核与构建证据](.analysis/evidence/mining/r1971-pathfinder-movement-intent/manifest.json)。
- **R1972 Pathfinder `c(List): ArrayList` + `b(List)` fallback-order follow-up**：完整复核原版 `b`（offset 0–1230、51 个异常表项）和 `c`（offset 0–2237、84 个异常表项）；修复 `c` 的 guard-null fallback、单次 player 捕获、list 容量与 receiver/迭代顺序，并恢复 6 个 Kotlin non-null 检查；同时将 `b` 的 smoother receiver field read 移至原版位置。最终编译产物的有序字段/非异常 helper 调用流分别 61/115 项，均无未匹配；复核的 double/float/string 常量序列分别 9/26 项匹配。Temurin JDK 25 全树 `build --rerun-tasks` exit 0。没有 direct probe、Minecraft/有效世界/玩家/正常用户路径或兼容服务器验收。详见 [R1972 manifest](.analysis/evidence/mining/r1972-pathfinder-list-control-output/manifest.json) 与 [静态复核](.analysis/evidence/mining/r1972-pathfinder-list-control-output/static-review.txt)。
- **R1973 Pathfinder `e(Vec3,Vec3,Vec3): ArrayList`:** 完整原版 descriptor/CFG（offset 0–438、11 个异常表项）复核后补回 `Vec3.add` 非空检查、gate 后单次 player 读取及 player/速度向量 null 回退；并修复 `NaN` 角度被错误归为 forward 的分支。最终 compiled event stream 43 项无未匹配；Temurin JDK 25 全树构建 exit 0。第一次 Java 17 尝试只在配置阶段失败；一次 JDK 25 成功构建在发现 NaN 差异后作废，修正后的全树构建才是最终通过。没有直接探针、客户端、有效世界/玩家、正常路径或服务器验收。详见 [R1973 静态复核](.analysis/evidence/mining/r1973-pathfinder-direction/static-review.txt)。
- **R1974 Pathfinder `a(Vec3,Vec3,List,Vec3): Pair`:** 完整原版 descriptor/CFG（offset 0–170、8 个异常表项）复核后，修正原源码的比较方向和 gate-null 短路：gate 非空时为 `distance <= f()+0.75`，gate 为空时按原始 comparator 非零判定（NaN 也为真），且绕过第二几何谓词；距离和阈值无论 gate 状态均按原版先求值。最终字段/方法目标流 13 项匹配；3 处私有调用 opcode 仅因 Kotlin/Javac lowering 不同而变化，target/receiver 相同。Temurin JDK 25 全树构建 exit 0。未做直接探针、游戏或服务器验收。详见 [R1974 静态复核](.analysis/evidence/mining/r1974-pathfinder-conditional-pair/static-review.txt)。
- **R1975 Pathfinder `f(Vec3,Vec3,Vec3): boolean`:** 完整原版 descriptor/CFG（offset 0–345、8 个异常表项）复核后补回两处 `Vec3.add` 之后缺失的 Kotlin `Intrinsics.checkNotNullExpressionValue`。最终编译方法与原版的有序核心字段/方法/类引用 29 项一致；已复核 gate/player、水平距离门限、采样器、构造参数、三次几何谓词、两侧偏移、重复宽度读取、`2.0`/`0.03` 常量和短路返回。8 个原版异常处理器只经 identity rethrow helper 重新抛出；源码未吞异常。Temurin JDK 25 全树 build exit 0，18 条既有 Unsafe/deprecation/unchecked warnings。未做有效世界、正常玩家路径或兼容服务器验收。详见 [R1975 静态复核与构建证据](.analysis/evidence/mining/r1975-pathfinder-geometry-probe/manifest.json)。
- **R1976 Pathfinder `a(Vec3,double): boolean`:** 完整原版 descriptor/CFG（offset 0–169、4 个异常表项）复核后补回 `ClientLevel.getBlockCollisions` 后缺失的 Kotlin `Intrinsics.checkNotNullExpressionValue` 与原始消息。最终编译方法与原版的有序核心字段/方法/类引用 18 项一致；原版 `Entity` checkcast 因 Java 中 LocalPlayer 静态子类型而安全省略。复核 gate/player/level 顺序、`RangesKt.coerceAtLeast`、AABB 六坐标、玩家高度、碰撞调用和 `CollectionsKt.any`。原版 4 个异常处理器只经 identity helper 重新抛出；源码未吞异常。Temurin JDK 25 全树 build exit 0，18 条既有 warnings。未做有效世界、正常玩家路径或兼容服务器验收。详见 [R1976 静态复核与构建证据](.analysis/evidence/mining/r1976-pathfinder-block-collision-predicate/manifest.json)。
- **R1977 Pathfinder `a(Vec3): boolean`**：完整原版 descriptor（offset 0–347、17 个异常表项）审计并与最终编译 owner 对照。gate/list 空值、索引边界、当前/前一节点、`getOrNull`、枚举排除、距离阈值和几何短路均核对；将原版 `Collection.size()I` 调用目标显式对齐（Java 省略其冗余 widening cast）。24 个规范化有序引用和 `0.75` 常量一致。此为静态审计，未做正常游戏路径验收。见 [R1977 manifest](.analysis/evidence/mining/r1977-pathfinder-position-predicate/manifest.json)。
- **R1978 Pathfinder 碰撞推力 `g(Vec3,Vec3,Vec3): Vec3`**：完整原版 descriptor（offset 0–933、18 个异常表项）复核后恢复 gate/player/level 早退、`next(...)`/`bounds(...)` 非空检查、半径边界跳过，以及先聚合再投影、最后统一应用 `0.28` 与最大推力上限。最终编译方法的 73 个规范化有序引用、10 个数值常量和 3 个字符串常量与原版相符。Temurin JDK 25 全树 build exit 0；未测试有效世界、正常路线或服务器。见 [R1978 manifest](.analysis/evidence/mining/r1978-pathfinder-collision-push/manifest.json)。
- **R1979 Pathfinder 碰撞偏移路线包装器 `a(ArrayList<Vec3>,Vec3,Vec3)`**：完整原版 descriptor（offset 0–173、4 个异常表项）复核后，将实际 iterator/add 调用 receiver 分别设为原版的 `Iterable` 和 `Collection`，并核对 gate、首点空值、`g(...)` 返回为空时原列表 fallback、成功时按迭代顺序构造新列表。9 个有序 invoke 目标及 13 个规范化引用一致；唯一编译降低差异为私有 `g(...)` 的 invokespecial/invokevirtual。Temurin JDK 25 全树 build exit 0；未做有效世界或服务器验收。见 [R1979 manifest](.analysis/evidence/mining/r1979-pathfinder-collision-route-wrapper/manifest.json)。
- **R1980 Pathfinder `b(Vec3): boolean`**：完整原版 descriptor（offset 0–293、5 个异常表项）对照后，补回 gate-null 时在读取 player/level 前返回 false 的分支。最终编译产物的 14 个非异常 helper 调用、16 个字段引用、9 个行为数值常量和 2 个空值检查消息按序匹配；Java 安全省略两处冗余 `Entity` checkcast。Temurin JDK 25 全树 `build --rerun-tasks --no-daemon` exit 0，18 条既有警告，测试为 `NO-SOURCE`。未运行客户端、有效世界或服务器。详见 [R1980 manifest](.analysis/evidence/mining/r1980-pathfinder-collision-gate/manifest.json)。
- **R1981 Pathfinder `o(): boolean`**：完整原版 descriptor（offset 0–507、25 个异常表项）复核后恢复 gate-null 早退、空集合快路径及 `Iterable.iterator()` 接收者。17 个非异常 helper 调用和 6 个字段引用按序匹配；7 个私有调用仅有 Javac lowering opcode 差异，25 个异常 handler 均通过 identity helper 原样重抛。Temurin JDK 25 全树 build exit 0；未做有效玩家/世界、正常路线或服务器测试。见 [R1981 manifest](.analysis/evidence/mining/r1981-pathfinder-obstacle-check/manifest.json)。
- **尚未通过的验收**：Pathfinder 正常玩家入口、有效世界路线/碰撞、磁盘缓存生命周期及兼容服务器行为仍开放。离线差分不能替代游戏内验证。
- **ClickGUI**：同进程原版 Options 对照显示键盘和滚轮有效，但分类图标与 Draw 控件无可观察鼠标反馈；事件转发、命中、模块开关及设置保存/重载仍未闭环。
- **其他功能**：Glacite Commission Macro 目前只新增了 R1992 库存扫描方法的静态恢复，完整启停/事件流程仍未闭环；Powder Macro、初始化事件、渲染、配置、网络和 native/JNIC 仍有未恢复或未验收项。真实服务器登录、交互、断开、重连未验证。

### 最新交接与证据
- [R2001 Pathfinder v2 cache generation manifest, static review, and integrated build/probe output](.analysis/evidence/mining/r2001-pathfinder-v2-cache-generation/manifest.json)
- [R2001 双仓同步记录](.analysis/reports/SYNC-20261123-PATHFINDER-R2001.json)

- [R1999 Pathfinder cache-file validator 差分和机器证据](.analysis/evidence/mining/r1999-pathfinder-cache-file-validator/manifest.json)
- [R1999 运行输出](.analysis/evidence/mining/r1999-pathfinder-cache-file-validator/run-randomized-v2.log)
- [R1999 构建摘要](.analysis/evidence/mining/r1999-pathfinder-cache-file-validator/build-summary.txt)
- [R1998 Pathfinder worker interruption 静态复核、契约验证与全树构建](.analysis/evidence/mining/r1998-pathfinder-worker-interrupt-propagation/manifest.json)
- [R1998 双仓同步记录](.analysis/reports/SYNC-20261120-PATHFINDER-R1998.json)

- [R1993 Pathfinder 路线入口 gate 静态复核](.analysis/evidence/mining/r1993-pathfinder-route-entry-gate/static-review.txt)
- [R1993 全树构建摘要](.analysis/evidence/mining/r1993-pathfinder-route-entry-gate/build-summary.txt)
- [R1993 机器记录](.analysis/evidence/mining/r1993-pathfinder-route-entry-gate/manifest.json)
- [R1993 双仓同步记录](.analysis/reports/SYNC-20261120-PATHFINDER-R1993.json)
- [当前短交接](.analysis/reports/RESUME.md)
- [R1992 Glacite Commission Macro 库存扫描静态复核、控制 helper golden 与全树构建](.analysis/evidence/mining/r1992-commission-inventory-scan-gate/manifest.json)
- [R1992 双仓同步记录](.analysis/reports/SYNC-20261120-COMMISSION-R1992.json)
- [R1989 Pathfinder 玩家路径/输入辅助方法静态复核与全树构建](.analysis/evidence/mining/r1989-pathfinder-player-input-helper/manifest.json)
- [R1989 双仓同步记录](.analysis/reports/SYNC-20261120-PATHFINDER-R1989.json)
- [R1980 Pathfinder 二段碰撞谓词静态复核与全树构建](.analysis/evidence/mining/r1980-pathfinder-collision-gate/manifest.json)
- [R1981 Pathfinder `o()` 静态复核与全树构建](.analysis/evidence/mining/r1981-pathfinder-obstacle-check/manifest.json)
- [R1982 Pathfinder `p()` 前进输入静态复核与全树构建](.analysis/evidence/mining/r1982-pathfinder-forward-predicate/manifest.json)
- [R1983 Pathfinder `n()` 双输入谓词静态复核与全树构建](.analysis/evidence/mining/r1983-pathfinder-dual-input-predicate/manifest.json)
- [R1984 Pathfinder `h()` gate-null 输入选择静态复核及全树构建](.analysis/evidence/mining/r1984-pathfinder-forward-input-gate-null/manifest.json)
- [R1985 Pathfinder 方向轴与步进 gate 静态复核及全树构建](.analysis/evidence/mining/r1985-pathfinder-axis-and-step-gates/manifest.json)
- [R1986 Pathfinder bounded-step 默认桥调用静态复核及全树构建](.analysis/evidence/mining/r1986-pathfinder-step-default-bridge/manifest.json)
- [R1988 Glacite Commission Macro tick/target-scan 静态复核及全树构建](.analysis/evidence/mining/r1988-glacite-commission-tick-scan/manifest.json)
- [R1988 双仓同步记录](.analysis/reports/SYNC-20261120-COMMISSION-R1988.json)
- [R1986 双仓同步记录](.analysis/reports/SYNC-20261119-PATHFINDER-R1986.json)
- [R1987 双仓同步记录](.analysis/reports/SYNC-20261120-PATHFINDER-R1987.json)
- [R1985 双仓同步记录](.analysis/reports/SYNC-20261119-PATHFINDER-R1985.json)
- [R1984 双仓同步记录](.analysis/reports/SYNC-20261119-PATHFINDER-R1984.json)
- [R1983 双仓同步记录](.analysis/reports/SYNC-20261119-PATHFINDER-R1983.json)
- [R1982 双仓同步记录](.analysis/reports/SYNC-20261119-PATHFINDER-R1982.json)
- [R1981 双仓同步记录](.analysis/reports/SYNC-20261119-PATHFINDER-R1981.json)
- [R1966 Pathfinder tick 执行器静态复核与全树构建](.analysis/evidence/mining/r1966-pathfinder-executor-reconstruction/manifest.json)
- [R1967 Pathfinder 历史输入判定字节码复核、差分与全树构建](.analysis/evidence/mining/r1967-pathfinder-history-predicate/manifest.json)
- [R1969 Pathfinder `d(List)` 静态复核与全树构建](.analysis/evidence/mining/r1969-pathfinder-d-list/manifest.json)
- [R1970 Pathfinder `b(List, boolean)` 静态复核与全树构建](.analysis/evidence/mining/r1970-pathfinder-route-boundary/manifest.json)
- [R1971 Pathfinder `b(List)` 静态复核与全树构建](.analysis/evidence/mining/r1971-pathfinder-movement-intent/manifest.json)
- [R1972 Pathfinder `c(List)` 静态复核与全树构建](.analysis/evidence/mining/r1972-pathfinder-list-control-output/manifest.json)
- [R1973 Pathfinder `e(Vec3,Vec3,Vec3)` 静态复核与全树构建](.analysis/evidence/mining/r1973-pathfinder-direction/manifest.json)
- [R1973 Pathfinder 静态复核细节](.analysis/evidence/mining/r1973-pathfinder-direction/static-review.txt)
- [R1974 Pathfinder `a(Vec3,Vec3,List,Vec3)` 静态复核与全树构建](.analysis/evidence/mining/r1974-pathfinder-conditional-pair/manifest.json)
- [R1974 Pathfinder 静态复核细节](.analysis/evidence/mining/r1974-pathfinder-conditional-pair/static-review.txt)
- [R1975 Pathfinder 静态复核细节](.analysis/evidence/mining/r1975-pathfinder-geometry-probe/static-review.txt)
- [R1976 Pathfinder `a(Vec3,double)` 静态复核与全树构建](.analysis/evidence/mining/r1976-pathfinder-block-collision-predicate/manifest.json)
- [R1975 Pathfinder `f(Vec3,Vec3,Vec3)` 静态复核与全树构建](.analysis/evidence/mining/r1975-pathfinder-geometry-probe/manifest.json)
- [R1976 Pathfinder 静态复核细节](.analysis/evidence/mining/r1976-pathfinder-block-collision-predicate/static-review.txt)
- [R1971 双仓同步记录](.analysis/reports/SYNC-20261119-PATHFINDER-R1971.json)：私有 `openpolinex` 内容提交 `fb7f979`、公开 `PolinexClient-Reborn/main` 内容提交 `283a0d6`；远端 refs 已核验。
- [R1972 双仓同步记录](.analysis/reports/SYNC-20261119-PATHFINDER-R1972.json)：含代码/evidence 内容提交、README/RESUME 元数据提交与两端 refs 校验。
- [R1973 双仓同步记录](.analysis/reports/SYNC-20261119-PATHFINDER-R1973.json)：代码/证据、README/RESUME 与双端 refs 核验。
- [R1974 双仓同步记录](.analysis/reports/SYNC-20261119-PATHFINDER-R1974.json)：代码/证据、README/RESUME 与双端 refs 核验。
- [R1975 双仓同步记录](.analysis/reports/SYNC-20261119-PATHFINDER-R1975.json)：源码/证据、README/RESUME 与两端 refs 核验。
- [R1976 双仓同步记录](.analysis/reports/SYNC-20261119-PATHFINDER-R1976.json)：源码/证据、README/RESUME 与两端 refs 核验。
- [R1970 双仓同步记录](.analysis/reports/SYNC-20261119-PATHFINDER-R1970.json)：私有 `openpolinex` 内容提交 `eaca820`、公开 `PolinexClient-Reborn/main` 内容提交 `500963e`；远端 refs 已核验。
- [R1968 Pathfinder 实体路线静态复核与全树构建](.analysis/evidence/mining/r1968-pathfinder-entity-route/manifest.json)
- [R1969 双仓同步记录](.analysis/reports/SYNC-20261119-PATHFINDER-R1969.json)：私有 `openpolinex` 内容提交 `16b2a70`、公开 `PolinexClient-Reborn/main` 内容提交 `b993352`，两端 refs 于 2026-11-19 17:19:42 UTC 核验一致。
- [R1968 双仓同步记录](.analysis/reports/SYNC-20261119-PATHFINDER-R1968.json)：私有 `openpolinex` 内容提交 `9f97de6`、公开 `PolinexClient-Reborn/main` 内容提交 `c8647ea`，两端 refs 于 2026-11-19 16:47:15 UTC 核验一致。
- [R1966 双仓同步记录](.analysis/reports/SYNC-20261119-PATHFINDER-R1966.json)：私有分支内容提交 `21ec44f`、公开 `PolinexClient-Reborn/main` 内容提交 `624128b`，推送后远端 refs 已核验。
- [R1965 Pathfinder 命令 executor 回调修复](.analysis/evidence/mining/r1965-pathfind-command-executor/manifest.json)
- [R1965 双仓同步记录](.analysis/reports/SYNC-20261119-PATHFINDER-R1965.json)：源码与证据提交已快进同步，私有 `openpolinex` 为 `b502476`，公开 `PolinexClient-Reborn` 为 `2fff92a`，远端 refs 已核验。
- [R1962–R1963 双仓同步记录](.analysis/reports/SYNC-20261119-PATHFINDER-R1962-R1963.json)
- [R1963–R1964 当前阶段证据与双仓同步](.analysis/reports/SYNC-20261119-PATHFINDER-R1963-R1964.json)：私有 `67ded95` / 公开 `6d79cfd`。
- [R1964 正常路线消费者字节码复核与构建](.analysis/evidence/mining/r1964-pathfinder-route-consumer/manifest.json)
- [R1956–R1961 双仓同步记录](.analysis/reports/SYNC-20261119-PATHFINDER-R1956-R1961.json)
- [R1956 碰撞 gate 静态复核](.analysis/evidence/mining/r1956-pathfinder-collision-gate/manifest.json)
- [R1962 `isWalkable` / A* 有界差分](.analysis/evidence/mining/r1962-pathfinder-walkability-astar-diff/manifest.json)
- [R1963 路线 API gate 修复与实体起点静态复核](.analysis/evidence/mining/r1963-pathfinder-route-api-bridge/manifest.json)
- [R1957 `normalizeState` 全 byte 域差分](.analysis/evidence/mining/r1957-pathfinder-normalize-state-exhaustive/manifest.json)
- [R1958 `processChunk` 边界差分](.analysis/evidence/mining/r1958-pathfinder-process-chunk-boundaries/manifest.json)
- [R1959 `loadCache` 边界差分](.analysis/evidence/mining/r1959-pathfinder-load-cache-boundaries/manifest.json)
- [R1960 `updateChunk` 边界差分](.analysis/evidence/mining/r1960-pathfinder-update-chunk-boundaries/manifest.json)
- [R1961 `updateHeights` 边界差分](.analysis/evidence/mining/r1961-pathfinder-height-cache-boundaries/manifest.json)
- [R1955 路线/高度 helper 修复](.analysis/evidence/mining/r1955-pathfinder-route-converter-nan-semantics/manifest.json)
- [R1954 路线入口与缓存写入](.analysis/evidence/mining/r1954-route-converter-cache-exception/manifest.json)
- [R1951 NativePathFinder 初始方法对照](.analysis/evidence/mining/r1951-native-pathfinder-implementation-audit/manifest.json)

源码库存可用 `python -B .analysis/stats.py` 复算；库存计数不代表功能等价。原始 JAR SHA-256 为 `d85398cfd774781e888a3f36cfbfa87a4cf04235f8459bb6a00437a5d3c48a26`，不发布；完整 `javap` 转储留在本地分析目录。
- [R1952 Pathfinder 实际 invoke 与 method-handle 扫描](.analysis/evidence/mining/r1952-pathfinder-call-graph/manifest.json)
- [R1953 Pathfinder 包装层静态复核](.analysis/evidence/mining/r1953-pathfinder-wrapper-audit/manifest.json)

当前源码库存：**1,602** 个 Java 文件、**1,158,520** 行、**569** 行 / **581** 处 `PXDyn`、**7,029** 个 `PX-FIX` 标记、**219** 个 native 声明。可用 `python -B .analysis/stats.py` 复算；这些数值只描述源码库存，不代表恢复完成度。

R1954/R1955 的完整 `javap` 转储只保留在本地分析目录；公开快照只含方法 descriptor、判定摘要和转储 SHA-256，不包含原版 JAR 或受保护 class。

## 构建

需要 JDK 25。Windows 下先启用 Git 长路径，再克隆：

```powershell
git config --global core.longpaths true
git clone https://github.com/mythiclong/openpolinex.git
cd openpolinex/polinex-src
.\gradlew.bat build --no-daemon --console=plain
```

已有记录覆盖依赖缓存环境中的全树 `compileJava`。干净 checkout、空缓存网络构建和正式发布构建仍待验证。不要把本机缓存、预存产物或手工复制环境作为构建前提。

## 还原与验收约定

- 原版行为对照使用合法取得的原版文件；仓库内的源代码才是待构建实现。
- 每个方法按完整类名、方法名和 JVM descriptor 对照完整字节码，核对字段、调用目标、分支、默认参数、异常和副作用。
- 依赖 Minecraft 世界或实体的逻辑要通过有效游戏状态和正常用户入口验证；无效夹具、计数变化和“没有崩溃”不能证明功能等价。
- 记录源码内容 SHA-256、真实命令及退出码、输入/断言和探针状态。临时探针服务于具体假设，完成后移除并用无探针构建复核。
- 尚未添加 `LICENSE`。本仓库不声明对原始 Polinex 或其二进制文件的授权。

## 致谢

感谢鲨鱼神（QQ：1127367472）破解 Polinex。感谢猪圈中转站；如果你想使用，可以用我的[邀请码注册](https://api.pigcode.org/register?invite=N9SM4PWP)。

这一路用过的模型：DeepSeek V4 Flash、DeepSeek V4.1 Flash、DeepSeek V4 Pro、Kimi K3、Kimi K3.1 Pro、Opus 5.5、Opus 4.8、GPT-6 Luna、GPT-6 Sol、GPT-6.1 Sol、GPT-6.1 Terra。前后累计消耗 **30B+ DeepSeek V4.1 Flash tokens**。剩余工作欢迎社区接手，也欢迎继续提交可复核的源码与行为证据。
