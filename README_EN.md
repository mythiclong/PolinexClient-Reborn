<div align="center">

# PolinexClient-Reborn

**Minecraft 26.1.2 · Fabric · Java 25**

[![Switch to Chinese](https://img.shields.io/badge/简体中文-切换语言-555B67?style=for-the-badge)](README.md)
[![English](https://img.shields.io/badge/English-Selected-2463EB?style=for-the-badge)](README_EN.md)

[Build from source](#build-from-source) · [Feature status](#feature-status) · [Contribute](#contribute) · [Handoff in Chinese](.analysis/reports/RESUME.md)

</div>

OpenPolinex is a community effort to reconstruct Polinex in maintainable Java. The aim is to let developers read, change and build the behavior originally distributed in obfuscated classes and native methods. Pathfinder is the current priority, followed by Powder Macro, Glacite Commission Macro and ClickGUI.

> **Development snapshot · 1 January 2027**<br>
> Both pathfinders can be built from editable, named sources. The latest JAR includes 15 runtime libraries, including the previously missing MiniMessage. They passed an isolated JVM check. **A standalone game launch remains unverified.** The earlier single-player run used a development environment. Real-server testing is pending.

## Build from source

Install JDK 25 and set `JAVA_HOME` to that JDK. Start at the repository root. Keep the test sources under `.analysis/evidence/restore/` in the checkout.

```powershell
cd polinex-src
.\gradlew.bat -I gradle/source.init.gradle build
```

On macOS or Linux use `./gradlew -I gradle/source.init.gradle build`. The tested platform is Windows. The first run fetches Gradle, Fabric dependencies and the [runtime libraries pinned by version and SHA-256](polinex-src/gradle/runtime-libraries.tsv). A [network build of public commit `5246341`](.analysis/evidence/restore/routes/movement-20261231.json) took about 23 minutes on a fresh GitHub clone with empty Gradle and project caches. The resulting JAR matched the offline build of that commit byte for byte. A [clean dependency build of `b4f58b0`](.analysis/evidence/restore/routes/runtime-cold-20261231.json) used a local checkout of that public commit, an installed Gradle 9.7.1 and empty dependency caches. It took about ten minutes and matched the warm build. A separate wrapper distribution download timed out. The current batch was tested with previously downloaded dependencies in clean directories.

The output is `polinex-src/build/libs/polinex-1.0.0.jar`. Keep the `-I` argument. The script handles long nested class names, restores enum names, builds occlusion culling from [MIT sources](polinex-src/vendor/occlusionculling) and excludes the old loader payload. The compiler and source mapper still need `libs/polinex-deps.jar` to resolve legacy loader references in five classes. The packaged mod and its runtime library test exclude the bundle. The build runs 34 groups of checks without a reference Polinex JAR. To check pathfinding and mining macro decisions separately, run `.\gradlew.bat -I gradle/source.init.gradle routeRegression` in `polinex-src`.

### Edit the pathfinders

| Editable source | Naming evidence | Build option |
| --- | --- | --- |
| [PackedPathfinder](polinex-src/readable/me/octo/client/utils/player/pathfinder/PackedPathfinder.java) and [SupportAreaComparator](polinex-src/readable/me/octo/client/utils/player/pathfinder/SupportAreaComparator.java) | [9 types, 67 methods and 50 fields](polinex-src/mappings/packed.tsv) | `-PreadablePacked` |
| [GridPathfinder](polinex-src/readable/me/octo/client/utils/player/pathfinder/GridPathfinder.java) | [Grid solver mappings](polinex-src/mappings/grid.tsv) | `-PreadableGrid` |

The default build reads `src/main/java`. After editing the files above, run the following command from `polinex-src`. Keep either flag or both to select which source files to replace. Proposed names follow field usage, signatures and observed behavior. Some symbols retain their runtime names.

```powershell
.\gradlew.bat -I gradle/source.init.gradle -PreadablePacked -PreadableGrid build
```

Use `generateReadablePacked` or `generateReadableGrid` to generate named copies from runtime sources. Use `bindReadablePacked` or `bindReadableGrid` for the reverse conversion. Each task writes its own directory under `build/generated/sources`. Review the differences before merging. Run `.\gradlew.bat -I gradle/source.init.gradle verifyReadableSources` after merging to check both directions.

In the [primary solver edit test](.analysis/evidence/restore/routes/packed-names-20261231.json), changing the diagonal cost from `1.4` to `1.25` in an isolated copy changed only the primary solver class. The regression check detected differences in 840 neighbor expansion cases and 242 search traces. Restoring the cost reproduced the same JAR across all four source combinations.

In an isolated checkout we changed the corner offset in `smoothPath` from `0.2` to `0.35`. Only the solver class changed. The regression check rejected the build and a paired comparison identified 15 changed results out of 603. Restoring the parameter reproduced the original build hash. [Review the build and mutation evidence](.analysis/evidence/restore/routes/grid-20261231.json).

## Feature status

| Area | Evidence so far | Still open |
| --- | --- | --- |
| Grid solver | Repaired node conversion, clipping conditions and corner smoothing. All 603 comparisons matched. Among 384 held-out grids, 297 had paths and 87 were unreachable. | Some world inputs were substituted. Live terrain, entity target selection and caching need separate checks. |
| Miner routes and WALK arrival | [Paired tests](.analysis/evidence/restore/routes/walk-20261231.json) cover 792 callbacks, 11,966 arrival checks and 490 profile cases. Fixed node types, stale result handling, segment projection and default bounds in nine areas. | The tests control some player and terrain inputs. Normal miner activation and asynchronous scheduling remain open. |
| Lookahead, rotation and terrain | [Paired checks](.analysis/evidence/restore/routes/movement-20261231.json) cover 11,366 lookahead scenes, 13,511 tick checks and 2,213 terrain cases. Fixed aiming after cleanup, fallthrough at special nodes and the inflated height of single-layer snow. | A local world confirmed eight heights, the nearest target and WALK → JUMP. The [three-node aim fix](.analysis/evidence/restore/routes/walk-target-20261231.json) passed 14,772 isolated checks, including 7,420 follower ticks. In-game rotation remains open. |
| Primary pathfinder | [Paired tests](.analysis/evidence/restore/routes/primary-search-20261231.json) cover 557 searches, 768 clearance checks and 17,421 neighbor cases. Fixed a 1.5-block climb on ordinary edges, terrain costs, exceptions on configured links and [single-node traceback](.analysis/evidence/restore/routes/primary-20261231.json). | Corrected an earlier fixture that misread negative coordinates. Tests supply terrain and entity targets. In-game obstacles and module activation remain open. |
| Startup and installation | [Three launch records](.analysis/evidence/restore/routes/managed-20261231.json) include checks for macro state, cache folders and 21 route helpers. `managedInitRegression` uses only test classes and the packaged JAR to verify four ordered route arrays. | The updated package needs a standalone Fabric launch. Nine regions have empty cache URLs. The original helper also returned an empty string in isolation. The download flow remains unverified. Discord cleanup fails when disconnected. |
| Packaged dependencies | The [isolated test](.analysis/evidence/restore/routes/runtime-libraries-20261231.json) extracts 15 nested libraries from the JAR, verifies classes and resources, resolves 92 distinct invocation signatures, converts styled text, loads the JSON service, finds 12 annotated command classes and constructs an HTTP client offline. Run `runtimeLibraryRegression` to repeat it. | The selected versions passed compatibility checks. In-game graphics initialization, command execution and network behavior remain unverified. |
| Ghost Macro and WALK | [Direct single-player requests](.analysis/evidence/r2069-walk-local-lifecycle/manifest.json) covered natural completion, cancellation during movement and directional and jump key cleanup. [Route selection and dispatch](.analysis/evidence/r2071-ghost-route-dispatch/manifest.json) have separate evidence. The [entity prefetch fix](.analysis/evidence/restore/routes/ghost-prefetch-20261231.json) passed 12,136 isolated cases including restart and missing destinations. | Activation through the module switch, request, movement and completion in one session. WALK uses a separate executor. |
| Powder Macro | [Region tests](.analysis/evidence/restore/routes/powder-region-20261231.json) cover all 16 subsets of four areas, boundaries, default arguments and 1,154 macro decisions. Fixed a case where Jungle alone was selected and mining started in the east. | The fixture records the destination and delay. Travel, subsequent routing, mining and rewards still require live tests. |
| Glacite Commission Macro | [Dispatch tests](.analysis/evidence/restore/routes/glacite-dispatch-20261231.json) cover 49 states and 31 destination indices in 17,745 cases. Fixed four branches, including route requests for entrances and ore veins. | Tests observe target and aim arguments, excluded positions and mining calls. Accepting a task, movement and turn-in still need live testing. |
| WALK reachability and path lists | [3,697 isolated cases](.analysis/evidence/restore/routes/walk-search-20261231.json) cover 2,200 searches, 528 expansions, 768 clearance inputs and 201 parent chains. Fixed the cost type, termination on a missing parent and the report switch. | Two preset teleport edges entered the queue at cost 5. Visit limits and message order were checked. Teleport execution and chat display remain open. |
| Route notifications | Fixed two misdirected callbacks and restored the prefix and null checks for appended text. [2,196 comparisons](.analysis/evidence/restore/routes/route-messages-20261231.json) recorded 1,430 queued tasks and 272 in-memory deliveries. | The tests check thread selection, callback order, notification preferences and exception propagation. Text conversion and chat display still need in-game testing. |
| GhostPath replanning | Only ETHERWARP destinations carry the six-unit penalty. A two-block WALK now costs 2 instead of 8 and passes a limit of 7. [7,780 isolated cases](.analysis/evidence/restore/routes/ghost-replan-20261231.json) cover async replanning, stopping, stale results and timers. | Collision results and maps are controlled. Getting stuck and recovering in a live world remain open. |
| Ghost Macro targeting | Restored charged creeper filtering in both zones, timed exclusions and distance and angle scores. A valid target at `(131,75,56)` in the main area is accepted again. [18,302 isolated cases](.analysis/evidence/restore/routes/ghost-target-20261231.json) cover close ties, prefetch ordering, fallback and exceptions. | Entities, aim and time are controlled. Tracking and attacking in game still need verification. |
| Dwarven Commission V2 | Wait for the 750 ms retry timer if all alternatives are occupied. Keep the first tied Titanium score and handle emissaries and special entities with their proper types. [20,286 isolated cases](.analysis/evidence/restore/routes/dwarven-dispatch-20261231.json) cover the full tick and three dispatch tables. | [14,827 Commission to WALK cases](.analysis/evidence/restore/routes/commission-route-20261231.json) check first refusal, retries and default arguments. Fixture solver results led to 2,220 nonempty routes installed. In-game movement, interaction and turn-in remain open. |
| Ghost Macro pursuit | Restore left strafe and release. Clear directions and sprint within 3.4 blocks. Sprint only beyond 4.9 blocks. [20,470 reference cases](.analysis/evidence/restore/routes/ghost-strafe-20261231.json) cover key name collisions, eight directions, route cancellation and distance thresholds. | The fixture supplies entities, starting view and keys. Normal activation, in-game pursuit and combat remain open. |
| WALK camera updates | The current frame keeps the point or rotation it read before a cancellation or target change. Restored the 150 ms time comparison. [7,681 comparisons](.analysis/evidence/restore/routes/rotation-read-20261231.json) include 2,650 controlled interleavings. All 710 unexpected null failures in the previous build were resolved in this matrix. | The fixture determines when each interruption occurs. Scheduling, visible rotation and player input require a client test. |
| Powder mining routes | Restored neighborhood scoring, side retries and route selection. [4,672 filter cases](.analysis/evidence/restore/routes/powder-neighborhood-20261231.json) and [402 directional searches](.analysis/evidence/restore/routes/powder-direction-20261231.json) match the reference. The archive ran the actual queue, expansion, traceback and selection. Of 217 returned paths, 131 involved a side turn. | The fixture supplies the starting block and cached terrain. Live chunk classification, activation and route following remain open. |
| Commission selection | Fixed a cast failure that discarded the selected task. A single task needs no distance check. Multiple tasks use the nearest mining point and keep the first tie. [9,316 comparisons](.analysis/evidence/restore/routes/commission-pick-20261231.json) cover selection, region callbacks and menu handling. | The fixture supplies parsed tasks and distances. Live menus, travel, mining and turn-in remain open. |
| Commission mining candidates | Restored the Y, X, Z scan around each support. The previous version missed even a single polished diorite block directly above it. [1,725 scenes](.analysis/evidence/restore/routes/commission-ore-20261231.json) cover read order, overlapping areas and mining initialization. | The test supplies the terrain. Live progress, aiming and turn-in remain open. |
| Mining progress and precision | Fixed repeated progress resets, particle height correction and ray defaults. [10,880 comparisons](.analysis/evidence/restore/routes/mining-feedback-20261231.json) exercise both progress calculations and precision aiming. The 560 additional null failures are gone. | The fixture supplies tool stats, terrain and final ray hits. Live block breaking, continuous mining and particle feedback remain open. |
| Commission completion | The message handler now starts the correct worker and rechecks the captured stage after each delay. [4,246 comparisons](.analysis/evidence/restore/routes/commission-completion-20261231.json) include 15 real JVM worker scenarios. The following tick handled 110 completions and selected a return in 42 cases. | Messages were supplied by the fixture. Live turn-in, return travel and the next commission remain open. |
| Ghost avoidance | Proximity within 0.75 blocks or box overlap triggers avoidance. Ignore keeps the route, and OneTap resets its 30-second timer with debug off. [9,184 comparisons](.analysis/evidence/restore/routes/ghost-movement-20261231.json) cover movement keys, WALK cancellation, the prefetch queue and timing boundaries | Controlled input and keys. Live avoidance, sustained pursuit and cancellation remain open |
| Ghost OneTap pursuit | Restored position prediction, diagonal movement and height correction. The macro can move forward and left together, or back off a nearby target at a different height when the crosshair misses. [8,311 comparisons](.analysis/evidence/restore/routes/ghost-steering-20270101.json) include multi-tick pursuit and target changes | Controlled entities, crosshair and clock. Live pursuit remains open |
| Macro stall detection | Restored stage-specific sampling, GUI pauses, timeout callbacks and the stop request on a third reset within ten minutes. [983 comparisons](.analysis/evidence/restore/routes/macro-stuck-20270101.json) cover all 49 stages and time boundaries | Ran the tick handler with controlled time, progress and external actions. Live commission recovery is pending |
| Routes and configuration | Rebuilt catalog access, companion initialization, identifiers and [preservation of invalid JSON](.analysis/evidence/r2073-route-file-preservation/manifest.json). Separate JVMs compared list identity and mutations. | Route Editor import, edit, save and reopen. Visuals and input across ClickGUI pages. |
| Rendering dependency | Rebuilt occlusion culling from six upstream Java files. Results, provider calls, cleanup and cache behavior matched over 3,840 queries. | In-game visibility and rendered output. |
| Other modules | The [historical test index](.analysis/evidence/restore/history-batch.json) covers settings, commands, events, mining areas and museum fixtures. | Other Commission variants, loading screen, waypoints and other user flows. Login, interaction, disconnect and reconnect on an authorized server. |

The internal whole-tree suite passed **691 checks**. It uses separate reference samples and fixtures. The five Gradle checks shipped here run independently of that environment. Evidence applies to the indicated source snapshot and test conditions.

## Contribute

- The [Pathfinder entry table](.analysis/evidence/restore/pathfinder-entries.tsv) lists actual bytecode operations from other packages, including callers, targets and JVM descriptors. Check default arguments, node access and cleanup first. Read the branches before interpreting differences in call counts.
- The [native inventory](.analysis/evidence/restore/native-status.tsv) groups 340 distinct native signatures by their current form. There are 281 with Java bodies, 31 still native and 28 without matching declarations. The last group includes 26 old registration hooks. Removing 23 of those hooks also retired 14 registration-only static initializers, included in the 60 original Java methods without matching signatures. Each body still needs behavioral review.
- Use the [bytecode indexer](polinex-src/tools/RecoveryIndex.java) and [call graph tool](polinex-src/tools/recovery.py) locally with reference material you are authorized to analyze. Locate methods by owner, name and JVM descriptor. Compare branches, receivers, defaults, exceptions and state changes. Include inputs, expected and observed results, source hashes and build commands with your contribution.
- Keep reference binaries, native business payloads, client logs, accounts and credentials out of submissions. Upstream components retain their own licenses. This project grants no rights to the original Polinex or its binaries.

## Acknowledgements

Thanks to 鲨鱼神 (QQ 1127367472) for cracking Polinex and to 猪圈中转站 for supporting the work. You can [register through my invitation link](https://api.pigcode.org/register?invite=N9SM4PWP).

The project used DeepSeek V4 Flash, DeepSeek V4.1 Flash, DeepSeek V4 Pro, Kimi K3, Kimi K3.1 Pro, Opus 5.5, Opus 4.8, GPT-6 Luna, GPT-6 Sol, GPT-6.1 Sol and GPT-6.1 Terra. DeepSeek V4.1 Flash alone accounted for over **30 billion tokens**. My time and budget are limited. Contributions that take a feature through a reproducible comparison are welcome.
