#!/usr/bin/env bash
set -euo pipefail

APP_ID="com.alondra.proyectofinalcarlosd"
MAIN_ACTIVITY=".ui.LoginActivity"
AVD_NAME="${AVD_NAME:-Alondra_Light_API_35}"
SDK_ROOT="${ANDROID_HOME:-$HOME/Library/Android/sdk}"
JAVA17_HOME="${JAVA_HOME:-/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home}"
REPO_ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
BUILD_ROOT="${TMPDIR:-/tmp}alondra_1_android_build"

log() {
  printf '\n==> %s\n' "$1"
}

require_file() {
  if [ ! -e "$1" ]; then
    printf 'Missing required path: %s\n' "$1" >&2
    exit 1
  fi
}

require_command() {
  if ! command -v "$1" >/dev/null 2>&1; then
    printf 'Missing required command: %s\n' "$1" >&2
    exit 1
  fi
}

export ANDROID_HOME="$SDK_ROOT"
export ANDROID_SDK_ROOT="$SDK_ROOT"
export JAVA_HOME="$JAVA17_HOME"
export PATH="$ANDROID_HOME/platform-tools:$ANDROID_HOME/emulator:$ANDROID_HOME/cmdline-tools/latest/bin:$JAVA_HOME/bin:$PATH"

require_file "$JAVA_HOME/bin/java"
require_file "$ANDROID_HOME/platform-tools/adb"
require_file "$ANDROID_HOME/emulator/emulator"
require_file "$ANDROID_HOME/cmdline-tools/latest/bin/avdmanager"
require_command rsync

GRADLE_CMD="gradle"
if ! command -v gradle >/dev/null 2>&1; then
  if [ -x "$REPO_ROOT/gradlew" ]; then
    GRADLE_CMD="./gradlew"
  else
    printf 'Missing Gradle. Install Android Studio/Gradle or run from Android Studio first.\n' >&2
    exit 1
  fi
fi

log "Cleaning AppleDouble files from external-volume workspace"
find "$REPO_ROOT" -name '._*' -delete

log "Creating clean APFS build mirror"
rm -rf "$BUILD_ROOT"
mkdir -p "$BUILD_ROOT"
rsync -a --delete \
  --exclude='.git/' \
  --exclude='.gradle/' \
  --exclude='build/' \
  --exclude='app/build/' \
  --exclude='TODO_NOTES.md' \
  --exclude='._*' \
  "$REPO_ROOT/" "$BUILD_ROOT/"
printf 'sdk.dir=%s\n' "$ANDROID_HOME" > "$BUILD_ROOT/local.properties"

log "Building debug APK"
(
  cd "$BUILD_ROOT"
  "$GRADLE_CMD" assembleDebug --no-daemon
)

if ! "$ANDROID_HOME/cmdline-tools/latest/bin/avdmanager" list avd | grep -q "Name: $AVD_NAME"; then
  log "Creating lightweight Android emulator"
  printf 'no\n' | "$ANDROID_HOME/cmdline-tools/latest/bin/avdmanager" create avd \
    -n "$AVD_NAME" \
    -k "system-images;android-35;google_apis;arm64-v8a" \
    -d pixel
  {
    printf '\nhw.ramSize=1024\n'
    printf 'hw.gpu.enabled=yes\n'
    printf 'hw.gpu.mode=swiftshader_indirect\n'
  } >> "$HOME/.android/avd/$AVD_NAME.avd/config.ini"
fi

if ! adb devices | awk 'NR > 1 && $2 == "device" { found = 1 } END { exit !found }'; then
  log "Starting Android emulator"
  nohup "$ANDROID_HOME/emulator/emulator" \
    -avd "$AVD_NAME" \
    -no-snapshot-load \
    -no-boot-anim \
    -memory 1024 \
    -gpu swiftshader_indirect \
    > /tmp/alondra_android_emulator.log 2>&1 &
fi

log "Waiting for emulator boot"
for _ in $(seq 1 120); do
  boot_state="$(adb shell getprop sys.boot_completed 2>/dev/null | tr -d '\r' || true)"
  if [ "$boot_state" = "1" ]; then
    break
  fi
  sleep 2
done

if [ "${boot_state:-}" != "1" ]; then
  printf 'Emulator did not boot in time. See /tmp/alondra_android_emulator.log\n' >&2
  exit 1
fi

log "Installing and launching app"
adb install -r "$BUILD_ROOT/app/build/outputs/apk/debug/app-debug.apk"
adb shell am start -n "$APP_ID/$MAIN_ACTIVITY"

cat <<'DONE'

App is running.

Test logins:
  admin / admin123
  demo  / demo123

Expected first Inventory screen state:
  Inventory records: 3

Save one item and the count should increase.
DONE
