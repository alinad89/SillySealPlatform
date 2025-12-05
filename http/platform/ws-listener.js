// Simple STOMP console listener for the platform websockets.
// Requires: npm install @stomp/stompjs sockjs-client
import { Client } from "@stomp/stompjs";
import SockJS from "sockjs-client";

const WS_URL = process.env.WS_URL || "http://localhost:8080/ws";

// Comma-separated ids via env or edit the arrays below.
const lobbyIds = (process.env.LOBBY_IDS || "").split(",").filter(Boolean);
const chatIds = (process.env.CHAT_IDS || "").split(",").filter(Boolean);

const destinations = [
  ...lobbyIds.flatMap((id) => [
    `/topic/game-sessions/${id}`,
    `/topic/game-sessions/${id}/finished`,
  ]),
  ...chatIds.map((id) => `/ws/chats/${id}`),
];

const client = new Client({
  webSocketFactory: () => new SockJS(WS_URL),
  reconnectDelay: 5000,
  debug: (str) => console.log("[stomp]", str),
  onStompError: (frame) => console.error("[stomp error]", frame.body),
});

client.onConnect = () => {
  if (!destinations.length) {
    console.warn("No destinations configured. Set LOBBY_IDS or CHAT_IDS env vars.");
    return;
  }

  destinations.forEach((destination) => {
    client.subscribe(destination, (msg) => {
      console.log(`[message] ${destination}`, msg.body);
    });
    console.log(`Subscribed to ${destination}`);
  });
};

client.onWebSocketError = (event) => {
  console.error("[websocket error]", event);
};

client.activate();
