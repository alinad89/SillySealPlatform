#!/usr/bin/env bash
set -euo pipefail

GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m'

KEYCLOAK_URL="${KEYCLOAK_URL:-http://localhost:8180}"
KEYCLOAK_ADMIN_USER="${KEYCLOAK_ADMIN_USER:-admin}"
KEYCLOAK_ADMIN_PASSWORD="${KEYCLOAK_ADMIN_PASSWORD:-admin}"
REALM="${REALM:-sillyseal}"

echo "=========================================="
echo "  Creating Test Users"
echo "=========================================="
echo ""

if ! command -v jq >/dev/null 2>&1; then
  echo "Error: 'jq' is required. Install it with: brew install jq"
  exit 1
fi

echo "Getting admin token..."
ADMIN_TOKEN=$(curl -s -X POST "$KEYCLOAK_URL/realms/master/protocol/openid-connect/token" \
  -d "grant_type=password" \
  -d "client_id=admin-cli" \
  -d "username=$KEYCLOAK_ADMIN_USER" \
  -d "password=$KEYCLOAK_ADMIN_PASSWORD" | jq -r '.access_token')

if [ -z "$ADMIN_TOKEN" ] || [ "$ADMIN_TOKEN" = "null" ]; then
  echo "Error: Failed to get admin token"
  exit 1
fi

create_user() {
  local username=$1
  local email=$2
  local password=$3
  local role=$4

  echo "Creating user: $username..."

  EXISTING_USER=$(curl -s -X GET "$KEYCLOAK_URL/admin/realms/$REALM/users?username=$username" \
    -H "Authorization: Bearer $ADMIN_TOKEN")

  if [ "$(echo "$EXISTING_USER" | jq '. | length')" -gt 0 ]; then
    echo -e "${YELLOW}User '$username' already exists. Skipping.${NC}"
    return
  fi

  HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" \
    -X POST "$KEYCLOAK_URL/admin/realms/$REALM/users" \
    -H "Authorization: Bearer $ADMIN_TOKEN" \
    -H "Content-Type: application/json" \
    -d '{
      "username": "'"$username"'",
      "email": "'"$email"'",
      "enabled": true,
      "emailVerified": true
    }')

  if [ "$HTTP_CODE" != "201" ]; then
    echo "Error: Failed to create user (HTTP $HTTP_CODE)"
    return 1
  fi

  USER_ID=$(curl -s -X GET "$KEYCLOAK_URL/admin/realms/$REALM/users?username=$username" \
    -H "Authorization: Bearer $ADMIN_TOKEN" | jq -r '.[0].id')

  curl -s -X PUT "$KEYCLOAK_URL/admin/realms/$REALM/users/$USER_ID/reset-password" \
    -H "Authorization: Bearer $ADMIN_TOKEN" \
    -H "Content-Type: application/json" \
    -d '{
      "type": "password",
      "value": "'"$password"'",
      "temporary": false
    }'

  ROLE_OBJ=$(curl -s -X GET "$KEYCLOAK_URL/admin/realms/$REALM/roles/$role" \
    -H "Authorization: Bearer $ADMIN_TOKEN")

  curl -s -X POST "$KEYCLOAK_URL/admin/realms/$REALM/users/$USER_ID/role-mappings/realm" \
    -H "Authorization: Bearer $ADMIN_TOKEN" \
    -H "Content-Type: application/json" \
    -d "[$ROLE_OBJ]"

  echo -e "${GREEN}✓ User '$username' created with role '$role'${NC}"
}

create_user "test" "test@example.com" "test" "admin"

create_user "developer" "developer@example.com" "developer" "developer"

echo ""
echo "=========================================="
echo -e "${GREEN}✓ Test users created!${NC}"
echo "=========================================="
echo ""
echo "You can now login with:"
echo "  Admin:     test/test"
echo "  Developer: developer/developer"
