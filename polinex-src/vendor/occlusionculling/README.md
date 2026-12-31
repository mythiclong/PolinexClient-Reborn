# OcclusionCulling

The six Java sources and the [MIT license](LICENSE) come from
[LogisticsCraft/OcclusionCulling at 7a346ea](https://github.com/LogisticsCraft/OcclusionCulling/tree/7a346eabc5edcfdef31df3c21202c3c1473fb506).
The upstream POM identifies this revision as 0.0.8-SNAPSHOT.

Polinex refers to relocated names. The build uses [runtime.tiny](runtime.tiny) and
[SourceNames.java](../../tools/SourceNames.java) to translate references in a
generated directory without changing the upstream files. This repository supplies
the mapping, build instructions and a minimal Fabric descriptor. The nested
library includes the upstream license.

From `polinex-src`, run `./gradlew -I gradle/source.init.gradle occlusionRegression`.
The check loads the freshly compiled library, issues 3,840 deterministic queries
and compares the results and provider callbacks with the recorded reference.
This test exercises visibility queries and cache behavior. The client renderer
still needs its own in-world comparison.
