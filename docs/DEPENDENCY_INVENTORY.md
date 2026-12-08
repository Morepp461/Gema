# Dependency and License Inventory

Snapshot: 2026-12-08. Direct versions are pinned in Gradle and Cargo manifests. This is an initial direct-dependency inventory; a transitive SBOM and vulnerability scan remain release gates.

| Component | Version | Purpose | License / source |
|---|---:|---|---|
| Android Gradle Plugin | 8.9.1 | Android build | Apache-2.0 / Google |
| Gradle | 8.11.1 | Build system | Apache-2.0 / Gradle |
| Kotlin | 2.1.10 | Android language/compiler | Apache-2.0 / JetBrains |
| Compose BOM | 2025.02.00 | UI dependency alignment | Apache-2.0 / AndroidX |
| Room | 2.7.0 | Local database | Apache-2.0 / AndroidX |
| KSP | 2.1.10-1.0.31 | Room code generation | Apache-2.0 / Google |
| DataStore | 1.1.4 | Settings persistence | Apache-2.0 / AndroidX |
| Navigation Compose | 2.8.8 | Navigation | Apache-2.0 / AndroidX |
| Lifecycle | 2.8.7 | Lifecycle-aware state | Apache-2.0 / AndroidX |
| JNA | 5.16.0 | UniFFI Kotlin native binding runtime | Dual-licensed; preserve the selected artifact's notices |
| UniFFI | 0.29.5 | Kotlin/Rust bridge | MPL-2.0 / Mozilla |
| cargo-ndk | 4.1.2 | Build Rust native libraries for Android ABIs | MIT OR Apache-2.0 |
| thiserror | 2.0 | Typed Rust errors | MIT OR Apache-2.0 |
| JUnit | 4.13.2 | Unit tests | EPL-1.0 |
| Robolectric | 4.14.1 | Android JVM tests | MIT |
| AndroidX Test | 1.6.1 / 1.2.1 / 1.6.2 | Test runtime | Apache-2.0 |

## Compatibility review

- Android CI previously built the starter app with AGP 8.9.1 and Gradle 8.11.1.
- Kotlin 2.1.10 and AGP 8.9.1 are outside the fully documented KGP/AGP compatibility pair. The current toolchain is retained to avoid an unnecessary broad upgrade; CI is the validation gate.
- Room 2.7.0 requires Kotlin 2.0 or newer and supports KSP2; the selected Kotlin compiler meets Room's stated minimum.
- NDK 27.0.12077973 is pinned for Rust Android target builds.
- No broad toolchain upgrade was made because the repository is still in bootstrap and compatibility is being verified through CI.
- UniFFI generated Kotlin bindings require the JNA runtime on Android. Instrumentation tests verify native library loading on the emulator.

## Known dependency correction

Initial Rust CI exposed a missing direct `thiserror` dependency in `gema-mobile-ffi`. It is now declared explicitly. No Rust dependency version change was required.

## Required before release

- Generate a complete transitive SBOM for Gradle and Cargo.
- Scan known vulnerabilities and license compatibility.
- Include third-party notices in release artifacts.
- Verify native ABI support and packaging.
- Review provider SDK/API terms independently.
