# Gema Dependency Inventory

Reviewed: 2026-12-08  
Scope: Phase 0 and Phase 1 foundation only.

| Component | Pinned version | Purpose | Phase |
|---|---:|---|---|
| Android Gradle Plugin | 8.9.1 | Android build | 0 |
| Kotlin Android / Compose compiler plugin | 2.1.10 | Kotlin and Compose compiler | 0 |
| Gradle | 8.11.1 (CI) | Build orchestration | 0 |
| JDK | 17 | Build runtime and bytecode target | 0 |
| Compose BOM | 2025.02.00 | Compose dependency alignment | 0/1 |
| Activity Compose | 1.10.1 | Activity integration | 0/1 |
| Navigation Compose | 2.8.8 | Navigation foundation | 1 |
| Lifecycle Compose | 2.8.7 | Lifecycle-aware state collection | 1 |
| Preferences DataStore | 1.1.4 | Settings persistence | 1 |
| Room | 2.7.0 | Local relational persistence | 1 |
| KSP | 2.1.10-1.0.29 | Room code generation | 1 |
| Rust | stable toolchain | Portable domain core | 0 |
| UniFFI | 0.29.5 | Typed Kotlin/Rust bindings | 0 |
| thiserror | 2.0 | Typed Rust errors | 0 |
| cargo-ndk | CI-installed | Android ABI cross-compilation | 0 |

## Compatibility and risk notes

- Kotlin 2.1.10 is paired with the matching KSP 2.1.10 plugin line.
- AGP 8.9.1 and Gradle 8.11.1 are used together in CI.
- Room is owned only by Kotlin; Rust never opens the Room database.
- Minimum Android API is 24, aligned with the Android 7+ QA baseline. Native Android libraries are built for arm64-v8a, armeabi-v7a and x86_64. The x86_64 ABI supports emulator verification.
- No playback engine, streaming provider, analytics SDK, crash-reporting SDK or cloud backend is introduced in these phases.
- Versions must be rechecked before upgrades; do not perform broad dependency upgrades without compatibility and migration review.

## License review

The existing repository LICENSE is MIT. Direct reuse of Metrolist source is not performed. The reference project is GPL-3.0; its code cannot be copied into this MIT repository without an explicit licensing decision and corresponding compliance work. Third-party licenses must be included in the release notice before distribution.
