# Gema

**Gema** is an Android-first music application being rebuilt against the approved Metrolist Android feature-parity specification.

## Current status

The repository is at **Phase 0 — Project bootstrap**. The Android Compose shell, initial Rust workspace, UniFFI facade scaffold, and CI workflow are being established. Playback, streaming providers, downloads, and feature parity are not yet implemented.

## Project structure

- `app/` — Android application (Kotlin + Jetpack Compose)
- `rust/` — deterministic domain logic and UniFFI mobile facade
- `docs/` — implementation status and project engineering records
- `.github/workflows/` — CI

## Build

Requires JDK 17, Android SDK 35, Gradle 8.11.1, and stable Rust.

```sh
gradle :app:assembleDebug
cargo test --manifest-path rust/Cargo.toml
```

The generated debug APK is under `app/build/outputs/apk/debug/`.

## Product baseline

The supplied Metrolist reverse-engineering documentation is authoritative. The feature parity matrix is the canonical checklist. Do not silently remove or replace baseline requirements. See `docs/IMPLEMENTATION_STATUS.md`.

## Licensing

The repository's existing LICENSE currently declares MIT. This does not grant rights to copy Metrolist's GPL-3.0 code. Any direct code reuse, dependency, artwork, or protocol implementation must be reviewed against its applicable license and terms before distribution.
