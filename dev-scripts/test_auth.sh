#!/bin/bash
# Test authentication with Keycloak

KEYCLOAK_URL="http://localhost:8180"
KEYCLOAK_REALM="sillyseal"
KEYCLOAK_CLIENT_ID="spring-admin"
KEYCLOAK_CLIENT_SECRET="gllZiNdW8bAT03SdVgc2Yy7zbGYH7TQY"

USERNAME=${1:-developer}
PASSWORD=${2:-developer}

echo "Testing authentication for user: $USERNAME"
echo "============================================"

RESPONSE=$(curl -s -X POST \
  "${KEYCLOAK_URL}/realms/${KEYCLOAK_REALM}/protocol/openid-connect/token" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "client_id=${KEYCLOAK_CLIENT_ID}" \
  -d "client_secret=${KEYCLOAK_CLIENT_SECRET}" \
  -d "username=${USERNAME}" \
  -d "password=${PASSWORD}" \
  -d "grant_type=password")

if echo "$RESPONSE" | grep -q "access_token"; then
    echo "✅ Authentication successful!"
    echo ""
    echo "Access token received:"
    echo "$RESPONSE" | python3 -m json.tool 2>/dev/null | grep -A 1 "access_token" | tail -1
else
    echo "❌ Authentication failed!"
    echo ""
    echo "Error response:"
    echo "$RESPONSE" | python3 -m json.tool 2>/dev/null || echo "$RESPONSE"
    echo ""
    echo "Common issues:"
    echo "1. Direct Access Grants not enabled for client"
    echo "2. User doesn't exist or wrong password"
    echo "3. Keycloak not running"
    echo ""
    echo "See KEYCLOAK_SETUP.md for help"
fi
