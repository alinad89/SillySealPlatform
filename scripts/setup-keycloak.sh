#!/usr/bin/env bash
set -euo pipefail
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

KEYCLOAK_URL="${KEYCLOAK_URL:-http://localhost:8180}"
KEYCLOAK_ADMIN_USER="${KEYCLOAK_ADMIN_USER:-admin}"
KEYCLOAK_ADMIN_PASSWORD="${KEYCLOAK_ADMIN_PASSWORD:-admin}"
REALM="${REALM:-sillyseal}"
SPRING_ADMIN_CLIENT_ID="spring-admin"

echo "=========================================="
echo "  Keycloak Setup for SillySeal Platform"
echo "=========================================="
echo ""

if ! command -v jq >/dev/null 2>&1; then
  echo -e "${RED}Error: 'jq' is required but not installed.${NC}"
  echo "Install it with: brew install jq (macOS) or apt-get install jq (Linux)"
  exit 1
fi

echo "Checking if Keycloak is running..."
if ! curl -s -f "$KEYCLOAK_URL" >/dev/null 2>&1; then
  echo -e "${RED}Error: Keycloak is not running at $KEYCLOAK_URL${NC}"
  echo "Please start Keycloak first."
  exit 1
fi
echo -e "${GREEN}✓ Keycloak is running${NC}"
echo ""

echo "Getting admin token..."
ADMIN_TOKEN=$(curl -s -X POST "$KEYCLOAK_URL/realms/master/protocol/openid-connect/token" \
  -d "grant_type=password" \
  -d "client_id=admin-cli" \
  -d "username=$KEYCLOAK_ADMIN_USER" \
  -d "password=$KEYCLOAK_ADMIN_PASSWORD" | jq -r '.access_token')

if [ -z "$ADMIN_TOKEN" ] || [ "$ADMIN_TOKEN" = "null" ]; then
  echo -e "${RED}Error: Failed to get admin token. Check your admin credentials.${NC}"
  exit 1
fi
echo -e "${GREEN}✓ Admin token acquired${NC}"
echo ""

echo "Checking if realm '$REALM' exists..."
REALM_EXISTS=$(curl -s -o /dev/null -w "%{http_code}" \
  "$KEYCLOAK_URL/admin/realms/$REALM" \
  -H "Authorization: Bearer $ADMIN_TOKEN")

if [ "$REALM_EXISTS" != "200" ]; then
  echo -e "${YELLOW}Realm '$REALM' does not exist. Please import the realm first.${NC}"
  echo "You can import it from the Keycloak admin console or using the realm export file."
  exit 1
fi
echo -e "${GREEN}✓ Realm '$REALM' exists${NC}"
echo ""

echo "Checking if '$SPRING_ADMIN_CLIENT_ID' client exists..."
CLIENT_UUID=$(curl -s -X GET "$KEYCLOAK_URL/admin/realms/$REALM/clients?clientId=$SPRING_ADMIN_CLIENT_ID" \
  -H "Authorization: Bearer $ADMIN_TOKEN" | jq -r '.[0].id // empty')

if [ -z "$CLIENT_UUID" ]; then
  echo -e "${YELLOW}Client '$SPRING_ADMIN_CLIENT_ID' not found. Creating it...${NC}"

  curl -s -X POST "$KEYCLOAK_URL/admin/realms/$REALM/clients" \
    -H "Authorization: Bearer $ADMIN_TOKEN" \
    -H "Content-Type: application/json" \
    -d '{
      "clientId": "'"$SPRING_ADMIN_CLIENT_ID"'",
      "enabled": true,
      "serviceAccountsEnabled": true,
      "standardFlowEnabled": false,
      "directAccessGrantsEnabled": false,
      "publicClient": false,
      "protocol": "openid-connect"
    }'

  sleep 1
  CLIENT_UUID=$(curl -s -X GET "$KEYCLOAK_URL/admin/realms/$REALM/clients?clientId=$SPRING_ADMIN_CLIENT_ID" \
    -H "Authorization: Bearer $ADMIN_TOKEN" | jq -r '.[0].id')

  echo -e "${GREEN}✓ Client created${NC}"
else
  echo -e "${GREEN}✓ Client exists${NC}"
fi
echo ""

echo "Checking client configuration..."
CLIENT_CONFIG=$(curl -s -X GET "$KEYCLOAK_URL/admin/realms/$REALM/clients/$CLIENT_UUID" \
  -H "Authorization: Bearer $ADMIN_TOKEN")

SERVICE_ACCOUNTS_ENABLED=$(echo "$CLIENT_CONFIG" | jq -r '.serviceAccountsEnabled')

if [ "$SERVICE_ACCOUNTS_ENABLED" != "true" ]; then
  echo -e "${YELLOW}Service accounts not enabled. Enabling...${NC}"

  curl -s -X PUT "$KEYCLOAK_URL/admin/realms/$REALM/clients/$CLIENT_UUID" \
    -H "Authorization: Bearer $ADMIN_TOKEN" \
    -H "Content-Type: application/json" \
    -d "$(echo "$CLIENT_CONFIG" | jq '.serviceAccountsEnabled = true')"

  echo -e "${GREEN}✓ Service accounts enabled${NC}"
else
  echo -e "${GREEN}✓ Service accounts already enabled${NC}"
fi
echo ""

echo "Verifying service account user..."
SERVICE_ACCOUNT=$(curl -s -X GET "$KEYCLOAK_URL/admin/realms/$REALM/users?username=service-account-$SPRING_ADMIN_CLIENT_ID" \
  -H "Authorization: Bearer $ADMIN_TOKEN")

SERVICE_ACCOUNT_COUNT=$(echo "$SERVICE_ACCOUNT" | jq '. | length')

if [ "$SERVICE_ACCOUNT_COUNT" -eq 0 ]; then
  echo -e "${YELLOW}Service account user not found. Recreating by toggling service accounts...${NC}"

  curl -s -X PUT "$KEYCLOAK_URL/admin/realms/$REALM/clients/$CLIENT_UUID" \
    -H "Authorization: Bearer $ADMIN_TOKEN" \
    -H "Content-Type: application/json" \
    -d "$(echo "$CLIENT_CONFIG" | jq '.serviceAccountsEnabled = false')"

  sleep 2

  curl -s -X PUT "$KEYCLOAK_URL/admin/realms/$REALM/clients/$CLIENT_UUID" \
    -H "Authorization: Bearer $ADMIN_TOKEN" \
    -H "Content-Type: application/json" \
    -d "$(echo "$CLIENT_CONFIG" | jq '.serviceAccountsEnabled = true')"

  sleep 2

  SERVICE_ACCOUNT=$(curl -s -X GET "$KEYCLOAK_URL/admin/realms/$REALM/users?username=service-account-$SPRING_ADMIN_CLIENT_ID" \
    -H "Authorization: Bearer $ADMIN_TOKEN")

  SERVICE_ACCOUNT_COUNT=$(echo "$SERVICE_ACCOUNT" | jq '. | length')

  if [ "$SERVICE_ACCOUNT_COUNT" -eq 0 ]; then
    echo -e "${RED}Error: Failed to create service account user${NC}"
    exit 1
  fi
fi

SERVICE_ACCOUNT_ID=$(echo "$SERVICE_ACCOUNT" | jq -r '.[0].id')
echo -e "${GREEN}✓ Service account user exists (ID: $SERVICE_ACCOUNT_ID)${NC}"
echo ""

echo "Assigning roles to service account..."

REALM_MGMT_CLIENT=$(curl -s -X GET "$KEYCLOAK_URL/admin/realms/$REALM/clients?clientId=realm-management" \
  -H "Authorization: Bearer $ADMIN_TOKEN" | jq -r '.[0].id')

AVAILABLE_ROLES=$(curl -s -X GET "$KEYCLOAK_URL/admin/realms/$REALM/users/$SERVICE_ACCOUNT_ID/role-mappings/clients/$REALM_MGMT_CLIENT/available" \
  -H "Authorization: Bearer $ADMIN_TOKEN")

REQUIRED_ROLES=("manage-users" "view-users" "query-users" "view-realm")
ROLES_TO_ADD=$(echo "$AVAILABLE_ROLES" | jq '[.[] | select(.name == "manage-users" or .name == "view-users" or .name == "query-users" or .name == "view-realm")]')

if [ "$(echo "$ROLES_TO_ADD" | jq '. | length')" -gt 0 ]; then
  curl -s -X POST "$KEYCLOAK_URL/admin/realms/$REALM/users/$SERVICE_ACCOUNT_ID/role-mappings/clients/$REALM_MGMT_CLIENT" \
    -H "Authorization: Bearer $ADMIN_TOKEN" \
    -H "Content-Type: application/json" \
    -d "$ROLES_TO_ADD"

  echo -e "${GREEN}✓ Roles assigned: ${REQUIRED_ROLES[*]}${NC}"
else
  echo -e "${GREEN}✓ All required roles already assigned${NC}"
fi
echo ""

echo "Getting client secret..."
CLIENT_SECRET=$(curl -s -X GET "$KEYCLOAK_URL/admin/realms/$REALM/clients/$CLIENT_UUID/client-secret" \
  -H "Authorization: Bearer $ADMIN_TOKEN" | jq -r '.value')

echo -e "${GREEN}✓ Client secret retrieved${NC}"
echo ""

echo "Testing authentication..."
TEST_RESULT=$(curl -s -X POST "$KEYCLOAK_URL/realms/$REALM/protocol/openid-connect/token" \
  -d "grant_type=client_credentials" \
  -d "client_id=$SPRING_ADMIN_CLIENT_ID" \
  -d "client_secret=$CLIENT_SECRET")

if echo "$TEST_RESULT" | jq -e '.access_token' > /dev/null 2>&1; then
  echo -e "${GREEN}✓ Authentication successful!${NC}"
else
  echo -e "${RED}✗ Authentication failed:${NC}"
  echo "$TEST_RESULT" | jq .
  exit 1
fi
echo ""

echo "=========================================="
echo "  Configuration"
echo "=========================================="
echo ""
echo "Add this to your .env file:"
echo ""
echo -e "${YELLOW}KEYCLOAK_CLIENT_SECRET=$CLIENT_SECRET${NC}"
echo ""
echo "Or update your application.properties:"
echo ""
echo -e "${YELLOW}keycloak.client-secret=$CLIENT_SECRET${NC}"
echo ""
echo "=========================================="
echo -e "${GREEN}✓ Setup complete!${NC}"
echo "=========================================="
