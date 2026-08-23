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

TMP_DIR="$(mktemp -d)"
SERVER_PID=""

cleanup() {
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

mkdir -p "$ROOT_DIR/build/maestro-web/desktop" "$ROOT_DIR/build/maestro-web/mobile"

echo "=== Running Maestro Web Desktop (1440x900) ==="
maestro test --headless --screen-size 1440x900 --include-tags desktop \
  --test-output-dir "$ROOT_DIR/build/maestro-web/desktop" \
  -e "BASE_URL=$BASE_URL" "$ROOT_DIR/.maestro/web"

echo "=== Running Maestro Web Mobile (390x844) ==="
maestro test --headless --screen-size 390x844 --include-tags mobile \
  --test-output-dir "$ROOT_DIR/build/maestro-web/mobile" \
  -e "BASE_URL=$BASE_URL" "$ROOT_DIR/.maestro/web"
