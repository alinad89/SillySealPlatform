#!/bin/bash
# Setup script for creating a virtual environment and installing dependencies

set -e

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_ROOT="$(dirname "$SCRIPT_DIR")"

echo "============================================================"
echo "🐍 Setting up Python Virtual Environment"
echo "============================================================"
echo ""

# Check if Python 3 is installed
if ! command -v python3 &> /dev/null; then
    echo "❌ Python 3 is not installed. Please install it first:"
    echo "   sudo apt install python3 python3-full python3-venv"
    exit 1
fi

# Check if venv module is available
if ! python3 -c "import venv" &> /dev/null; then
    echo "❌ python3-venv is not installed. Installing..."
    echo "   Please run: sudo apt install python3-venv python3-full"
    exit 1
fi

# Create virtual environment if it doesn't exist
if [ ! -d "$PROJECT_ROOT/venv" ]; then
    echo "📦 Creating virtual environment..."
    python3 -m venv "$PROJECT_ROOT/venv"
    echo "✅ Virtual environment created!"
else
    echo "✅ Virtual environment already exists!"
fi
echo ""

# Activate virtual environment and install dependencies
echo "📥 Installing dependencies..."
source "$PROJECT_ROOT/venv/bin/activate"
pip install --upgrade pip
pip install -r "$SCRIPT_DIR/data-population/requirements.txt"
echo "✅ Dependencies installed!"
echo ""

echo "============================================================"
echo "✅ Setup Complete!"
echo "============================================================"
echo ""
echo "To use the scripts, you have two options:"
echo ""
echo "Option 1 - Use the helper scripts (Recommended):"
echo "   ./run_populate_games.sh"
echo "   ./run_approve_games.sh"
echo "   ./run_populate_users.sh"
echo "   ./run_populate_all.sh"
echo ""
echo "Option 2 - Activate the virtual environment manually:"
echo "   source venv/bin/activate"
echo "   python3 populate_dummy_games.py"
echo "   python3 approve_games.py"
echo "   python3 populate_dummy_users.py"
echo "   deactivate  # when done"
echo ""
