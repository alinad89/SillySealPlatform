## Messaging – Chatbot BC

### Exchange

- **Name:** `sillyseal.events`
- **Type:** `topic`
- **Durable:** `true`
- **Responsibility:** Main integration exchange for cross-BC events (user ↔ chatbot, etc.).

---

### Events

#### 1. `user.message.sent`

- **Routing key:** `chatbot.user.message.sent.v1`
- **Published by:** Chatbot BC
- **Consumed by:** Chatbot Service
- **Payload (example):**
```json
  {
    "chatId": "uuid",
    "userId": "uuid",
    "chatName": "",
    "text": "How do I win this game?",
    "timestamp": "2025-11-25T15:00:00Z"
  }
```

#### 2. `chatbot.message.sent` 

- **Routing key:** `chatbot.chatbot.message.sent.v1`
- **Published by:** Chatbot Service
- **Consumed by:** Chatbot BC
- **Payload (example):**
```json
{
      "chatId": "uuid",
      "userId": "uuid",
      "chatName": "How to win?",
      "text": "Here is how you win...",
      "timestamp": "2025-11-25T15:00:01Z"
}
```

#### 3. `platform.info.sent`
- **Routing key:** `chatbot.platform.info.sent.v1`
- **Published by:** Chatbot BC
- **Consumed by:** Chatbot Service
- **Payload (example):**
```json
{
  "gameplayInfo": "You can play...",
  "navigationInfo": "Click delete btn...",
  "accountManagementInfo": "You register...",
}
```
```
```
