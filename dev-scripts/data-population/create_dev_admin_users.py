#!/usr/bin/env python3
"""
Script to create developer and admin users in Keycloak with proper configuration.
"""

import requests
import sys

# Configuration
KEYCLOAK_URL = "http://localhost:8180"
KEYCLOAK_REALM = "sillyseal"
KEYCLOAK_ADMIN_USERNAME = "admin"
KEYCLOAK_ADMIN_PASSWORD = "admin"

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


def get_user_id_by_username(admin_token, username):
    """Get user ID by username."""
    url = f"{KEYCLOAK_URL}/admin/realms/{KEYCLOAK_REALM}/users?username={username}&exact=true"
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


def delete_user(admin_token, user_id):
    """Delete a user from Keycloak."""
    url = f"{KEYCLOAK_URL}/admin/realms/{KEYCLOAK_REALM}/users/{user_id}"
    headers = {"Authorization": f"Bearer {admin_token}"}

    try:
        response = requests.delete(url, headers=headers)
        return response.status_code == 204
    except Exception as e:
        print(f"   ❌ Error deleting user: {e}")
        return False


def create_keycloak_user(admin_token, username, password, first_name, last_name, email):
    """Create a user in Keycloak with proper configuration."""
    url = f"{KEYCLOAK_URL}/admin/realms/{KEYCLOAK_REALM}/users"
    headers = {
        "Authorization": f"Bearer {admin_token}",
        "Content-Type": "application/json"
    }

    payload = {
        "username": username,
        "email": email,
        "firstName": first_name,
        "lastName": last_name,
        "enabled": True,
        "emailVerified": True,  # Important: mark email as verified
        "credentials": [{
            "type": "password",
            "value": password,
            "temporary": False  # Important: password is not temporary
        }],
        "requiredActions": []  # Important: no required actions
    }

    try:
        response = requests.post(url, headers=headers, json=payload)
        if response.status_code == 201:
            location = response.headers.get("Location")
            user_id = location.split("/")[-1] if location else None
            return user_id
        elif response.status_code == 409:
            print(f"   ℹ️  User {username} already exists")
            return get_user_id_by_username(admin_token, username)
        else:
            print(f"   ❌ Failed to create user: {response.status_code} - {response.text}")
            return None
    except Exception as e:
        print(f"   ❌ Error creating user: {e}")
        return None


def assign_role_to_user(admin_token, user_id, role_name):
    """Assign a role to a user in Keycloak."""
    # First, check if role exists, if not create it
    role_url = f"{KEYCLOAK_URL}/admin/realms/{KEYCLOAK_REALM}/roles/{role_name}"
    headers = {"Authorization": f"Bearer {admin_token}", "Content-Type": "application/json"}

    try:
        role_response = requests.get(role_url, headers=headers)
        if role_response.status_code == 404:
            # Create the role
            create_role_url = f"{KEYCLOAK_URL}/admin/realms/{KEYCLOAK_REALM}/roles"
            create_data = {"name": role_name, "description": f"{role_name.capitalize()} role"}
            create_response = requests.post(create_role_url, headers=headers, json=create_data)
            if create_response.status_code != 201:
                print(f"   ⚠️  Could not create role {role_name}")
                return False
            # Get role again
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


def main():
    """Main function to create developer and admin users."""
    print("=" * 70)
    print("🔧 Creating Developer and Admin Users")
    print("=" * 70)
    print()

    # Get Keycloak admin token
    print("🔐 Authenticating with Keycloak Admin API...")
    admin_token = get_keycloak_admin_token()

    if not admin_token:
        print("❌ Failed to authenticate. Make sure:")
        print("   1. Keycloak is running on http://localhost:8180")
        print("   2. Admin credentials are: admin/admin")
        sys.exit(1)

    print("✅ Admin authentication successful!")
    print()

    # Users to create
    users = [
        {
            "username": "developer",
            "password": "developer",
            "firstName": "Developer",
            "lastName": "User",
            "email": "developer@example.com",
            "role": "developer"
        },
        {
            "username": "admin",
            "password": "admin",
            "firstName": "Admin",
            "lastName": "User",
            "email": "admin@example.com",
            "role": "admin"
        }
    ]

    for user_data in users:
        username = user_data["username"]
        print(f"Creating {username}...")

        # Check if user exists and delete if it does
        existing_user_id = get_user_id_by_username(admin_token, username)
        if existing_user_id:
            print(f"   ℹ️  Deleting existing {username} user...")
            if delete_user(admin_token, existing_user_id):
                print(f"   ✓ Deleted old user")

        # Create user
        user_id = create_keycloak_user(
            admin_token,
            user_data["username"],
            user_data["password"],
            user_data["firstName"],
            user_data["lastName"],
            user_data["email"]
        )

        if not user_id:
            print(f"   ❌ Failed to create {username}")
            continue

        print(f"   ✓ Created user")

        # Assign role
        if assign_role_to_user(admin_token, user_id, user_data["role"]):
            print(f"   ✓ Assigned {user_data['role']} role")
        else:
            print(f"   ⚠️  Could not assign {user_data['role']} role")

        print(f"   ✅ {username} ready!")
        print()

    print("=" * 70)
    print("🎉 Done!")
    print("=" * 70)
    print()
    print("You can now use these credentials:")
    print("   • Developer: developer/developer")
    print("   • Admin:     admin/admin")
    print()
    print("Test authentication with:")
    print("   ./test_auth.sh developer developer")
    print("   ./test_auth.sh admin admin")
    print()


if __name__ == "__main__":
    main()
