#!/usr/bin/env bash
set -euo pipefail

export PATH="$HOME/.maestro/bin:$PATH"

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
SITE_DIR="$ROOT_DIR/site/.kobweb/site"
INDEX_FILE="$SITE_DIR/index.html"
PORT="${MAESTRO_PORT:-8089}"
BASE_URL="http://127.0.0.1:${PORT}/andres-diaz/"

if [[ ! -f "$INDEX_FILE" ]]; then
  echo "ERROR: $INDEX_FILE not found. Run ./gradlew :site:kobwebExport -PkobwebExportLayout=STATIC first."
  exit 1
fi

INDEX_SIZE=$(wc -c < "$INDEX_FILE" | tr -d ' ')
if [[ "$INDEX_SIZE" -le 500 ]]; then
  echo "ERROR: $INDEX_FILE is too small (${INDEX_SIZE} bytes). Expected rendered Kobweb static snapshot."
  exit 1
fi

SERIAL="${ANDROID_SERIAL:-$(adb devices | awk 'NR>1 && $2=="device" {print $1; exit}')}"
if [[ -z "$SERIAL" ]]; then
  echo "ERROR: No connected Android device or running emulator found in 'adb devices'."
  exit 1
fi

TMP_DIR="$(mktemp -d)"
SERVER_PID=""

cleanup() {
  adb -s "$SERIAL" reverse --remove "tcp:$PORT" >/dev/null 2>&1 || true
  if [[ -n "$SERVER_PID" ]]; then
    kill "$SERVER_PID" >/dev/null 2>&1 || true
  fi
  rm -rf "$TMP_DIR"
}
trap cleanup EXIT

ln -s "$SITE_DIR" "$TMP_DIR/andres-diaz"

python3 -m http.server "$PORT" --bind 127.0.0.1 --directory "$TMP_DIR" >/dev/null 2>&1 &
SERVER_PID=$!

for _ in $(seq 1 30); do
  if curl -fsS "$BASE_URL" >/dev/null 2>&1; then
    break
  fi
  sleep 0.5
done

if ! curl -fsS "$BASE_URL" >/dev/null 2>&1; then
  echo "ERROR: Static server failed to respond at $BASE_URL"
  exit 1
fi

adb -s "$SERIAL" reverse "tcp:$PORT" "tcp:$PORT"
adb -s "$SERIAL" shell am force-stop dev.mobile.maestro >/dev/null 2>&1 || true
adb -s "$SERIAL" shell am force-stop dev.mobile.maestro.test >/dev/null 2>&1 || true

echo "=== Running Maestro Android Chrome Smoke on $SERIAL ==="
maestro test --device "$SERIAL" -e "BASE_URL=$BASE_URL" "$ROOT_DIR/.maestro/android/chrome_smoke.yaml"
