#!/bin/bash

set -euo pipefail

PROJECT_DIR="/Users/daison/Downloads/user-mini-project"

echo "Starting user-mini-project..."
echo "============================="

cd "$PROJECT_DIR"

echo "[1/2] Starting Docker services (PostgreSQL + Mailpit)..."
docker compose up -d

echo "[2/2] Starting Micronaut app..."
echo "App URL:      http://localhost:8080/users"
echo "Mailpit URL:  http://localhost:8025"
echo ""
echo "Press Ctrl+C to stop the app."
echo "To stop Docker services, run: docker compose down"
echo ""

./gradlew run
