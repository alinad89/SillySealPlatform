#!/usr/bin/env bash
set -euo pipefail

#######################################
# Recommender System Test Script
# 1. Developer uploads 30 games
# 2. Player adds games to library
# 3. Player marks some as favorites
# 4. Test recommendations endpoint
#######################################

#######################################
# CONFIG
#######################################

KEYCLOAK_URL="http://localhost:8180"
REALM="sillyseal"
CLIENT_ID="game-gateway"
CLIENT_SECRET="h7nOsIsu18hCl7YNkkzKuOC3czkUGl2t"

ADMIN_USERNAME="administrator"
ADMIN_PASSWORD="admin"

DEV_USERNAME="developer"
DEV_PASSWORD="developer"

PLAYER_USERNAME="user"
PLAYER_PASSWORD="user"

GAME_API_BASE="http://localhost:8080/api"

THUMBNAIL_FILE="./thumbnail.png"
COVER_IMAGE_FILE="./thumbnail.png"
BACKEND_ZIP_FILE="./Archive.zip"

###########################
# Check prerequisites
###########################

if ! command -v jq >/dev/null 2>&1; then
  echo "Error: 'jq' is required but not installed." >&2
  exit 1
fi

for f in "$THUMBNAIL_FILE" "$COVER_IMAGE_FILE" "$BACKEND_ZIP_FILE"; do
  if [ ! -f "$f" ]; then
    echo "Error: required file '$f' not found." >&2
    exit 1
  fi
done

###################################
# Helper: obtain access token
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
    return 1
  fi

  echo "$token"
}

###################################
# Game metadata templates
###################################

GAME_NAMES=(
  "Space Odyssey"
  "Dragon Quest Arena"
  "Puzzle Master 3000"
  "Racing Thunder"
  "Mystery Manor"
  "Card Royale"
  "Dungeon Depths"
  "Brain Challenge"
  "Fantasy Warriors"
  "Galactic Conquest"
  "Chess Ultimate"
  "Adventure Island"
  "Rogue Runner"
  "Strategy Empire"
  "Action Hero"
  "Magic Legends"
  "Speed Racer Pro"
  "Mind Games"
  "Battle Royale"
  "Castle Defense"
  "Cosmic Voyage"
  "Word Wizard"
  "Ninja Warrior"
  "Farm Simulator"
  "Ocean Explorer"
  "Tower Defense X"
  "Memory Master"
  "Combat Arena"
  "Treasure Hunt"
  "Sky Racers"
)

GAME_DESCRIPTIONS=(
  "An epic space adventure across the galaxy"
  "Battle dragons in this multiplayer arena"
  "Solve challenging puzzles and brain teasers"
  "High-speed racing action on exotic tracks"
  "Uncover mysteries in this story-rich adventure"
  "Strategic card game with competitive gameplay"
  "Explore procedurally generated dungeons"
  "Test your brain with challenging puzzles"
  "Fantasy RPG with rich storytelling"
  "Conquer the galaxy in this strategy game"
  "Classic board game with modern features"
  "Adventure through mysterious islands"
  "Roguelike action with procedural levels"
  "Build and manage your empire strategically"
  "Fast-paced action with intense combat"
  "Magical fantasy adventure with spells"
  "Professional racing simulation"
  "Collection of brain-teasing mini-games"
  "Compete in this multiplayer battle arena"
  "Defend your castle from invaders"
  "Journey through space and time"
  "Word puzzle game for all ages"
  "Stealth action with ninja combat"
  "Manage and grow your farm"
  "Deep sea exploration and discovery"
  "Strategic tower defense gameplay"
  "Memory and pattern recognition game"
  "Multiplayer combat arena"
  "Hunt for hidden treasures"
  "Aerial racing through the clouds"
)

GAME_TAGS=(
  '["SCI_FI","ADVENTURE","STORY_RICH"]'
  '["FANTASY","MULTIPLAYER","COMPETITIVE"]'
  '["PUZZLE","BRAIN_TEASER","SINGLEPLAYER"]'
  '["RACING","ACTION","COMPETITIVE"]'
  '["ADVENTURE","STORY_RICH","SINGLEPLAYER"]'
  '["CARD_GAME","STRATEGY","COMPETITIVE"]'
  '["DUNGEON_CRAWLER","ROGUELIKE","PROCEDURAL"]'
  '["PUZZLE","BRAIN_TEASER","CASUAL"]'
  '["FANTASY","RPG","STORY_RICH"]'
  '["STRATEGY","SCI_FI","MULTIPLAYER"]'
  '["BOARD","STRATEGY","CASUAL"]'
  '["ADVENTURE","FANTASY","SINGLEPLAYER"]'
  '["ROGUELIKE","ACTION","PROCEDURAL"]'
  '["STRATEGY","MULTIPLAYER","COMPETITIVE"]'
  '["ACTION","SINGLEPLAYER","COMPETITIVE"]'
  '["FANTASY","RPG","ADVENTURE"]'
  '["RACING","ACTION","SINGLEPLAYER"]'
  '["PUZZLE","BRAIN_TEASER","CASUAL"]'
  '["MULTIPLAYER","COMPETITIVE","ACTION"]'
  '["STRATEGY","FANTASY","SINGLEPLAYER"]'
  '["SCI_FI","ADVENTURE","STORY_RICH"]'
  '["PUZZLE","CASUAL","BRAIN_TEASER"]'
  '["ACTION","SINGLEPLAYER","ADVENTURE"]'
  '["STRATEGY","CASUAL","SINGLEPLAYER"]'
  '["ADVENTURE","SCI_FI","STORY_RICH"]'
  '["STRATEGY","COMPETITIVE","MULTIPLAYER"]'
  '["PUZZLE","BRAIN_TEASER","CASUAL"]'
  '["MULTIPLAYER","COMPETITIVE","ACTION"]'
  '["ADVENTURE","PUZZLE","SINGLEPLAYER"]'
  '["RACING","ACTION","MULTIPLAYER"]'
)

###################################
# 1. Obtain tokens
###################################

echo "========================================="
echo "Step 1: Obtaining tokens"
echo "========================================="

echo "Requesting admin access token..."
ADMIN_ACCESS_TOKEN=$(get_token "$ADMIN_USERNAME" "$ADMIN_PASSWORD")
echo "✓ Admin token acquired."

echo "Requesting developer access token..."
DEV_ACCESS_TOKEN=$(get_token "$DEV_USERNAME" "$DEV_PASSWORD")
echo "✓ Developer token acquired."

echo "Requesting player access token..."
PLAYER_ACCESS_TOKEN=$(get_token "$PLAYER_USERNAME" "$PLAYER_PASSWORD")
echo "✓ Player token acquired."

###################################
# 2. Create accounts
###################################

echo ""
echo "========================================="
echo "Step 2: Creating accounts"
echo "========================================="

echo "Creating admin..."
curl -s -o /dev/null \
  -X POST "${GAME_API_BASE}/admins" \
  -H "Authorization: Bearer ${ADMIN_ACCESS_TOKEN}" \
  -H "Content-Type: application/json" \
  -d '{}' || true
echo "✓ Admin ready"

echo "Creating developer..."
DEV_RESPONSE=$(curl -s -w "\n%{http_code}" \
  -X POST "${GAME_API_BASE}/developers" \
  -H "Authorization: Bearer ${DEV_ACCESS_TOKEN}" \
  -H "Content-Type: application/json" \
  -d '{}')
DEV_CODE=$(echo "$DEV_RESPONSE" | tail -1)
if [[ "$DEV_CODE" =~ ^2 ]]; then
  echo "✓ Developer ready"
else
  echo "✗ Developer creation failed (HTTP $DEV_CODE)"
  echo "$(echo "$DEV_RESPONSE" | head -n-1)"
  exit 1
fi

echo "Registering player..."
curl -s -o /dev/null \
  -X POST "${GAME_API_BASE}/players" \
  -H "Authorization: Bearer ${PLAYER_ACCESS_TOKEN}" \
  -H "Content-Type: application/json" \
  -d '{}' || true
echo "✓ Player registered"

###################################
# 3. Developer uploads 30 games
###################################

echo ""
echo "========================================="
echo "Step 3: Developer uploading 30 games"
echo "========================================="

declare -a GAME_IDS

for i in {0..29}; do
  echo ""
  echo "[$((i+1))/30] Uploading: ${GAME_NAMES[$i]}"

  METADATA_FILE=$(mktemp)
  cat > "$METADATA_FILE" << EOF
{
  "name": "${GAME_NAMES[$i]}",
  "description": "${GAME_DESCRIPTIONS[$i]}",
  "rules": "Standard game rules apply. Have fun!",
  "shortDescription": "${GAME_DESCRIPTIONS[$i]:0:50}...",
  "tags": ${GAME_TAGS[$i]},
  "version": "1.0.0",
  "url": "",
  "priceUnits": 0
}
EOF

  HTTP_BODY_FILE=$(mktemp)
  HTTP_CODE=$(
    curl -s -o "$HTTP_BODY_FILE" -w '%{http_code}' --max-time 30 \
      -X POST "${GAME_API_BASE}/games" \
      -H "Authorization: Bearer ${DEV_ACCESS_TOKEN}" \
      -F "metadata=@${METADATA_FILE};type=application/json" \
      -F "thumbnail=@${THUMBNAIL_FILE};type=image/png" \
      -F "coverImage=@${COVER_IMAGE_FILE};type=image/png" \
      -F "backendFiles=@${BACKEND_ZIP_FILE};type=application/zip"
  )

  UPLOAD_RESPONSE=$(cat "$HTTP_BODY_FILE")

  if [[ "$HTTP_CODE" != 2* ]]; then
    echo "  ✗ Upload failed (HTTP $HTTP_CODE)"
    echo "  Response: $(echo "$UPLOAD_RESPONSE" | head -c 200)"
    rm -f "$HTTP_BODY_FILE" "$METADATA_FILE"
    continue
  fi

  rm -f "$HTTP_BODY_FILE" "$METADATA_FILE"

  GAME_ID=$(echo "$UPLOAD_RESPONSE" | jq -r '.id // .gameId // empty')

  if [ -z "$GAME_ID" ] || [ "$GAME_ID" = "null" ]; then
    echo "  ✗ Could not determine gameId"
    continue
  fi

  GAME_IDS+=("$GAME_ID")

  # Mark READY_FOR_PUBLISHING
  curl -s -o /dev/null \
    -X PATCH "${GAME_API_BASE}/games/${GAME_ID}/status" \
    -H "Authorization: Bearer ${DEV_ACCESS_TOKEN}" \
    -H "Content-Type: application/json" \
    -d '{"action":"MARK_READY_FOR_PUBLISHING"}'

  # Admin marks ONLINE
  curl -s -o /dev/null \
    -X PATCH "${GAME_API_BASE}/games/${GAME_ID}/status" \
    -H "Authorization: Bearer ${ADMIN_ACCESS_TOKEN}" \
    -H "Content-Type: application/json" \
    -d '{"action":"MARK_ONLINE"}'

  echo "  ✓ Published (ID: ${GAME_ID:0:8}...)"
done

echo ""
if [ ${#GAME_IDS[@]} -eq 0 ]; then
  echo "✗ No games were uploaded successfully. Check logs above for errors."
  exit 1
fi
echo "✓ Developer uploaded ${#GAME_IDS[@]} games"

###################################
# 4. Player adds games to library
###################################

echo ""
echo "========================================="
echo "Step 4: Player adding games to library"
echo "========================================="

LIBRARY_COUNT=15
if [ ${#GAME_IDS[@]} -lt 15 ]; then
  LIBRARY_COUNT=${#GAME_IDS[@]}
fi

echo "Player adding $LIBRARY_COUNT games to library..."

for i in $(seq 0 $((LIBRARY_COUNT-1))); do
  GAME_ID="${GAME_IDS[$i]}"

  curl -s -o /dev/null \
    -X PATCH "${GAME_API_BASE}/game-libraries/me/games" \
    -H "Authorization: Bearer ${PLAYER_ACCESS_TOKEN}" \
    -H "Content-Type: application/json" \
    -d "{\"gameId\":\"${GAME_ID}\"}"

  echo "  ✓ [$((i+1))/$LIBRARY_COUNT] Added ${GAME_NAMES[$i]}"
done

echo "✓ Player has $LIBRARY_COUNT games in library"

###################################
# 5. Player marks favorites
###################################

echo ""
echo "========================================="
echo "Step 5: Player marking favorites"
echo "========================================="

FAVORITE_COUNT=7
if [ ${#GAME_IDS[@]} -lt 7 ]; then
  FAVORITE_COUNT=${#GAME_IDS[@]}
fi

echo "Player marking $FAVORITE_COUNT games as favorites..."

for i in $(seq 0 $((FAVORITE_COUNT-1))); do
  GAME_ID="${GAME_IDS[$i]}"

  curl -s -o /dev/null \
    -X PATCH "${GAME_API_BASE}/game-libraries/me/games/${GAME_ID}" \
    -H "Authorization: Bearer ${PLAYER_ACCESS_TOKEN}" \
    -H "Content-Type: application/json" \
    -d '{"action":"MARK_AS_FAVOURITE"}'

  echo "  ✓ [$((i+1))/$FAVORITE_COUNT] Favorited ${GAME_NAMES[$i]}"
done

echo "✓ Player has $FAVORITE_COUNT favorite games"

###################################
# 6. Wait for events to process
###################################

echo ""
echo "========================================="
echo "Step 6: Processing events"
echo "========================================="

echo "Waiting for RabbitMQ events to be consumed by recommender service..."
sleep 5
echo "✓ Events processed"

###################################
# 7. Test recommendations
###################################

echo ""
echo "========================================="
echo "Step 7: Testing recommendations"
echo "========================================="

# Extract player ID from token
PLAYER_ID=$(echo "$PLAYER_ACCESS_TOKEN" | cut -d'.' -f2 | base64 -d 2>/dev/null | jq -r '.sub')

if [ -z "$PLAYER_ID" ] || [ "$PLAYER_ID" = "null" ]; then
  echo "Error: Could not determine player ID from token" >&2
  exit 1
fi

echo "Player ID: ${PLAYER_ID}"
echo "Fetching recommendations..."

RECOMMENDATIONS_RESPONSE=$(curl -s \
  -X GET "${GAME_API_BASE}/recommendations/${PLAYER_ID}" \
  -H "Authorization: Bearer ${PLAYER_ACCESS_TOKEN}")

echo ""
echo "========================================="
echo "RECOMMENDATIONS:"
echo "========================================="
echo "$RECOMMENDATIONS_RESPONSE" | jq '.'

###################################
# Summary
###################################

echo ""
echo "========================================="
echo "✓ TEST COMPLETE"
echo "========================================="
echo "Developer uploaded: ${#GAME_IDS[@]} games"
echo "Player library: $LIBRARY_COUNT games"
echo "Player favorites: $FAVORITE_COUNT games"
echo ""
echo "To fetch recommendations again:"
echo "  curl -H 'Authorization: Bearer \$PLAYER_ACCESS_TOKEN' \\"
echo "    ${GAME_API_BASE}/recommendations/${PLAYER_ID} | jq"
echo ""
