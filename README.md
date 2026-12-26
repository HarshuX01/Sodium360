# Sodium 360
Independent project. Not affiliated with Sodium or CaffeineMC.

## Status (Phase 1)
Foundation only. No optimizations. **Nothing has been compiled or launch-tested.**

## Build (JDK 25)
Push to GitHub and run the `build` workflow, or with a matching Gradle installed:

    gradle -p common build     # Gradle 9.8.0, runs tests
    gradle -p fabric build     # Gradle 9.8.0
    gradle -p neoforge build   # Gradle 9.2.1
    gradle -p forge build      # Gradle 9.2.1 (compatibility unconfirmed)

Each loader is a separate Gradle build because their tooling differs.

## Compatibility (checked 2026-12-26)
| Minecraft | Fabric | NeoForge | Forge |
|---|---|---|---|
| 26.4.1 | configured, untested | configured, beta loader, untested | configured, untested |
| 26.1 - 26.4 (earlier) | not targeted yet | not targeted yet | not targeted yet |
