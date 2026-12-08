# Gema

**Gema** is an Android-first music application being rebuilt against the approved Metrolist Android feature-parity specification.

## Current status

Phase 0 (project bootstrap) and Phase 1 (core application foundation) are implemented on the current feature branch and undergoing CI/device validation. The current app includes a local mock music catalog, search, Room-backed library, persisted appearance settings, and a Rust/UniFFI proof of concept. Playback and real streaming providers are intentionally outside these phases.

## Project structure

- `app/` — Android application (Kotlin + Jetpack Compose)
- `rust/` — deterministic domain logic and UniFFI mobile facade
- `docs/` — implementation status and project engineering records
- `.github/workflows/` — CI

## Build

Requires JDK 17, Android SDK 35 + NDK 27.0.12077973, Gradle 8.11.1, stable Rust, and `cargo-ndk` 4.1.2.

Install the Android Rust build tool once with `cargo install cargo-ndk --version 4.1.2 --locked`.

```sh
gradle :app:assembleDebug
cargo test --manifest-path rust/Cargo.toml
```

The generated debug APK is under `app/build/outputs/apk/debug/`.

## Product baseline

The supplied Metrolist reverse-engineering documentation is authoritative. The feature parity matrix is the canonical checklist. Do not silently remove or replace baseline requirements. See `docs/IMPLEMENTATION_STATUS.md`.

## Licensing

The repository's existing LICENSE currently declares MIT. This does not grant rights to copy Metrolist's GPL-3.0 code. Any direct code reuse, dependency, artwork, or protocol implementation must be reviewed against its applicable license and terms before distribution.
