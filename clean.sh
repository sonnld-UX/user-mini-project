#!/bin/bash

set -euo pipefail

PROJECT_DIR="/Users/daison/Downloads/user-mini-project"
PORTS=(8080 5432 1025 8025)

echo "Cleaning user-mini-project processes and ports..."
echo "================================================"

# Stop Gradle daemons for this project (safe if none)
if [ -f "$PROJECT_DIR/gradlew" ]; then
  (cd "$PROJECT_DIR" && ./gradlew --stop >/dev/null 2>&1 || true)
fi

# Kill app/gradle processes related to this project
pkill -f "$PROJECT_DIR" 2>/dev/null || true
pkill -f "com.example.usermini.Application" 2>/dev/null || true
pkill -f "gradle.*user-mini-project" 2>/dev/null || true

# Stop docker compose services for this project
if [ -f "$PROJECT_DIR/docker-compose.yml" ]; then
  (cd "$PROJECT_DIR" && docker compose down >/dev/null 2>&1 || true)
fi

# Force free common ports
for port in "${PORTS[@]}"; do
  pids=$(lsof -ti tcp:"$port" 2>/dev/null || true)
  if [ -n "$pids" ]; then
    echo "Killing PID(s) on port $port: $pids"
    kill -9 $pids 2>/dev/null || true
  fi
done

echo ""
echo "Remaining listeners on target ports:"
lsof -nP -iTCP -sTCP:LISTEN | rg "8080|5432|1025|8025" || echo "  (none)"
echo ""
echo "Done."
