#!/usr/bin/env python3
"""
Script to approve all pending games on the Silly Seal Platform.
This script should be run by an admin user.
"""

import requests
import json

# Configuration
KEYCLOAK_URL = "http://localhost:8180"
KEYCLOAK_REALM = "sillyseal"
KEYCLOAK_CLIENT_ID = "spring-admin"
KEYCLOAK_CLIENT_SECRET = "gllZiNdW8bAT03SdVgc2Yy7zbGYH7TQY"
API_BASE_URL = "http://localhost:8082/api"


def get_admin_token(username="admin", password="admin"):
    """
    Get JWT token for an admin user from Keycloak.
    Note: You need to create this user in Keycloak first with the 'admin' role.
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


def get_all_games(token):
    """Get all games from the platform."""
    url = f"{API_BASE_URL}/games"
    headers = {"Authorization": f"Bearer {token}"}

    try:
        response = requests.get(url, headers=headers)
        if response.status_code == 200:
            return response.json()
        elif response.status_code == 204:
            return []
        else:
            print(f"⚠️ Unexpected response: {response.status_code}")
            return []
    except Exception as e:
        print(f"❌ Failed to get games: {e}")
        return []


def mark_game_online(token, game_id, game_name):
    """Mark a game as online (approved)."""
    url = f"{API_BASE_URL}/games/{game_id}/status"
    headers = {
        "Authorization": f"Bearer {token}",
        "Content-Type": "application/json"
    }
    data = {"action": "MARK_ONLINE"}

    try:
        response = requests.patch(url, headers=headers, json=data)
        if response.status_code == 204:
            print(f"   ✅ Approved: {game_name}")
            return True
        else:
            print(f"   ⚠️  Failed to approve {game_name}: {response.status_code}")
            return False
    except Exception as e:
        print(f"   ❌ Error approving {game_name}: {e}")
        return False


def main():
    """Main function to approve all pending games."""
    print("=" * 60)
    print("✅ Silly Seal Platform - Game Approval Tool")
    print("=" * 60)
    print()

    # Get authentication token
    print("🔐 Authenticating as admin...")
    token = get_admin_token()

    if not token:
        print()
        print("❌ Failed to authenticate!")
        print()
        print("Please ensure:")
        print("1. Keycloak is running on http://localhost:8180")
        print("2. You have a user with username/password: admin/admin")
        print("3. The user has the 'admin' role assigned")
        print()
        return

    print("✅ Authentication successful!")
    print()

    # Get all games
    print("📋 Fetching games...")
    games = get_all_games(token)

    if not games:
        print("ℹ️  No games found.")
        return

    print(f"Found {len(games)} game(s)")
    print()

    # Approve all games
    print("🚀 Approving games...")
    approved_count = 0

    for game in games:
        game_id = game.get("id")
        game_name = game.get("name", "Unknown")

        if mark_game_online(token, game_id, game_name):
            approved_count += 1

    print()
    print("=" * 60)
    print(f"✅ Approved {approved_count}/{len(games)} games!")
    print("=" * 60)
    print()
    print("All games are now available on the platform! 🎉")
    print()


if __name__ == "__main__":
    main()
