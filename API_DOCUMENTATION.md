# Developer BC

## General

- Base URL: `/api`
- All endpoints are secured unless explicitly stated otherwise.
- Authentication: JWT (e.g. `Authorization: Bearer <token>`) issued by Keycloak.

---

## Error Handling

All non-2xx responses use the same JSON structure:

```json
{
  "timestamp": "2025-11-19T21:34:12Z",
  "status": 400,
  "error": "BAD_REQUEST",
  "message": "Validation failed for field 'name'",
  "path": "/api/games"
}
```

### Fields

- `timestamp` – ISO-8601 timestamp of the error.
- `status` – HTTP status code (integer).
- `error` – short error code (e.g. `BAD_REQUEST`, `NOT_FOUND`).
- `message` – human-readable error message.
- `path` – request path.

### Typical error status codes

- `400 Bad Request` – invalid input, failed validation, malformed request.
- `401 Unauthorized` – missing or invalid JWT.
- `403 Forbidden` – authenticated but not allowed (e.g. wrong role / not owner).
- `404 Not Found` – resource does not exist (game, achievement, developer).
- `409 Conflict` – conflicting state (e.g. duplicate key, invalid state transition).
- `415 Unsupported Media Type` – wrong content type (e.g. not `multipart/form-data`).
- `422 Unprocessable Entity` – semantically invalid action (e.g. invalid status transition, action not allowed for current state).
- `500 Internal Server Error` – unexpected server error.

---

## Endpoints

### Developers

#### POST `/api/developers` – Add a developer

Save a user from Keycloak as a developer.

- **Auth:** JWT required  
- **Request body:** none (developer is derived from authenticated user)  
- **Response:** `201 Created`

```json
{
  "id": "string"
}
```

- **Possible error codes:** `401`, `409`, `500`

---

### Games

#### POST `/api/games` – Add a game

Create a new game.

- **Auth:** JWT required  
- **Content type:** `multipart/form-data`  
- **Request body:**

```json
{
  "key": "String",
  "name": "String",
  "description": "String",
  "thumbnail": "MultipartFile",
  "coverImage": "MultipartFile",
  "rules": "String",
  "shortDescription": "String",
  "tags": ["String"],
  "version": "String",
  "backendFiles": "MultipartFile",
  "frontendFiles": "MultipartFile"
}
```

- **Response:** `201 Created`

```json
{
  "id": "String",
  "key": "String"
}
```

- **Possible error codes:** `400`, `401`, `409`, `415`, `500`

---

#### PATCH `/api/games/{id}` – Edit game info

Update game metadata and assets.

- **Auth:** JWT required  
- **Content type:** `multipart/form-data`  
- **Path params:**
  - `id` – game ID

- **Request body:**

```json
{
  "description": "String",
  "thumbnail": "MultipartFile",
  "coverImage": "MultipartFile",
  "rules": "String",
  "shortDescription": "String",
  "tags": ["String"],
  "version": "String",
  "backendFiles": "MultipartFile",
  "frontendFiles": "MultipartFile"
}
```

- **Response:** `204 No Content`  
- **Possible error codes:** `400`, `401`, `403`, `404`, `415`, `500`

---

#### PATCH `/api/games/{id}/status` – Change game status

Change the status of a game, e.g. mark it as ready for publishing. Admin can put this game online or reject it

- **Auth:** JWT required  
- **Content type:** `application/json`  
- **Path params:**
  - `id` – game ID

- **Request body:**

```json
{
  "id": "String",
  "action": "String"
}
```

Actions:

- MARK-READY-FOR-PUBLISHING
- MARK-ONLINE (admin only)
- MARK-REJECTED (admin only)

- **Response:** `204 No Content`  
- **Possible error codes:** `400`, `401`, `403`, `404`, `409`, `422`, `500`

---

#### DELETE `/api/games/{id}` – Remove a game

Delete a game.

- **Auth:** JWT required  
- **Path params:**
  - `id` – game ID

- **Request body:** none  
- **Response:** `204 No Content`  
- **Possible error codes:** `400`, `401`, `403`, `404`, `500`

---

#### GET `/api/games` – Get all games

Retrieve all games for the current developer / context. If admin is making a request - view games from all developers

- **Auth:** JWT required  
- **Response:**
  - `200 OK` – list of games
  - `204 No Content` – no games

```json
[
  {
    "id": "String",
    "key": "String",
    "name": "String",
    "description": "String",
    "thumbnailUrl": "String",
    "coverImageUrl": "String",
    "rules": "String",
    "shortDescription": "String",
    "tags": ["String"],
    "version": "String",
    "url": "String"
  }
]
```

- **Possible error codes:** `401`, `500`

---

#### GET `/api/games/{id}` – Get game by ID

Get game info. If admin is making a request—can get info of any game.

- **Auth:** JWT required  
- **Path params:**
  - `id` – game ID

- **Response:** `200 OK`

```json
{
  "id": "String",
  "key": "String",
  "name": "String",
  "description": "String",
  "thumbnailUrl": "String",
  "coverImageUrl": "String",
  "rules": "String",
  "shortDescription": "String",
  "tags": ["String"],
  "version": "String",
  "url": "String"
}
```

- **Possible error codes:** `401`, `403`, `404`, `500`

---

### Achievements

#### POST `/api/games/{id}/achievements` – Add an achievement

- **Auth:** JWT required  
- **Path params:**
  - `id` – game ID

- **Content type:** `multipart/form-data`  
- **Request body:**

```json
{
  "name": "String",
  "icon": "MultipartFile",
  "instructions": "String"
}
```

- **Response:** `201 Created`

```json
{
  "id": "String"
}
```

- **Possible error codes:** `400`, `401`, `403`, `404`, `415`, `500`

---

#### PATCH `/api/games/{id}/achievements/{achId}` – Edit an achievement

- **Auth:** JWT required  
- **Path params:**
  - `id` – game ID
  - `achId` – achievement ID

- **Content type:** `multipart/form-data`  
- **Request body:**

```json
{
  "name": "String",
  "icon": "MultipartFile",
  "instructions": "String"
}
```

- **Response:** `204 No Content`  
- **Possible error codes:** `400`, `401`, `403`, `404`, `415`, `500`

---

#### DELETE `/api/games/{id}/achievements/{achId}` – Remove an achievement

- **Auth:** JWT required  
- **Path params:**
  - `id` – game ID
  - `achId` – achievement ID

- **Request body:** none  
- **Response:** `204 No Content`  
- **Possible error codes:** `401`, `403`, `404`, `500`

---

#### GET `/api/games/{id}/achievements` – Get all achievements for a game

- **Auth:** JWT required  
- **Path params:**
  - `id` – game ID

- **Response:**
  - `200 OK` – list of achievements
  - `204 No Content` – no achievements

```json
[
  {
    "name": "String",
    "iconUrl": "String",
    "instructions": "String"
  }
]
```

- **Possible error codes:** `401`, `403`, `404`, `500`

---

#### GET `/api/games/{id}/achievements/{achId}` – Get achievement by ID (optional)

- **Auth:** JWT required  
- **Path params:**
  - `id` – game ID
  - `achId` – achievement ID

- **Response:** `200 OK`

```json
{
  "name": "String",
  "iconUrl": "String",
  "instructions": "String"
}
```

- **Possible error codes:** `401`, `403`, `404`, `500`


# Chatbot BC
## General
- Base URL: `/api`
- All endpoints are secured unless explicitly stated otherwise.
- Authentication: JWT (e.g. `Authorization: Bearer <token>`) issued by Keycloak.
## Error Handling

All non-2xx responses use the same JSON structure:

```json
{
  "timestamp": "2025-11-19T21:34:12Z",
  "status": 400,
  "error": "BAD_REQUEST",
  "message": "Validation failed for field 'name'",
  "path": "/api/games"
}
```

### Fields

- `timestamp` – ISO-8601 timestamp of the error.
- `status` – HTTP status code (integer).
- `error` – short error code (e.g. `BAD_REQUEST`, `NOT_FOUND`).
- `message` – human-readable error message.
- `path` – request path.

### Typical error status codes

- `400 Bad Request` – invalid input, failed validation, malformed request.
- `401 Unauthorized` – missing or invalid JWT.
- `403 Forbidden` – authenticated but not allowed (e.g. wrong role / not owner).
- `404 Not Found` – resource does not exist (game, achievement, developer).
- `500 Internal Server Error` – unexpected server error.

## Endpoints

### Admin

#### PATCH `/api/platform-info` – Edit platform information

Edit information for chatbot about the platform

- **Auth:** JWT required  
- **Request body:** 
```json
{
	gameplayInfo: String,
	navigationInfo: String,
	accountManagement: String
}
```
- **Response:** `204 No Content`

- **Possible error codes:** `400`, `401`, `403`, `500`

---

#### GET `/api/platform-info` – Get platform information

Get information for chatbot about the platform

- **Auth:** JWT required
- **Response:** `200 OK`
```json
{
	gameplayInfo: String,
	navigationInfo: String,
	accountManagement: String
}
```

- **Possible error codes:** `400`, `401`, `403`, `500`

---

### Chatbot
#### GET `/api/chats/{id}` - Get chat by id

Get chat by id

- **Auth:** JWT required
- **Response:** 200
- **Response body:**
```json
{
	chatName:String,
	messages: [
		{
			aiMessage: boolean,
			content: String
		}
	]
}
```

- **Possible error codes:** `401`, `403`, `404`, `500`

#### GET `/api/chats` - Get all chats

Get all chats

- **Auth:** JWT required
- **Response:** 200/204
- **Response body:**
```json
[
	{
		id:String,
		chatName:String
	}
]
```

- **Possible error codes:** `401`, `403`, `500`

#### POST `/api/chats` - create new message in a new chat

Create new message in new chat
- **Auth:** JWT required
- **Request body:**
```json
{
	message: String
}
```
- **Response:** 201
- **Response body:**

```json
{
	id: String
}
```

- **Possible error codes:** `400`, `401`, `403`, `500`
#### POST `/api/chats/{id}` - create new message in existing chat

Post new message to chat
- **Auth:** JWT required
- **Request body:**
```json
{
	message: String
}
```
- **Response:** 201
- **Response body:**

```json
{
	id: String
}
```

- **Possible error codes:** `400`, `401`, `403`, `500`