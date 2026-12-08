#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT_DIR"

: "${ANDROID_NDK_HOME:?ANDROID_NDK_HOME must point to the installed Android NDK}"
command -v cargo-ndk >/dev/null 2>&1 || {
  echo "cargo-ndk is required. Install with: cargo install cargo-ndk" >&2
  exit 1
}

cargo ndk -t arm64-v8a -t armeabi-v7a -t x86_64 -o app/src/main/jniLibs build \
  --manifest-path rust/crates/mobile_ffi/Cargo.toml --release

cargo run --manifest-path rust/Cargo.toml -p gema-uniffi-bindgen -- generate \
  --library rust/target/aarch64-linux-android/release/libgema_mobile_ffi.so \
  --language kotlin \
  --out-dir app/build/generated/source/uniffi/main
