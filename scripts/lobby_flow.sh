#!/usr/bin/env bash
set -euo pipefail

#######################################
# CONFIG – adjust to your environment #
#######################################

KEYCLOAK_URL="http://localhost:8180"
REALM="sillyseal"

CLIENT_ID="game-gateway"
CLIENT_SECRET="F7gFRFB6M8M81lkcqL6bEJlpqlvV1anF"

GAME_API_BASE="http://localhost:8082/api"   # change to 8081/8082 if needed
GAME_ID="e4e6de0d-c58c-4763-8b43-f13fec52bd15"   # <<-- CHANGE if needed

# Test users
USER1_USERNAME="user1"
USER1_PASSWORD="user1"

USER2_USERNAME="user2"
USER2_PASSWORD="user2"

###########################
# Check prerequisites     #
###########################

if ! command -v jq >/dev/null 2>&1; then
  echo "Error: 'jq' is required but not installed. Install jq and retry." >&2
  exit 1
fi

if ! command -v base64 >/dev/null 2>&1; then
  echo "Error: 'base64' is required but not installed." >&2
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
    echo "$resp" >&2
    exit 1
  fi

  echo "$token"
}

###################################
# Helper: extract 'sub' from JWT  #
###################################
# This should match CustomPrincipal.subjectId()

get_subject_id() {
  local token="$1"

  # JWT = header.payload.signature (all base64url)
  local payload
  payload=$(echo "$token" | cut -d '.' -f2 | tr '_-' '/+' | base64 -d 2>/dev/null || true)

  if [ -z "$payload" ]; then
    echo "Error: could not decode JWT payload" >&2
    exit 1
  fi

  echo "$payload" | jq -r '.sub'
}

###################################
# Helper: register player         #
###################################

register_player() {
  local token="$1"
  echo "Registering player..." >&2
  local body_file status
  body_file=$(mktemp)

  status=$(
    curl -s -o "$body_file" -w '%{http_code}' \
      -X POST "${GAME_API_BASE}/players" \
      -H "Authorization: Bearer ${token}" \
      -H "Content-Type: application/json" \
      -d '{}'
  )

  local resp
  resp=$(cat "$body_file")

  echo "  /api/players HTTP status: $status" >&2
  echo "  /api/players response: $resp" >&2
  rm -f "$body_file"

  if [[ "$status" != 2* ]]; then
    echo "Error: failed to register player (HTTP $status)" >&2
    exit 1
  fi

  # Extract player id from response and echo it
  local player_id
  player_id=$(echo "$resp" | jq -r '.id // empty')

  if [ -z "$player_id" ] || [ "$player_id" = "null" ]; then
    echo "Error: could not determine playerId from /api/players response" >&2
    exit 1
  fi

  echo "$player_id"
}


###################################
# Helper: leave existing lobby    #
###################################

leave_existing_lobby() {
  local token="$1"

  echo "Checking and leaving any existing lobby..." >&2

  local status
  status=$(
    curl -s -o /dev/null -w '%{http_code}' \
      -X DELETE "${GAME_API_BASE}/lobbies/me" \
      -H "Authorization: Bearer ${token}"
  )

  echo "  DELETE /api/lobbies/me HTTP status: $status" >&2

  # 204 = successfully left, 404 = no lobby exists (both are fine)
  if [[ "$status" == "204" ]]; then
    echo "  Left existing lobby successfully" >&2
  elif [[ "$status" == "404" ]]; then
    echo "  No existing lobby to leave" >&2
  else
    echo "  Warning: unexpected status when leaving lobby: $status" >&2
  fi
}

###################################
# Helper: create lobby            #
###################################

create_lobby() {
  local token="$1"
  local game_id="$2"

  echo "Creating lobby for gameId=${game_id}..." >&2

  local body_file headers_file status
  body_file=$(mktemp)
  headers_file=$(mktemp)

  status=$(
    curl -sS -v \
      -D "$headers_file" \
      -o "$body_file" \
      -w '%{http_code}' \
      -X POST "${GAME_API_BASE}/lobbies" \
      -H "Authorization: Bearer ${token}" \
      -H "Content-Type: application/json" \
      -d "$(jq -n --arg gid "$game_id" '{gameId: $gid}')" \
      2>curl_debug.log
  )

  local resp
  resp=$(cat "$body_file")

  echo "  /api/lobbies HTTP status: $status" >&2
  echo "  /api/lobbies response: $resp" >&2

  if [[ "$status" != 2* ]]; then
    echo "Error: failed to create lobby (HTTP $status)" >&2
    echo "----- Response headers -----" >&2
    cat "$headers_file" >&2
    echo "----- Response body -----" >&2
    cat "$body_file" >&2
    echo "----- Curl debug log -----" >&2
    cat curl_debug.log >&2

    rm -f "$body_file" "$headers_file"
    exit 1
  fi

  rm -f "$body_file" "$headers_file"

  # Try to extract lobby ID (id or lobbyId)
  local lobby_id
  lobby_id=$(echo "$resp" | jq -r '.id // .lobbyId // empty')

  if [ -z "$lobby_id" ] || [ "$lobby_id" = "null" ]; then
    echo "Error: could not determine lobbyId from response" >&2
    exit 1
  fi

  echo "$lobby_id"
}

###################################
# Helper: send lobby invitation   #
###################################

send_lobby_invitation() {
  local sender_token="$1"
  local receiver_id="$2"
  local lobby_id="$3"

  echo "Sending lobby invitation from sender (token) -> receiver=${receiver_id}, lobby=${lobby_id}..." >&2

  local body_file status
  body_file=$(mktemp)

  # DTO: SendLobbyInvitationDto(receiver, lobby)
  status=$(
    curl -s -o "$body_file" -w '%{http_code}' \
      -X POST "${GAME_API_BASE}/lobby-invitations" \
      -H "Authorization: Bearer ${sender_token}" \
      -H "Content-Type: application/json" \
      -d "$(jq -n --arg recv "$receiver_id" --arg lob "$lobby_id" '{receiver: $recv, lobby: $lob}')"
  )

  local resp
  resp=$(cat "$body_file")

  echo "  /api/lobby-invitations HTTP status: $status" >&2
  echo "  /api/lobby-invitations response: $resp" >&2

  if [[ "$status" != 2* ]]; then
    echo "Error: failed to send lobby invitation (HTTP $status)" >&2
    echo "Response body: $resp" >&2
    rm -f "$body_file"
    exit 1
  fi

  rm -f "$body_file"

  # LobbyInvitationResponse(id)
  local invitation_id
  invitation_id=$(echo "$resp" | jq -r '.id // empty')

  if [ -z "$invitation_id" ] || [ "$invitation_id" = "null" ]; then
    echo "Error: could not determine invitationId from response" >&2
    exit 1
  fi

  echo "$invitation_id"
}

###################################
# Helper: accept invitation       #
###################################

accept_lobby_invitation() {
  local receiver_token="$1"
  local invitation_id="$2"

  echo "Accepting lobby invitation id=${invitation_id}..." >&2

  local status
  status=$(
    curl -s -o /dev/null -w '%{http_code}' \
      -X PATCH "${GAME_API_BASE}/lobby-invitations/${invitation_id}/accepted" \
      -H "Authorization: Bearer ${receiver_token}"
  )

  echo "  PATCH /api/lobby-invitations/${invitation_id}/accepted HTTP status: $status" >&2

  if [[ "$status" != 2* ]]; then
    echo "Error: failed to accept lobby invitation (HTTP $status)" >&2
    exit 1
  fi
}

###################################
# 1. Obtain tokens                #
###################################

echo "Requesting access token for user1..."
USER1_TOKEN=$(get_token "$USER1_USERNAME" "$USER1_PASSWORD")
echo "User1 token acquired."

echo "Requesting access token for user2..."
USER2_TOKEN=$(get_token "$USER2_USERNAME" "$USER2_PASSWORD")
echo "User2 token acquired."

###################################
# 2. Determine subject IDs        #
###################################

USER1_ID=$(get_subject_id "$USER1_TOKEN")
USER2_ID=$(get_subject_id "$USER2_TOKEN")

echo "User1 subjectId: $USER1_ID"
echo "User2 subjectId: $USER2_ID"

###################################
# 3. Register players             #
###################################

echo "Registering player for user1..."
USER1_PLAYER_ID=$(register_player "$USER1_TOKEN")
echo "User1 playerId: $USER1_PLAYER_ID"

echo "Registering player for user2..."
USER2_PLAYER_ID=$(register_player "$USER2_TOKEN")
echo "User2 playerId: $USER2_PLAYER_ID"


###################################
# 4. Leave existing lobbies       #
###################################

leave_existing_lobby "$USER1_TOKEN"
leave_existing_lobby "$USER2_TOKEN"

###################################
# 5. Create lobby as user1        #
###################################

LOBBY_ID=$(create_lobby "$USER1_TOKEN" "$GAME_ID")
echo "Lobby created. ID: $LOBBY_ID"

###################################
# 6. Send invitation user1->user2 #
###################################

INVITATION_ID=$(send_lobby_invitation "$USER1_TOKEN" "$USER2_PLAYER_ID" "$LOBBY_ID")


echo "Invitation created. ID: $INVITATION_ID"

###################################
# 7. Accept invitation as user2   #
###################################

accept_lobby_invitation "$USER2_TOKEN" "$INVITATION_ID"

###########################
# Final output            #
###########################

echo
echo "✅ Done!"
echo "User1 (subjectId): ${USER1_ID}"
echo "User2 (subjectId): ${USER2_ID}"
echo "Lobby ID: ${LOBBY_ID}"
echo "Invitation ID: ${INVITATION_ID}"