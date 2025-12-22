#!/bin/bash
# Complete population script for Silly Seal Platform
# This script runs all population scripts in the correct order

set -e  # Exit on any error

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

echo "============================================================"
echo "🚀 Silly Seal Platform - Complete Data Population"
echo "============================================================"
echo ""

# Check if Python is installed
if ! command -v python3 &> /dev/null; then
    echo "❌ Python 3 is not installed. Please install Python 3.7 or higher."
    exit 1
fi

# Check if dependencies are installed
echo "📦 Checking dependencies..."
if ! python3 -c "import requests, PIL" &> /dev/null; then
    echo "⚠️  Dependencies not installed. Installing..."
    pip install -r "$SCRIPT_DIR/data-population/requirements.txt"
    echo "✅ Dependencies installed!"
else
    echo "✅ Dependencies already installed!"
fi
echo ""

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
