#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

# Locate the executable Spring Boot JAR (supports both project repo and deployed directory).
if [[ -n "${CROSBATCH_JAR:-}" ]]; then
    JAR_FILE="$CROSBATCH_JAR"
elif [[ -f "$SCRIPT_DIR/target/crosbatch.jar" ]]; then
    JAR_FILE="$SCRIPT_DIR/target/crosbatch.jar"
else
    JAR_FILE="$SCRIPT_DIR/crosbatch.jar"
fi

if [[ ! -f "$JAR_FILE" ]]; then
    echo "ERROR: JAR file not found at $JAR_FILE" >&2
    echo "Build it first with: ./mvnw clean package" >&2
    exit 1
fi

# Database configuration (override via environment variables or external application.yml)
export CROSBATCH_DB_URL="${CROSBATCH_DB_URL:-jdbc:postgresql://localhost:5432/cros?reWriteBatchedInserts=true}"
export CROSBATCH_DB_USERNAME="${CROSBATCH_DB_USERNAME:-cros}"
export CROSBATCH_DB_PASSWORD="${CROSBATCH_DB_PASSWORD:-}"
export CROSBATCH_DB_SCHEMA="${CROSBATCH_DB_SCHEMA:-public}"
export CROSBATCH_DDL_AUTO="${CROSBATCH_DDL_AUTO:-update}"

# Directories & logging
export CROSBATCH_INPUT_DIR="${CROSBATCH_INPUT_DIR:-$SCRIPT_DIR/data/input}"
export CROSBATCH_BACKUP_DIR="${CROSBATCH_BACKUP_DIR:-$SCRIPT_DIR/data/backup}"
export CROSBATCH_LOG_FILE="${CROSBATCH_LOG_FILE:-$SCRIPT_DIR/logs/crosbatch.log}"

JAVA_OPTS="${JAVA_OPTS:--Xmx1g}"

# Runs CrosbatchApplication.main() in CLI batch mode:
# loads all matching CROS files from CROSBATCH_INPUT_DIR, moves them to backup,
# and exits with 0 (COMPLETED) or 1 (FAILED).
exec java $JAVA_OPTS -jar "$JAR_FILE" "$@"
