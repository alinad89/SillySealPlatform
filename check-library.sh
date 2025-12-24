#!/bin/bash
TOKEN=$(curl -s -X POST "http://localhost:8180/realms/sillyseal/protocol/openid-connect/token" \
  -d "grant_type=password" \
  -d "client_id=game-gateway" \
  -d "client_secret=h7nOsIsu18hCl7YNkkzKuOC3czkUGl2t" \
  -d "username=user" \
  -d "password=user" | jq -r '.access_token')

echo "Library response:"
curl -s -X GET "http://localhost:8080/api/game-libraries/me" \
  -H "Authorization: Bearer ${TOKEN}" | jq '.'
