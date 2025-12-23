#!/usr/bin/env python3
"""
Script to populate the Silly Seal Platform with dummy games for testing.
"""

import requests
import json
from io import BytesIO
from PIL import Image, ImageDraw, ImageFont
import random

# Configuration
KEYCLOAK_URL = "http://localhost:8180"
KEYCLOAK_REALM = "sillyseal"
KEYCLOAK_CLIENT_ID = "spring-admin"
KEYCLOAK_CLIENT_SECRET = "gllZiNdW8bAT03SdVgc2Yy7zbGYH7TQY"
API_BASE_URL = "http://localhost:8082/api"

# Dummy game data
DUMMY_GAMES = [
    {
        "name": "Chess Master",
        "key": "chess-master",
        "description": "A classic chess game with AI opponents. Master the ancient game of strategy and become a grandmaster!",
        "shortDescription": "Classic chess with AI",
        "rules": "Standard chess rules apply. Capture the opponent's king to win. Each piece has unique movement patterns.",
        "tags": ["STRATEGY", "BOARD", "MULTIPLAYER"],
        "version": "1.0.0",
        "url": "https://www.chess.com/play/computer",
        "color": "#8B4513"
    },
    {
        "name": "Tic Tac Toe Arena",
        "key": "tic-tac-toe",
        "description": "The timeless classic brought to life! Play against friends or challenge our intelligent AI. Features beautiful animations and sound effects.",
        "shortDescription": "Classic Tic Tac Toe game",
        "rules": "Get three in a row horizontally, vertically, or diagonally to win. Players alternate turns.",
        "tags": ["CASUAL", "PUZZLE", "MULTIPLAYER"],
        "version": "2.1.0",
        "url": "https://playtictactoe.org/",
        "color": "#FF6B6B"
    },
    {
        "name": "Connect Four Champions",
        "key": "connect-four",
        "description": "Drop discs and connect four in a row! A strategic game that's easy to learn but hard to master. Compete in tournaments!",
        "shortDescription": "Connect four discs to win",
        "rules": "Players take turns dropping colored discs. First to get four in a row (horizontal, vertical, or diagonal) wins.",
        "tags": ["STRATEGY", "CASUAL", "MULTIPLAYER"],
        "version": "1.5.2",
        "url": "https://www.mathsisfun.com/games/connect4.html",
        "color": "#4ECDC4"
    },
    {
        "name": "Sudoku Solver Pro",
        "key": "sudoku-pro",
        "description": "Challenge your logical thinking with thousands of Sudoku puzzles! From beginner to expert levels, with hints and auto-checking.",
        "shortDescription": "Number puzzle challenge",
        "rules": "Fill the 9x9 grid so each column, row, and 3x3 box contains digits 1-9 without repetition.",
        "tags": ["PUZZLE", "BRAIN_TEASER", "SINGLEPLAYER"],
        "version": "3.0.1",
        "url": "https://sudoku.com/",
        "color": "#95E1D3"
    },
    {
        "name": "Memory Match Mania",
        "key": "memory-match",
        "description": "Test and improve your memory! Flip cards to find matching pairs. Multiple difficulty levels and themed card sets available.",
        "shortDescription": "Find matching pairs",
        "rules": "Flip two cards at a time. If they match, they stay revealed. Match all pairs to win.",
        "tags": ["BRAIN_TEASER", "CASUAL", "SINGLEPLAYER"],
        "version": "1.2.0",
        "url": "https://www.memozor.com/memory-games",
        "color": "#F38181"
    },
    {
        "name": "Checkers Royale",
        "key": "checkers",
        "description": "The classic board game of strategy and tactics! Jump over opponents' pieces to capture them. King your pieces for extra power!",
        "shortDescription": "Classic checkers game",
        "rules": "Move diagonally forward. Jump over opponent's pieces to capture them. Reach the opposite end to become a king.",
        "tags": ["STRATEGY", "BOARD", "MULTIPLAYER"],
        "version": "2.0.0",
        "url": "https://www.mathsisfun.com/games/checkers.html",
        "color": "#AA4465"
    },
    {
        "name": "2048 Deluxe",
        "key": "2048-deluxe",
        "description": "Slide numbered tiles to combine them and reach 2048! Addictive puzzle game with beautiful graphics and smooth animations.",
        "shortDescription": "Combine tiles to reach 2048",
        "rules": "Swipe to move tiles. When two tiles with the same number touch, they merge into one. Reach 2048 to win!",
        "tags": ["PUZZLE", "CASUAL", "SINGLEPLAYER"],
        "version": "1.8.0",
        "url": "https://play2048.co/",
        "color": "#EDB458"
    },
    {
        "name": "Minesweeper Extreme",
        "key": "minesweeper",
        "description": "The legendary puzzle game! Use logic to uncover safe squares while avoiding hidden mines. Multiple difficulty levels available.",
        "shortDescription": "Avoid the mines",
        "rules": "Click squares to reveal them. Numbers indicate adjacent mines. Flag suspected mines. Clear all safe squares to win.",
        "tags": ["PUZZLE", "BRAIN_TEASER", "SINGLEPLAYER"],
        "version": "2.5.0",
        "url": "https://minesweeper.online/",
        "color": "#7D5A5A"
    },
    {
        "name": "Reversi Master",
        "key": "reversi",
        "description": "Also known as Othello! Flip opponent's pieces by trapping them between yours. A minute to learn, a lifetime to master!",
        "shortDescription": "Strategic piece flipping game",
        "rules": "Place pieces to sandwich opponent's pieces between yours. Sandwiched pieces flip to your color. Most pieces wins!",
        "tags": ["STRATEGY", "BOARD", "MULTIPLAYER", "COMPETITIVE"],
        "version": "1.4.0",
        "url": "https://cardgames.io/reversi/",
        "color": "#2C3E50"
    },
    {
        "name": "Solitaire Kingdom",
        "key": "solitaire",
        "description": "The classic card game you know and love! Multiple game modes including Klondike, Spider, and FreeCell. Relax and enjoy!",
        "shortDescription": "Classic card solitaire",
        "rules": "Arrange cards in descending order, alternating colors. Build foundation piles from Ace to King by suit.",
        "tags": ["CARD_GAME", "CASUAL", "SINGLEPLAYER"],
        "version": "2.2.0",
        "url": "https://www.solitr.com/",
        "color": "#27AE60"
    }
]


def create_dummy_image(text, color, size=(400, 300), is_cover=False):
    """Create a simple dummy image with text and color."""
    if is_cover:
        size = (800, 400)

    # Create image with gradient
    img = Image.new('RGB', size, color)
    draw = ImageDraw.Draw(img)

    # Add a simple pattern
    for i in range(0, size[0], 50):
        draw.line([(i, 0), (i, size[1])], fill=adjust_brightness(color, 0.8), width=1)
    for i in range(0, size[1], 50):
        draw.line([(0, i), (size[0], i)], fill=adjust_brightness(color, 0.8), width=1)

    # Add text
    try:
        # Try to use a nice font
        font = ImageFont.truetype("/usr/share/fonts/truetype/dejavu/DejaVuSans-Bold.ttf", 40 if is_cover else 30)
    except:
        # Fallback to default font
        font = ImageFont.load_default()

    # Calculate text position (centered)
    bbox = draw.textbbox((0, 0), text, font=font)
    text_width = bbox[2] - bbox[0]
    text_height = bbox[3] - bbox[1]
    position = ((size[0] - text_width) // 2, (size[1] - text_height) // 2)

    # Draw text with shadow for better visibility
    shadow_offset = 3
    draw.text((position[0] + shadow_offset, position[1] + shadow_offset), text, fill='#000000', font=font)
    draw.text(position, text, fill='#FFFFFF', font=font)

    # Convert to bytes
    img_bytes = BytesIO()
    img.save(img_bytes, format='PNG')
    img_bytes.seek(0)

    return img_bytes


def adjust_brightness(hex_color, factor):
    """Adjust brightness of a hex color."""
    hex_color = hex_color.lstrip('#')
    r, g, b = tuple(int(hex_color[i:i+2], 16) for i in (0, 2, 4))
    r, g, b = int(r * factor), int(g * factor), int(b * factor)
    return f'#{r:02x}{g:02x}{b:02x}'


def get_developer_token(username="developer", password="developer"):
    """
    Get JWT token for a developer user from Keycloak.
    Note: You need to create this user in Keycloak first with the 'developer' role.
    """
    token_url = f"{KEYCLOAK_URL}/realms/{KEYCLOAK_REALM}/protocol/openid-connect/token"

    data = {
        "client_id": KEYCLOAK_CLIENT_ID,
        "client_secret": KEYCLOAK_CLIENT_SECRET,
        "username": username,
        "password": password,
        "grant_type": "password"
    }

    try:
        response = requests.post(token_url, data=data)
        response.raise_for_status()
        return response.json()["access_token"]
    except Exception as e:
        print(f"❌ Failed to get token: {e}")
        print(f"Response: {response.text if 'response' in locals() else 'No response'}")
        return None


def register_developer(token):
    """Register the user as a developer on the platform."""
    url = f"{API_BASE_URL}/developers"
    headers = {"Authorization": f"Bearer {token}"}

    try:
        response = requests.post(url, headers=headers)
        if response.status_code == 201:
            print("✅ Developer registered successfully")
            return True
        elif response.status_code == 409:
            print("ℹ️  Developer already registered")
            return True
        else:
            print(f"⚠️  Unexpected response: {response.status_code} - {response.text}")
            return True  # Continue anyway
    except Exception as e:
        print(f"❌ Failed to register developer: {e}")
        return False


def create_game(token, game_data):
    """Create a game on the platform."""
    url = f"{API_BASE_URL}/games"
    headers = {"Authorization": f"Bearer {token}"}

    # Create images
    thumbnail = create_dummy_image(game_data["name"], game_data["color"], is_cover=False)
    cover_image = create_dummy_image(game_data["name"], game_data["color"], is_cover=True)

    # Prepare metadata
    metadata = {
        "key": game_data["key"],
        "name": game_data["name"],
        "description": game_data["description"],
        "shortDescription": game_data["shortDescription"],
        "rules": game_data["rules"],
        "tags": game_data["tags"],
        "version": game_data["version"],
        "url": game_data["url"],
        "priceUnits": 0
    }

    # Prepare multipart form data
    files = {
        "metadata": (None, json.dumps(metadata), "application/json"),
        "thumbnail": ("thumbnail.png", thumbnail, "image/png"),
        "coverImage": ("cover.png", cover_image, "image/png")
    }

    try:
        response = requests.post(url, headers=headers, files=files)
        if response.status_code == 201:
            game_id = response.json()["id"]
            print(f"✅ Created game: {game_data['name']} (ID: {game_id})")
            return game_id
        else:
            print(f"❌ Failed to create {game_data['name']}: {response.status_code}")
            print(f"   Response: {response.text}")
            return None
    except Exception as e:
        print(f"❌ Error creating {game_data['name']}: {e}")
        return None


def mark_game_ready(token, game_id, game_name):
    """Mark a game as ready for publishing."""
    url = f"{API_BASE_URL}/games/{game_id}/status"
    headers = {
        "Authorization": f"Bearer {token}",
        "Content-Type": "application/json"
    }
    data = {"action": "MARK_READY_FOR_PUBLISHING"}

    try:
        response = requests.patch(url, headers=headers, json=data)
        if response.status_code == 204:
            print(f"   ✓ Marked {game_name} as ready for publishing")
            return True
        else:
            print(f"   ⚠ Failed to mark {game_name} as ready: {response.status_code}")
            return False
    except Exception as e:
        print(f"   ⚠ Error marking {game_name} as ready: {e}")
        return False


def main():
    """Main function to populate dummy games."""
    print("=" * 60)
    print("🎮 Silly Seal Platform - Dummy Game Populator")
    print("=" * 60)
    print()

    # Get authentication token
    print("🔐 Authenticating with Keycloak...")
    token = get_developer_token()

    if not token:
        print()
        print("❌ Failed to authenticate!")
        print()
        print("Please ensure:")
        print("1. Keycloak is running on http://localhost:8180")
        print("2. You have a user with username/password: developer/developer")
        print("3. The user has the 'developer' role assigned")
        print()
        return

    print("✅ Authentication successful!")
    print()

    # Register as developer
    print("👨‍💻 Registering developer...")
    if not register_developer(token):
        print("❌ Failed to register developer. Exiting.")
        return
    print()

    # Create games
    print("🎮 Creating dummy games...")
    print()

    created_games = []
    for game_data in DUMMY_GAMES:
        game_id = create_game(token, game_data)
        if game_id:
            created_games.append((game_id, game_data["name"]))

    print()
    print(f"✅ Successfully created {len(created_games)} games!")
    print()

    # Mark games as ready for publishing
    if created_games:
        print("📋 Marking games as ready for publishing...")
        for game_id, game_name in created_games:
            mark_game_ready(token, game_id, game_name)
        print()

    print("=" * 60)
    print("🎉 Done! Your platform now has dummy games!")
    print("=" * 60)
    print()
    print("Note: An admin user needs to approve these games by marking them as ONLINE")
    print("      before they appear on the platform for players.")
    print()


if __name__ == "__main__":
    main()
