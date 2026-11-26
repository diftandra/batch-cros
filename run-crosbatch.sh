#!/usr/bin/env bash
set -euo pipefail

# Usage:
#   ./run-crosbatch.sh                         # defaults to 'dev' profile (or $CROSBATCH_ENV)
#   ./run-crosbatch.sh dev                     # uses bundled application-dev.yml
#   ./run-crosbatch.sh uat                     # uses bundled application-uat.yml
#   ./run-crosbatch.sh prod                    # uses bundled application-prod.yml
#   ./run-crosbatch.sh /path/to/prod.yml       # uses external YAML config file
#   ./run-crosbatch.sh prod /path/to/prod.yml  # uses 'prod' profile + external YAML override
#   ./run-crosbatch.sh prod --crosbatch.recover-stale-executions=true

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

SPRING_ARGS=()
PROFILE="${CROSBATCH_ENV:-dev}"

# Optional 1st argument: profile name (dev|uat|prod) or external .yml/.yaml config path
if [[ $# -gt 0 ]]; then
    case "$1" in
        dev|uat|prod)
            PROFILE="$1"
            shift
            ;;
        *.yml|*.yaml)
            if [[ ! -f "$1" ]]; then
                echo "ERROR: Config file not found: $1" >&2
                exit 1
            fi
            SPRING_ARGS+=("--spring.config.additional-location=file:$1")
            PROFILE=""
            shift
            ;;
    esac
fi

# Optional 2nd argument after profile: external .yml/.yaml override file
if [[ $# -gt 0 && ( "$1" == *.yml || "$1" == *.yaml ) ]]; then
    if [[ ! -f "$1" ]]; then
        echo "ERROR: Config file not found: $1" >&2
        exit 1
    fi
    SPRING_ARGS+=("--spring.config.additional-location=file:$1")
    shift
fi

if [[ -n "$PROFILE" ]]; then
    SPRING_ARGS+=("--spring.profiles.active=$PROFILE")
fi

JAVA_OPTS="${JAVA_OPTS:--Xmx1g}"

# Runs CrosbatchApplication.main() in CLI batch mode:
# loads all matching CROS files from input-dir, moves them to backup-dir,
# and exits with 0 (COMPLETED) or 1 (FAILED).
exec java $JAVA_OPTS -jar "$JAR_FILE" "${SPRING_ARGS[@]}" "$@"
