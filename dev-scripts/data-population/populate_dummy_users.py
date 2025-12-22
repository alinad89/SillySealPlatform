#!/usr/bin/env python3
"""
Script to create dummy users/players on the Silly Seal Platform for testing social features.
"""

import requests
import json
import time

# Configuration
KEYCLOAK_URL = "http://localhost:8180"
KEYCLOAK_REALM = "sillyseal"
KEYCLOAK_CLIENT_ID = "spring-admin"
KEYCLOAK_CLIENT_SECRET = "gllZiNdW8bAT03SdVgc2Yy7zbGYH7TQY"
KEYCLOAK_ADMIN_USERNAME = "admin"
KEYCLOAK_ADMIN_PASSWORD = "admin"
API_BASE_URL = "http://localhost:8082/api"

# Dummy users data
DUMMY_USERS = [
    {
        "username": "alice_wonder",
        "email": "alice@example.com",
        "firstName": "Alice",
        "lastName": "Wonder",
        "password": "player123"
    },
    {
        "username": "bob_builder",
        "email": "bob@example.com",
        "firstName": "Bob",
        "lastName": "Builder",
        "password": "player123"
    },
    {
        "username": "charlie_brown",
        "email": "charlie@example.com",
        "firstName": "Charlie",
        "lastName": "Brown",
        "password": "player123"
    },
    {
        "username": "diana_prince",
        "email": "diana@example.com",
        "firstName": "Diana",
        "lastName": "Prince",
        "password": "player123"
    },
    {
        "username": "ethan_hunt",
        "email": "ethan@example.com",
        "firstName": "Ethan",
        "lastName": "Hunt",
        "password": "player123"
    },
    {
        "username": "fiona_apple",
        "email": "fiona@example.com",
        "firstName": "Fiona",
        "lastName": "Apple",
        "password": "player123"
    },
    {
        "username": "george_lucas",
        "email": "george@example.com",
        "firstName": "George",
        "lastName": "Lucas",
        "password": "player123"
    },
    {
        "username": "hannah_montana",
        "email": "hannah@example.com",
        "firstName": "Hannah",
        "lastName": "Montana",
        "password": "player123"
    },
    {
        "username": "ivan_terrible",
        "email": "ivan@example.com",
        "firstName": "Ivan",
        "lastName": "Terrible",
        "password": "player123"
    },
    {
        "username": "jane_doe",
        "email": "jane@example.com",
        "firstName": "Jane",
        "lastName": "Doe",
        "password": "player123"
    }
]

# Friend connections (who sends friend requests to whom)
FRIEND_CONNECTIONS = [
    ("alice_wonder", "bob_builder"),
    ("alice_wonder", "charlie_brown"),
    ("alice_wonder", "diana_prince"),
    ("bob_builder", "charlie_brown"),
    ("bob_builder", "ethan_hunt"),
    ("charlie_brown", "diana_prince"),
    ("diana_prince", "ethan_hunt"),
    ("ethan_hunt", "fiona_apple"),
    ("fiona_apple", "george_lucas"),
    ("george_lucas", "hannah_montana"),
    ("hannah_montana", "ivan_terrible"),
    ("ivan_terrible", "jane_doe"),
    ("jane_doe", "alice_wonder"),
]


def get_keycloak_admin_token():
    """Get admin token for Keycloak Admin API."""
    token_url = f"{KEYCLOAK_URL}/realms/master/protocol/openid-connect/token"

    data = {
        "client_id": "admin-cli",
        "username": KEYCLOAK_ADMIN_USERNAME,
        "password": KEYCLOAK_ADMIN_PASSWORD,
        "grant_type": "password"
    }

    try:
        response = requests.post(token_url, data=data)
        response.raise_for_status()
        return response.json()["access_token"]
    except Exception as e:
        print(f"❌ Failed to get admin token: {e}")
        return None


def get_player_role_id(admin_token):
    """Get the ID of the 'player' role from Keycloak."""
    url = f"{KEYCLOAK_URL}/admin/realms/{KEYCLOAK_REALM}/roles/player"
    headers = {"Authorization": f"Bearer {admin_token}"}

    try:
        response = requests.get(url, headers=headers)
        if response.status_code == 200:
            return response.json()["id"]
        else:
            print(f"⚠️  Could not find 'player' role. Creating it...")
            # Try to create the role
            create_url = f"{KEYCLOAK_URL}/admin/realms/{KEYCLOAK_REALM}/roles"
            create_data = {"name": "player", "description": "Player role"}
            create_response = requests.post(create_url, headers=headers, json=create_data)
            if create_response.status_code == 201:
                # Get the role ID again
                response = requests.get(url, headers=headers)
                return response.json()["id"]
            return None
    except Exception as e:
        print(f"❌ Error getting player role: {e}")
        return None


def create_keycloak_user(admin_token, user_data):
    """Create a user in Keycloak."""
    url = f"{KEYCLOAK_URL}/admin/realms/{KEYCLOAK_REALM}/users"
    headers = {
        "Authorization": f"Bearer {admin_token}",
        "Content-Type": "application/json"
    }

    payload = {
        "username": user_data["username"],
        "email": user_data["email"],
        "firstName": user_data["firstName"],
        "lastName": user_data["lastName"],
        "enabled": True,
        "emailVerified": True,
        "credentials": [{
            "type": "password",
            "value": user_data["password"],
            "temporary": False
        }]
    }

    try:
        response = requests.post(url, headers=headers, json=payload)
        if response.status_code == 201:
            # Get user ID from Location header
            location = response.headers.get("Location")
            user_id = location.split("/")[-1] if location else None
            return user_id
        elif response.status_code == 409:
            print(f"   ℹ️  User {user_data['username']} already exists")
            # Get existing user ID
            return get_user_id_by_username(admin_token, user_data["username"])
        else:
            print(f"   ❌ Failed to create user: {response.status_code} - {response.text}")
            return None
    except Exception as e:
        print(f"   ❌ Error creating user: {e}")
        return None


def get_user_id_by_username(admin_token, username):
    """Get user ID by username."""
    url = f"{KEYCLOAK_URL}/admin/realms/{KEYCLOAK_REALM}/users?username={username}"
    headers = {"Authorization": f"Bearer {admin_token}"}

    try:
        response = requests.get(url, headers=headers)
        if response.status_code == 200:
            users = response.json()
            if users:
                return users[0]["id"]
        return None
    except Exception as e:
        print(f"   ❌ Error getting user ID: {e}")
        return None


def assign_role_to_user(admin_token, user_id, role_name="player"):
    """Assign a role to a user in Keycloak."""
    # Get role details
    role_url = f"{KEYCLOAK_URL}/admin/realms/{KEYCLOAK_REALM}/roles/{role_name}"
    headers = {"Authorization": f"Bearer {admin_token}"}

    try:
        role_response = requests.get(role_url, headers=headers)
        if role_response.status_code != 200:
            return False

        role_data = role_response.json()

        # Assign role to user
        assign_url = f"{KEYCLOAK_URL}/admin/realms/{KEYCLOAK_REALM}/users/{user_id}/role-mappings/realm"
        assign_response = requests.post(assign_url, headers=headers, json=[role_data])

        return assign_response.status_code == 204
    except Exception as e:
        print(f"   ⚠️  Error assigning role: {e}")
        return False


def get_user_token(username, password):
    """Get JWT token for a user."""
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
        print(f"   ❌ Failed to get token for {username}: {e}")
        return None


def register_player(token):
    """Register user as a player on the platform."""
    url = f"{API_BASE_URL}/players"
    headers = {"Authorization": f"Bearer {token}"}

    try:
        response = requests.post(url, headers=headers)
        if response.status_code == 201:
            return response.json()["id"]
        elif response.status_code == 409:
            # Already registered, try to get the player info
            return "existing"
        else:
            print(f"   ⚠️  Unexpected response: {response.status_code}")
            return None
    except Exception as e:
        print(f"   ❌ Error registering player: {e}")
        return None


def get_player_id_by_token(token):
    """Get player's own ID from the platform."""
    # We can try to get the friend list which should work for any player
    url = f"{API_BASE_URL}/friend-lists/me"
    headers = {"Authorization": f"Bearer {token}"}

    try:
        response = requests.get(url, headers=headers)
        # Even if empty, this tells us the player exists
        return "self"  # Placeholder since we don't need the actual ID for friend requests
    except Exception as e:
        return None


def send_friend_request(sender_token, receiver_user_id):
    """Send a friend request from sender to receiver."""
    url = f"{API_BASE_URL}/friend-requests"
    headers = {
        "Authorization": f"Bearer {sender_token}",
        "Content-Type": "application/json"
    }
    data = {"userId": receiver_user_id}

    try:
        response = requests.post(url, headers=headers, json=data)
        if response.status_code == 201:
            return response.json()["id"]
        else:
            return None
    except Exception as e:
        return None


def get_friend_requests(token):
    """Get all friend requests for a user."""
    url = f"{API_BASE_URL}/friend-requests/me"
    headers = {"Authorization": f"Bearer {token}"}

    try:
        response = requests.get(url, headers=headers)
        if response.status_code == 200:
            return response.json()
        elif response.status_code == 204:
            return []
        return []
    except Exception as e:
        return []


def accept_friend_request(token, request_id):
    """Accept a friend request."""
    url = f"{API_BASE_URL}/friend-requests/{request_id}/accepted"
    headers = {"Authorization": f"Bearer {token}"}

    try:
        response = requests.patch(url, headers=headers)
        return response.status_code == 204
    except Exception as e:
        return False


def main():
    """Main function to create dummy users and friend relationships."""
    print("=" * 70)
    print("👥 Silly Seal Platform - Dummy Users & Friends Populator")
    print("=" * 70)
    print()

    # Get Keycloak admin token
    print("🔐 Authenticating with Keycloak Admin API...")
    admin_token = get_keycloak_admin_token()

    if not admin_token:
        print("❌ Failed to get admin token. Make sure Keycloak admin credentials are correct.")
        return

    print("✅ Admin authentication successful!")
    print()

    # Get or create player role
    print("🎭 Checking player role...")
    player_role_id = get_player_role_id(admin_token)
    if not player_role_id:
        print("❌ Could not get/create player role.")
        return
    print("✅ Player role ready!")
    print()

    # Create users in Keycloak and register as players
    print("👤 Creating users...")
    print()

    user_mapping = {}  # username -> (keycloak_user_id, platform_player_id, token)

    for user_data in DUMMY_USERS:
        username = user_data["username"]
        print(f"Creating {username} ({user_data['firstName']} {user_data['lastName']})...")

        # Create user in Keycloak
        user_id = create_keycloak_user(admin_token, user_data)
        if not user_id:
            print(f"   ⚠️  Skipping {username}")
            continue

        # Assign player role
        if assign_role_to_user(admin_token, user_id):
            print(f"   ✓ Assigned player role")

        # Get user token
        token = get_user_token(user_data["username"], user_data["password"])
        if not token:
            print(f"   ⚠️  Could not get token, skipping")
            continue

        # Register as player on platform
        player_id = register_player(token)
        if player_id:
            print(f"   ✓ Registered on platform")

        user_mapping[username] = (user_id, player_id, token)
        print(f"   ✅ {username} ready!")

        time.sleep(0.2)  # Small delay to avoid overwhelming the system

    print()
    print(f"✅ Created {len(user_mapping)} users!")
    print()

    # Create friend connections
    print("🤝 Creating friend connections...")
    print()

    friend_request_count = 0
    for sender_username, receiver_username in FRIEND_CONNECTIONS:
        if sender_username not in user_mapping or receiver_username not in user_mapping:
            continue

        sender_data = user_mapping[sender_username]
        receiver_data = user_mapping[receiver_username]

        sender_token = sender_data[2]
        receiver_keycloak_id = receiver_data[0]

        request_id = send_friend_request(sender_token, receiver_keycloak_id)
        if request_id:
            print(f"   ✓ {sender_username} → {receiver_username}")
            friend_request_count += 1

        time.sleep(0.1)

    print()
    print(f"✅ Created {friend_request_count} friend requests!")
    print()

    # Auto-accept some friend requests (about 60%)
    print("✅ Auto-accepting some friend requests...")
    print()

    accepted_count = 0
    for username, (_, _, token) in user_mapping.items():
        requests_list = get_friend_requests(token)

        for req in requests_list:
            # Accept 60% of requests randomly
            import random
            if random.random() < 0.6:
                request_id = req.get("id")
                if request_id and accept_friend_request(token, request_id):
                    sender = req.get("sender", {}).get("username", "unknown")
                    print(f"   ✓ {username} accepted request from {sender}")
                    accepted_count += 1
                time.sleep(0.1)

    print()
    print(f"✅ Auto-accepted {accepted_count} friend requests!")
    print()

    # Summary
    print("=" * 70)
    print("🎉 Done! Your platform now has dummy users!")
    print("=" * 70)
    print()
    print(f"📊 Summary:")
    print(f"   • Users created: {len(user_mapping)}")
    print(f"   • Friend requests sent: {friend_request_count}")
    print(f"   • Friend requests accepted: {accepted_count}")
    print(f"   • Pending requests: {friend_request_count - accepted_count}")
    print()
    print("👤 All users have password: player123")
    print()
    print("Users created:")
    for user in DUMMY_USERS:
        print(f"   • {user['username']:20} ({user['firstName']} {user['lastName']})")
    print()


if __name__ == "__main__":
    main()
