# Platform HTTP & WS Helpers

Quick reference for testing the platform flow (register player, create lobby, start game) and for watching WebSocket traffic.

## WebSocket listener (`ws-listener.js`)
Prereqs: Node 18+, run `npm install @stomp/stompjs sockjs-client` once in repo root or in `http/platform`.

Run:
```bash
cd http/platform
LOBBY_IDS=<lobby-uuid>[,<another-id>] \
CHAT_IDS=<chat-id> \
WS_URL=http://localhost:8080/ws \
node ws-listener.js
```
- Subscribes to `/topic/game-sessions/{lobbyId}` and `/topic/game-sessions/{lobbyId}/finished` for each lobby ID.
- Subscribes to `/ws/chats/{chatId}` for chat streams.
- Logs every incoming STOMP message to the console. Adjust env vars or edit `destinations` inside the script if needed.

## Minimal game-flow test sequence (HTTP)
These requests live in this folder and assume the platform is running on `localhost:8080`.
1) Seed a game projection (once): run `psql` (or your DB client) with `createGameProjection.sql`.
2) Register a player: open `registerPlayer.http` and send the POST with a valid bearer token.
3) Create a lobby: open `createLobby.http`, set `@gameId` to the seeded game UUID, and send the POST with a valid bearer token.
4) Start the WebSocket listener with the created lobby ID in `LOBBY_IDS` to observe session link/finish messages.
5) Trigger game start/end via PATCH endpoint to change status to start game; the listener will log the session link and finish signals on the subscribed topics.

Keep bearer tokens up to date in the `.http` files before sending requests.
