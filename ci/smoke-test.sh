#!/usr/bin/env bash
# Проверка на настоящем сервере: скачать Paper/Folia, запустить с плагином, выполнить команды, проверить лог.
# Smoke test on a real server: download Paper/Folia, start it with the plugin, run commands, check the log.
#
# ci/smoke-test.sh <project: paper|folia> <version: 1.21.11|26.1.2|latest> <mode: single|network-database|network-redis>
set -euo pipefail

PROJECT="${1:-paper}"
VERSION="${2:-latest}"
MODE="${3:-single}"
UA="IBEconomy-CI (https://github.com/${GITHUB_REPOSITORY:-mdreval/IBEconomy})"
API="https://fill.papermc.io/v3/projects/${PROJECT}"
ROOT="$(pwd)"

fail() { echo "::error::$*"; [ -f run/server.log ] && tail -n 200 run/server.log; exit 1; }

# 1. Найти сборку сервера / find a server build
if [ "$VERSION" = "latest" ]; then
  CANDIDATES=$(curl -fsSL -H "User-Agent: $UA" "$API" | jq -r '.versions | to_entries[] | .value[]')
else
  CANDIDATES="$VERSION"
fi
URL=""
for V in $CANDIDATES; do
  BUILDS=$(curl -fsSL -H "User-Agent: $UA" "$API/versions/$V/builds" || echo '[]')
  URL=$(echo "$BUILDS" | jq -r '(map(select(.channel == "STABLE")) + .) | map(.downloads."server:default".url) | map(select(. != null)) | .[0] // empty')
  if [ -n "$URL" ]; then VERSION="$V"; break; fi
done
[ -n "$URL" ] || fail "No $PROJECT build found for $VERSION"
echo "Testing IB Economy on $PROJECT $VERSION ($MODE)"
echo "SERVER_VERSION=$PROJECT $VERSION" >> "${GITHUB_ENV:-/dev/null}"

# 2. Подготовить сервер / prepare the server
rm -rf run && mkdir -p run/plugins
curl -fsSL -H "User-Agent: $UA" -o run/server.jar "$URL"
echo "eula=true" > run/eula.txt
JAR=$(ls build/libs/IBEconomy-*.jar | grep -v -- '-sources\|-javadoc\|-plain' | head -n 1)
[ -n "$JAR" ] || fail "Plugin jar not found in build/libs"
cp "$JAR" run/plugins/
mkdir -p run/plugins/IBEconomy
if [ "$MODE" != "single" ]; then
  python3 ci/network-config.py src/main/resources/config.yml run/plugins/IBEconomy/config.yml "${MODE#network-}"
else
  cp src/main/resources/config.yml run/plugins/IBEconomy/config.yml
fi
# Все функции 1.1 включены, чтобы проверить их запуск / every 1.1 feature on to check that it starts
python3 ci/enable-features.py run/plugins/IBEconomy/config.yml

# 3. Запустить / start
cd run
mkfifo console
java -Xms1G -Xmx2G -jar server.jar --nogui < console > server.log 2>&1 &
PID=$!
exec 3>console
for i in $(seq 1 600); do
  if grep -q 'Done (' server.log; then break; fi
  if ! kill -0 "$PID" 2>/dev/null; then cd "$ROOT"; fail "The server stopped before it finished starting"; fi
  sleep 1
done
grep -q 'Done (' server.log || { cd "$ROOT"; fail "The server did not start in 10 minutes"; }

# 4. Команды плагина из консоли / plugin commands from the console
for command in "ibeconomy info" "ibeconomy currencies" "ibeconomy groups" "ibeconomy backup" "eco give CiPlayer 10" \
    "eco history CiPlayer" "eco stats 7" "eco undo 1" "treasury" "treasury give CiPlayer 1" "lottery draw" "loan info CiPlayer" \
    "ibeconomy reload" "ibeconomy info" "eco stats" "ibeconomy update" "toprewards" "treasury add 100" "privat"; do
  echo "$command" >&3
  sleep 2
done
sleep 12
echo "stop" >&3
for i in $(seq 1 120); do kill -0 "$PID" 2>/dev/null || break; sleep 1; done
kill -9 "$PID" 2>/dev/null || true
exec 3>&-
cd "$ROOT"

# 5. Проверки / checks
# 1.2.1: при запуске логотип в рамке со строкой «started in N ms» (startup-banner) / 1.2.1: the startup logo has "started in N ms"
grep -qE 'IB Economy .* enabled|started in [0-9]+ ms' run/server.log || fail "IB Economy did not enable"
if grep -nE "Error occurred while (enabling|disabling) IBEconomy|Could not load 'plugins/IBEconomy|at com\.igrobar\.ibeconomy|(ERROR|SEVERE)\]: \[IBEconomy\]" run/server.log; then
  fail "IB Economy logged errors"
fi
grep -q 'Backup saved' run/server.log || fail "/ibeconomy backup did not answer"
grep -qE 'Economy statistics|Статистика экономики' run/server.log || fail "/eco stats did not answer"
grep -qE 'Server treasury|Казна сервера' run/server.log || fail "/treasury did not answer"
grep -qE 'You have the latest version|A new version of IB Economy|Could not check for updates' run/server.log || fail "/ibeconomy update did not answer"
if grep -q 'Unknown command' run/server.log; then grep -n 'Unknown command' run/server.log; fail "A 1.1 command was not registered"; fi
if [ "$MODE" != "single" ]; then
  grep -q 'Network mode is on' run/server.log || fail "Network mode did not start"
fi
echo "OK: IB Economy works on $PROJECT $VERSION ($MODE)"
