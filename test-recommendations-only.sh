#!/bin/bash
set -euo pipefail

TOKEN=$(curl -s -X POST "http://localhost:8180/realms/sillyseal/protocol/openid-connect/token" \
  -d "grant_type=password" \
  -d "client_id=game-gateway" \
  -d "client_secret=h7nOsIsu18hCl7YNkkzKuOC3czkUGl2t" \
  -d "username=user" \
  -d "password=user" | jq -r '.access_token')

PLAYER_ID=$(echo "$TOKEN" | cut -d'.' -f2 | base64 -d 2>/dev/null | jq -r '.sub')

echo "Player ID: $PLAYER_ID"
echo ""
echo "Fetching recommendations..."

RECOMMENDATIONS=$(curl -s -m 10 \
  -X GET "http://localhost:8080/api/recommendations/${PLAYER_ID}" \
  -H "Authorization: Bearer ${TOKEN}")

echo ""
echo "========================================="
echo "RECOMMENDATIONS:"
echo "========================================="
echo "$RECOMMENDATIONS" | jq '.'
