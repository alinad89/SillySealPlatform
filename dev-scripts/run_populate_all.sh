#!/bin/bash
# Run all population scripts in virtual environment

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_ROOT="$(dirname "$SCRIPT_DIR")"

if [ ! -d "$PROJECT_ROOT/venv" ]; then
    echo "❌ Virtual environment not found. Run ./setup_venv.sh first!"
    exit 1
fi

echo "============================================================"
echo "🚀 Silly Seal Platform - Complete Data Population"
echo "============================================================"
echo ""

source "$PROJECT_ROOT/venv/bin/activate"

# Step 1: Populate games
echo "🎮 Step 1/3: Creating dummy games..."
echo "------------------------------------------------------------"
python3 "$SCRIPT_DIR/data-population/populate_dummy_games.py"
echo ""

# Step 2: Approve games
echo "✅ Step 2/3: Approving games (admin)..."
echo "------------------------------------------------------------"
python3 "$SCRIPT_DIR/data-population/approve_games.py"
echo ""

# Step 3: Create users and friends
echo "👥 Step 3/3: Creating dummy users and friend connections..."
echo "------------------------------------------------------------"
python3 "$SCRIPT_DIR/data-population/populate_dummy_users.py"
echo ""

deactivate

echo "============================================================"
echo "🎉 Complete! Your platform is now fully populated!"
echo "============================================================"
echo ""
echo "📊 What was created:"
echo "   • 10 games (with thumbnails and covers)"
echo "   • All games approved and online"
echo "   • 10 player accounts"
echo "   • Friend connections between users"
echo ""
echo "🔐 Login credentials:"
echo "   Developer: developer/developer"
echo "   Admin:     admin/admin"
echo "   Players:   (username)/player123"
echo ""
echo "Happy testing! 🎮"
echo ""
