#!/usr/bin/env bash
set -euo pipefail

#######################################
# CONFIG – adjust to your environment #
#######################################

KEYCLOAK_URL="http://localhost:8180"
REALM="sillyseal"

CLIENT_ID="game-gateway"
CLIENT_SECRET="xZCe0UZTehHO6zMZlfsqi938GBn9LVZF"

# Admin user (for /api/admins)
ADMIN_USERNAME="test"
ADMIN_PASSWORD="test"

# Developer user (for /api/developers, /api/games, status changes)
DEV_USERNAME="developer"
DEV_PASSWORD="developer"

GAME_API_BASE="http://localhost:8082/api"   # change to 8081/8082 if needed

# Files (relative to current directory)
THUMBNAIL_FILE="./thumbnail.png"
COVER_IMAGE_FILE="./thumbnail.png"
BACKEND_ZIP_FILE="./Archive.zip"

###########################
# Check prerequisites     #
###########################

if ! command -v jq >/dev/null 2>&1; then
  echo "Error: 'jq' is required but not installed. Install jq and retry." >&2
  exit 1
fi

for f in "$THUMBNAIL_FILE" "$COVER_IMAGE_FILE" "$BACKEND_ZIP_FILE"; do
  if [ ! -f "$f" ]; then
    echo "Error: required file '$f' not found." >&2
    exit 1
  fi
done

###################################
# Helper: obtain access token     #
###################################

get_token() {
  local username="$1"
  local password="$2"

  local resp token
  resp=$(curl -s -X POST "${KEYCLOAK_URL}/realms/${REALM}/protocol/openid-connect/token" \
    -H "Content-Type: application/x-www-form-urlencoded" \
    -d "grant_type=password" \
    -d "client_id=${CLIENT_ID}" \
    -d "client_secret=${CLIENT_SECRET}" \
    -d "username=${username}" \
    -d "password=${password}")

  token=$(echo "$resp" | jq -r '.access_token // empty')

  if [ -z "$token" ] || [ "$token" = "null" ]; then
    echo "Error: could not obtain access_token for user '${username}'" >&2
    echo "$resp" >&2
    exit 1
  fi

  echo "$token"
}

###################################
# 1. Obtain tokens                #
###################################

echo "Requesting admin access token..."
ADMIN_ACCESS_TOKEN=$(get_token "$ADMIN_USERNAME" "$ADMIN_PASSWORD")
echo "Admin token acquired."

echo "Requesting developer access token..."
DEV_ACCESS_TOKEN=$(get_token "$DEV_USERNAME" "$DEV_PASSWORD")
echo "Developer token acquired."

###################################
# 1b. Create Admin + Developer    #
###################################

echo "Creating admin (allowed to fail if already exists)..."
curl -s -o /dev/null -w "  /api/admins HTTP status: %{http_code}\n" \
  -X POST "${GAME_API_BASE}/admins" \
  -H "Authorization: Bearer ${ADMIN_ACCESS_TOKEN}" \
  -H "Content-Type: application/json" \
  -d '{}' || true

echo "Creating developer..."
DEV_BODY_FILE=$(mktemp)
DEV_STATUS=$(
  curl -s -o "$DEV_BODY_FILE" -w '%{http_code}' \
    -X POST "${GAME_API_BASE}/developers" \
    -H "Authorization: Bearer ${DEV_ACCESS_TOKEN}" \
    -H "Content-Type: application/json" \
    -d '{}'   # body is ignored, values come from token
)
DEV_RESPONSE=$(cat "$DEV_BODY_FILE")
rm -f "$DEV_BODY_FILE"

echo "  /api/developers HTTP status: $DEV_STATUS"
echo "  /api/developers response: $DEV_RESPONSE"

if [[ "$DEV_STATUS" != 2* ]]; then
  echo "Error: failed to create developer (HTTP $DEV_STATUS)" >&2
  exit 1
fi

###################################
# 2. Upload the game              #
###################################

echo "Uploading game metadata + files..."

# Create a temporary file for metadata
METADATA_FILE=$(mktemp)
trap 'rm -f "$METADATA_FILE"' EXIT

cat > "$METADATA_FILE" << 'EOF'
{
  "name": "MEOW GAME ",
  "description": "Classic 3x3 Tic Tac Toe game against an AI.",
  "rules": "Place three of your marks in a horizontal, vertical, or diagonal row to win.",
  "shortDescription": "Simple Tic Tac Toe game.",
  "tags": ["RACING"],
  "version": "1.0.0",
  "url": "",
  "priceUnits": 0
}
EOF

# Safer upload: capture status + body
HTTP_BODY_FILE=$(mktemp)
HTTP_CODE=$(
  curl -s -o "$HTTP_BODY_FILE" -w '%{http_code}' \
    -X POST "${GAME_API_BASE}/games" \
    -H "Authorization: Bearer ${DEV_ACCESS_TOKEN}" \
    -F "metadata=@${METADATA_FILE};type=application/json" \
    -F "thumbnail=@${THUMBNAIL_FILE};type=image/png" \
    -F "coverImage=@${COVER_IMAGE_FILE};type=image/png" \
    -F "backendFiles=@${BACKEND_ZIP_FILE};type=application/zip"
)

UPLOAD_RESPONSE=$(cat "$HTTP_BODY_FILE")
rm -f "$HTTP_BODY_FILE"

echo "Upload HTTP status: $HTTP_CODE"
echo "Upload response body: $UPLOAD_RESPONSE"

if [[ "$HTTP_CODE" != 2* ]]; then
  echo "Error: upload failed with HTTP $HTTP_CODE" >&2
  exit 1
fi

# Try to get game id (assuming field is 'id' or 'gameId')
GAME_ID=$(echo "$UPLOAD_RESPONSE" | jq -r '.id // .gameId // empty')

if [ -z "$GAME_ID" ] || [ "$GAME_ID" = "null" ]; then
  echo "Error: could not determine gameId from upload response:" >&2
  echo "$UPLOAD_RESPONSE" >&2
  exit 1
fi

echo "Game uploaded. ID: ${GAME_ID}"

###################################
# 3. Mark READY_FOR_PUBLISHING    #
###################################

echo "Marking game READY_FOR_PUBLISHING..."

READY_BODY_FILE=$(mktemp)
READY_CODE=$(
  curl -s -o "$READY_BODY_FILE" -w '%{http_code}' \
    -X PATCH "${GAME_API_BASE}/games/${GAME_ID}/status" \
    -H "Authorization: Bearer ${DEV_ACCESS_TOKEN}" \
    -H "Content-Type: application/json" \
    -d '{"action":"MARK_READY_FOR_PUBLISHING"}'
)

READY_RESPONSE=$(cat "$READY_BODY_FILE")
rm -f "$READY_BODY_FILE"

echo "READY http status: $READY_CODE"
echo "READY response body: $READY_RESPONSE"

if [[ "$READY_CODE" != 2* ]]; then
  echo "Error: failed to mark READY_FOR_PUBLISHING (HTTP $READY_CODE)" >&2
  exit 1
fi

echo "Game marked READY_FOR_PUBLISHING."

###################################
# 4. Mark ONLINE                  #
###################################

echo "Marking game ONLINE..."

ONLINE_BODY_FILE=$(mktemp)
ONLINE_CODE=$(
  curl -s -o "$ONLINE_BODY_FILE" -w '%{http_code}' \
    -X PATCH "${GAME_API_BASE}/games/${GAME_ID}/status" \
    -H "Authorization: Bearer ${ADMIN_ACCESS_TOKEN}" \
    -H "Content-Type: application/json" \
    -d '{"action":"MARK_ONLINE"}'
)

ONLINE_RESPONSE=$(cat "$ONLINE_BODY_FILE")
rm -f "$ONLINE_BODY_FILE"

echo "ONLINE http status: $ONLINE_CODE"
echo "ONLINE response body: $ONLINE_RESPONSE"

if [[ "$ONLINE_CODE" != 2* ]]; then
  echo "Error: failed to mark ONLINE (HTTP $ONLINE_CODE)" >&2
  exit 1
fi

echo "Game marked ONLINE."

###################################
# 5. Fetch Developer API Key      #
###################################

echo "Fetching developer API key..."

API_KEY_BODY_FILE=$(mktemp)
API_KEY_CODE=$(
  curl -s -o "$API_KEY_BODY_FILE" -w '%{http_code}' \
    -X GET "${GAME_API_BASE}/developers/me/api-key" \
    -H "Authorization: Bearer ${DEV_ACCESS_TOKEN}"
)

API_KEY_RESPONSE=$(cat "$API_KEY_BODY_FILE")
rm -f "$API_KEY_BODY_FILE"

echo "API Key http status: $API_KEY_CODE"

if [[ "$API_KEY_CODE" == 2* ]]; then
  DEVELOPER_API_KEY=$(echo "$API_KEY_RESPONSE" | jq -r '.key // empty')
  if [ -n "$DEVELOPER_API_KEY" ] && [ "$DEVELOPER_API_KEY" != "null" ]; then
    echo "Developer API Key retrieved."
  else
    echo "Warning: could not extract API key from response" >&2
  fi
else
  echo "Warning: failed to fetch developer API key (HTTP $API_KEY_CODE)" >&2
  DEVELOPER_API_KEY=""
fi

###########################
# Final output            #
###########################

echo
echo "✅ Done! Game is uploaded and online."
echo "Game ID: ${GAME_ID}"
if [ -n "$DEVELOPER_API_KEY" ]; then
  echo "Developer API Key: ${DEVELOPER_API_KEY}"
fi