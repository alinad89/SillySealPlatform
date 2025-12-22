#!/bin/bash
# Run populate_dummy_games.py in virtual environment

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_ROOT="$(dirname "$SCRIPT_DIR")"

if [ ! -d "$PROJECT_ROOT/venv" ]; then
    echo "❌ Virtual environment not found. Run ./setup_venv.sh first!"
    exit 1
fi

source "$PROJECT_ROOT/venv/bin/activate"
python3 "$SCRIPT_DIR/data-population/populate_dummy_games.py"
deactivate
