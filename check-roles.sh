#!/bin/bash
TOKEN=$(curl -s -X POST "http://localhost:8180/realms/sillyseal/protocol/openid-connect/token" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "grant_type=password" \
  -d "client_id=game-gateway" \
  -d "client_secret=h7nOsIsu18hCl7YNkkzKuOC3czkUGl2t" \
  -d "username=developer" \
  -d "password=developer" | jq -r '.access_token')

echo "=== Developer Token Claims ==="
echo $TOKEN | cut -d'.' -f2 | base64 -d 2>/dev/null | jq '.'

echo ""
echo "=== Testing /api/developers endpoint ==="
curl -s -X POST "http://localhost:8080/api/developers" \
  -H "Authorization: Bearer ${TOKEN}" \
  -H "Content-Type: application/json" \
  -d '{}' | jq '.'
