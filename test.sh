#!/usr/bin/env bash
set -euo pipefail
export LC_ALL=C.UTF-8

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$ROOT_DIR"

OUTPUT="target/test-output.txt"
LOG="logs/system-out.txt"
JAR="target/conditional-operators-1.0.0.jar"

rm -f "$OUTPUT" "$LOG"
mvn -q clean package

printf '%s\n' \
  1 1 -3 2 \
  2 2 -4 \
  3 42 \
  4 4 \
  5 2 \
  0 \
  | java -jar "$JAR" > "$OUTPUT"

check() {
  local expected="$1"
  local file="$2"

  if ! grep -Fq "$expected" "$file"; then
    echo "Тест не пройдено: не знайдено '$expected' у $file" >&2
    exit 1
  fi
}

check "Дискримінант = 1.000000" "$OUTPUT"
check "x1 = 1.000000" "$OUTPUT"
check "x2 = 2.000000" "$OUTPUT"
check "Точка знаходиться у IV квадранті." "$OUTPUT"
check "Число є двозначним і парним." "$OUTPUT"
check "f(x) = -2.613706" "$OUTPUT"
check "Кількість днів: 28" "$OUTPUT"

check "Дискримінант = 1.000000" "$LOG"
check "Точка знаходиться у IV квадранті." "$LOG"
check "Кількість днів: 28" "$LOG"

echo "Усі тести пройдено."
echo "Консольний вивід: $OUTPUT"
echo "Запис System.out: $LOG"
