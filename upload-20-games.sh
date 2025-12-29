#!/usr/bin/env bash
set -euo pipefail

#######################################
# CONFIG – adjust to your environment #
#######################################

KEYCLOAK_URL="http://localhost:8180"
REALM="sillyseal"

CLIENT_ID="game-gateway"
CLIENT_SECRET="h7nOsIsu18hCl7YNkkzKuOC3czkUGl2t"

ADMIN_USERNAME="administrator"
ADMIN_PASSWORD="admin"

DEV_USERNAME="test"
DEV_PASSWORD="test"

GAME_API_BASE="http://localhost:8082/api"

# Number of games to upload
NUM_GAMES=20

###########################
# Check prerequisites     #
###########################

if ! command -v jq >/dev/null 2>&1; then
  echo "Error: 'jq' is required but not installed." >&2
  exit 1
fi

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
    exit 1
  fi

  echo "$token"
}

###################################
# Helper: create dummy image      #
###################################

create_dummy_image() {
  local filename="$1"
  local width="$2"
  local height="$3"
  local text="$4"
  local color="$5"

  if command -v convert >/dev/null 2>&1; then
    # Use ImageMagick to create a colored image with text
    convert -size "${width}x${height}" "xc:${color}" \
      -gravity center -pointsize 30 -fill white \
      -annotate +0+0 "$text" "$filename"
  else
    # Fallback: create a simple 1x1 PNG (tiny valid PNG file)
    # This is a base64-encoded 1x1 red pixel PNG
    echo "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAADUlEQVR42mP8z8DwHwAFBQIAX8jx0gAAAABJRU5ErkJggg==" | base64 -d > "$filename"
  fi
}

###################################
# Game data arrays                #
###################################

# Game names
GAME_NAMES=(
  "Chess Master 3000"
  "Galactic Conquest"
  "Mystery Mansion"
  "Pixel Racing Championship"
  "Dragon's Quest"
  "Space Puzzle Adventure"
  "Medieval Battle Tactics"
  "Zombie Survival Night"
  "Card Kingdom"
  "Cyberpunk Racer"
  "Fantasy Farm Simulator"
  "Dungeon Crawler Elite"
  "Ocean Explorer"
  "Robot Wars Arena"
  "Magic Tower Defense"
  "Ninja Platformer"
  "Time Travel Paradox"
  "Crystal Collector"
  "Sky Fortress Assault"
  "Ancient Ruins Mystery"
)

# Tags pool
ALL_TAGS=("STRATEGY" "MULTIPLAYER" "SCI_FI" "COMPETITIVE" "PUZZLE" "SINGLEPLAYER" "CASUAL" "BRAIN_TEASER" "RACING" "ACTION" "RPG" "ADVENTURE" "FANTASY" "STORY_RICH" "CARD_GAME" "ROGUELIKE" "DUNGEON_CRAWLER" "PROCEDURAL" "COOP" "BOARD")

# Color pool for dummy images
COLORS=("#FF6B6B" "#4ECDC4" "#45B7D1" "#FFA07A" "#98D8C8" "#F7DC6F" "#BB8FCE" "#85C1E9" "#F8B500" "#52B788" "#E63946" "#457B9D" "#F1FAEE" "#A8DADC" "#E76F51" "#2A9D8F" "#E9C46A" "#F4A261" "#E07A5F" "#3D5A80")

###################################
# 1. Obtain tokens                #
###################################

echo "========================================="
echo "  Uploading ${NUM_GAMES} Games to Platform"
echo "========================================="
echo

echo "[1/3] Obtaining authentication tokens..."
ADMIN_ACCESS_TOKEN=$(get_token "$ADMIN_USERNAME" "$ADMIN_PASSWORD")
DEV_ACCESS_TOKEN=$(get_token "$DEV_USERNAME" "$DEV_PASSWORD")
echo "✓ Tokens acquired"
echo

###################################
# 2. Create Admin + Developer     #
###################################

echo "[2/3] Creating admin and developer profiles..."
curl -s -o /dev/null -w "" \
  -X POST "${GAME_API_BASE}/admins" \
  -H "Authorization: Bearer ${ADMIN_ACCESS_TOKEN}" \
  -H "Content-Type: application/json" \
  -d '{}' 2>/dev/null || true

DEV_BODY_FILE=$(mktemp)
DEV_STATUS=$(
  curl -s -o "$DEV_BODY_FILE" -w '%{http_code}' \
    -X POST "${GAME_API_BASE}/developers" \
    -H "Authorization: Bearer ${DEV_ACCESS_TOKEN}" \
    -H "Content-Type: application/json" \
    -d '{}'
)
rm -f "$DEV_BODY_FILE"

if [[ "$DEV_STATUS" != 2* ]] && [[ "$DEV_STATUS" != 409 ]]; then
  echo "✗ Failed to create developer (HTTP $DEV_STATUS)" >&2
  exit 1
fi
echo "✓ Profiles ready"
echo

###################################
# 3. Upload games in loop         #
###################################

echo "[3/3] Uploading ${NUM_GAMES} games..."
echo

TEMP_DIR=$(mktemp -d)
trap 'rm -rf "$TEMP_DIR"' EXIT

SUCCESSFUL_UPLOADS=0

for i in $(seq 1 $NUM_GAMES); do
  GAME_NAME="${GAME_NAMES[$((i-1))]}"

  # Select 2-4 random tags
  NUM_TAGS=$((2 + RANDOM % 3))
  SELECTED_TAGS=()
  TAGS_JSON="["

  for t in $(seq 1 $NUM_TAGS); do
    TAG_IDX=$((RANDOM % ${#ALL_TAGS[@]}))
    TAG="${ALL_TAGS[$TAG_IDX]}"
    if [ $t -eq 1 ]; then
      TAGS_JSON+="\"$TAG\""
    else
      TAGS_JSON+=",\"$TAG\""
    fi
  done
  TAGS_JSON+="]"

  # Random price (0 or 5-50)
  if [ $((RANDOM % 3)) -eq 0 ]; then
    PRICE=0
  else
    PRICE=$((5 + RANDOM % 46))
  fi

  # Generate version
  VERSION="1.$((RANDOM % 5)).0"

  # Create files
  COLOR="${COLORS[$((i-1))]}"
  THUMBNAIL="${TEMP_DIR}/thumb_${i}.png"
  COVER="${TEMP_DIR}/cover_${i}.png"

  create_dummy_image "$THUMBNAIL" 200 200 "Game $i" "$COLOR" 2>/dev/null
  create_dummy_image "$COVER" 800 400 "$GAME_NAME" "$COLOR" 2>/dev/null

  # Create dummy backend bundle
  BUNDLE_FILE="${TEMP_DIR}/bundle_${i}.zip"
  echo "Dummy game bundle for ${GAME_NAME}" > "${TEMP_DIR}/game_${i}.txt"
  (cd "${TEMP_DIR}" && zip -q "${BUNDLE_FILE}" "game_${i}.txt")

  # Create metadata (no URL for backend-hosted games)
  METADATA_FILE="${TEMP_DIR}/metadata_${i}.json"
  cat > "$METADATA_FILE" << EOF
{
  "name": "${GAME_NAME}",
  "description": "Experience the ultimate ${GAME_NAME} adventure! This game features stunning graphics, engaging gameplay, and hours of entertainment. Perfect for both casual and hardcore gamers alike.",
  "shortDescription": "An exciting ${GAME_NAME} experience",
  "rules": "Follow the on-screen instructions to play. Complete objectives to win. Have fun!",
  "tags": ${TAGS_JSON},
  "version": "${VERSION}",
  "priceUnits": ${PRICE}
}
EOF

  echo "[$i/$NUM_GAMES] Uploading: ${GAME_NAME} (v${VERSION}, \$${PRICE})"

  # Upload game
  HTTP_BODY_FILE=$(mktemp)
  HTTP_CODE=$(
    curl -s -o "$HTTP_BODY_FILE" -w '%{http_code}' \
      -X POST "${GAME_API_BASE}/games" \
      -H "Authorization: Bearer ${DEV_ACCESS_TOKEN}" \
      -F "metadata=@${METADATA_FILE};type=application/json" \
      -F "thumbnail=@${THUMBNAIL};type=image/png" \
      -F "coverImage=@${COVER};type=image/png" \
      -F "backendFiles=@${BUNDLE_FILE};type=application/zip"
  )

  UPLOAD_RESPONSE=$(cat "$HTTP_BODY_FILE")
  rm -f "$HTTP_BODY_FILE"

  if [[ "$HTTP_CODE" != 2* ]]; then
    echo "  ✗ Upload failed (HTTP $HTTP_CODE)"
    continue
  fi

  GAME_ID=$(echo "$UPLOAD_RESPONSE" | jq -r '.id // .gameId // empty')

  if [ -z "$GAME_ID" ] || [ "$GAME_ID" = "null" ]; then
    echo "  ✗ Could not get game ID"
    continue
  fi

  # Mark READY_FOR_PUBLISHING (games with backend bundles start as IN_DEVELOPMENT)
  READY_CODE=$(
    curl -s -o /dev/null -w '%{http_code}' \
      -X PATCH "${GAME_API_BASE}/games/${GAME_ID}/status" \
      -H "Authorization: Bearer ${DEV_ACCESS_TOKEN}" \
      -H "Content-Type: application/json" \
      -d '{"action":"MARK_READY_FOR_PUBLISHING"}'
  )

  if [[ "$READY_CODE" != 2* ]]; then
    echo "  ✗ Failed to mark ready (HTTP $READY_CODE)"
    continue
  fi

  # Mark ONLINE
  ONLINE_CODE=$(
    curl -s -o /dev/null -w '%{http_code}' \
      -X PATCH "${GAME_API_BASE}/games/${GAME_ID}/status" \
      -H "Authorization: Bearer ${ADMIN_ACCESS_TOKEN}" \
      -H "Content-Type: application/json" \
      -d '{"action":"MARK_ONLINE"}'
  )

  if [[ "$ONLINE_CODE" != 2* ]]; then
    echo "  ✗ Failed to mark online (HTTP $ONLINE_CODE)"
    continue
  fi

  echo "  ✓ Game uploaded and marked ONLINE (ID: ${GAME_ID})"
  SUCCESSFUL_UPLOADS=$((SUCCESSFUL_UPLOADS + 1))
done

###########################
# Final output            #
###########################

echo
echo "========================================="
echo "✅ Complete!"
echo "   Successfully uploaded: ${SUCCESSFUL_UPLOADS}/${NUM_GAMES} games"
echo "========================================="
