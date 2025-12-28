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

#### GET `/api/developers/me/api-key` – Get current api key

Retrieve an api key for a new game

- **Auth:** JWT required
- **Response:**
  - `200 OK`

```json
{
  "currentApiKey": "string"
}
```

- **Possible error codes:** `401`, `403`, `500`



---

### Games

#### POST `/api/games` – Add a game

Create a new game.

Option 1 - no url (we host the game) + backendFiles
Option 2 - url (the game is hosted externally) + no backendFiles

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
  "priceUnits": "BigDecimal"
}
```

- **Response:** `201 Created`

```json
{
  "id": "String"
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

- MARK_READY_FOR_PUBLISHING
- MARK_ONLINE (admin only)
- MARK_REJECTED (admin only) TODO: still to be implemented 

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
    "name": "String",
    "description": "String",
    "thumbnailUrl": "String",
    "coverImageUrl": "String",
    "rules": "String",
    "shortDescription": "String",
    "tags": ["String"],
    "version": "String",
    "status": "String",
    "priceAmount": "BigDecimal"
  }
]
```

- **Possible status values:** `IN_DEVELOPMENT`, `READY_FOR_PUBLISHING`, `ONLINE`, `IN_DEPLOYMENT`, `REJECTED`

- **Possible error codes:** `401`, `403`, `500`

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
{a,
  
	gameplayInfo: String,
	navigationInfo: String,
	accountManagement: String
}
```

- **Possible error codes:** `400`, `401`, `403`, `500`

---

#### GET `/api/platform-info/rag-vault` – Get RAG vault content

Get RAG vault content for the platform.

- **Auth:** JWT required
- **Response:** `200 OK`
```json
{
	content: ["String"],
	totalChunks: 0
}
```

- **Possible error codes:** `400`, `401`, `403`, `500`

---

#### POST `/api/platform-info/rag-vault` – Add RAG vault content

Add content to the RAG vault.

- **Auth:** JWT required
- **Request body:**
```json
{
	content: "String",
	auto_chunk: false
}
```
- **Response:** `200 OK`
```json
{
	chunksAdded: 0,
	message: "String"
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

# Platform BC
#### POST `/api/players` - save new player in our system

Create new player
- **Auth:** JWT required
- **Request body:** none (info from jwt)
- **Response:** 201
- **Response body:**

```json
{
	id: String
}
```

- **Possible error codes:** `401`, `403`, `500`

#### GET `/api/players` - gets all the players excluding logged in and can search by username

Create new player
- **Auth:** JWT required
- **Request body:** none
- **Search params:** `username`
- **Response:** 200/204
- **Response body:**

```json
[
  {
    "id": "String",
    "username": "String"
  }  
]
```

- **Possible error codes:** `401`, `500`


#### POST `/api/lobbies` - create new lobby

Create new lobby
- **Auth:** JWT required
- **Request body:**
```json
{
	gameId: String
}
```
- **Response:** 201
- **Response body:**

```json
{
	lobbyId: String,
	key: String (will be displayed to user and used by other players to join the lobby)
}
```

- **Possible error codes:** `401`, `403`, `500`



#### GET `/api/lobbies/me` - get my current lobby

Get my lobby
- **Auth:** JWT required
- **Request body:** none
- **Response:** 200/204
- **Response body:**

```json
{
	players: [
		{
			id: String,
			username: String
		}
	],
	game: {
		id: String,
		name: String,
		thumbnail: String,
		url: String
	
	},
	aiType: String,
	status: String,
	key: String (will be displayed to user and used by other players to join the lobby)
}
```
- **Possible status values:** `WAITING`, `IN-GAME`

- **Possible error codes:** `401`, `403`, `500`


#### PATCH `/api/lobbies/me/status` - change my current lobby status (e.g. start game)

Change status of lobby
- **Auth:** JWT required
- **Request body:**
``` json
{
	action: String
}
```
- **Response:** 202
- **Possible action values:** `START_GAME`
- **Possible error codes:** `401`, `403`, `500`

#### PATCH `/api/lobbies/me/ai-type` - change my current lobby mode (e.g. PvP, PvE)

Change mode of lobby
- **Auth:** JWT required
- **Request body:**
``` json
{
	"desiredMode": "string"
}
```
- **DesiredMode possible values:** `PVE_WITH_ML`, `PVE_WITH_MCTS`,`PVP`
- **Response:** 204
- **Possible error codes:** `401`, `403`, `500`

#### GET `/api/platform/games` – Get all platform available games

Retrieve all games for the platform

- **Auth**: optional (JWT)
- **Parameters:** `searchQuery`, `filterBy=tags`,
- **Response:**
  - `200 OK` – list of games
  - `204 No Content` – no games

Unauthenticated response:
```json
[
  {
    "id": "String",
    "name": "String",
    "description": "String",
    "thumbnailUrl": "String",
    "coverImageUrl": "String",
    "rules": "String",
    "shortDescription": "String",
    "tags": ["String"],
    "version": "String",
    "priceAmount": "BigDecimal"
  }
]
```

Authenticated response (includes ownership):
```json
[
  {
    "id": "String",
    "name": "String",
    "description": "String",
    "thumbnailUrl": "String",
    "coverImageUrl": "String",
    "rules": "String",
    "shortDescription": "String",
    "tags": ["String"],
    "version": "String",
    "priceAmount": "BigDecimal",
    "owned": "boolean"
  }
]
```

- **Possible error codes:** `401`, `500`

---

#### GET `/api/platform/games/{id}` – Get game by ID from platform

- **Auth:** none
- **Path params:**
  - `id` – game ID

- **Response:** `200 OK`

```json
{
  "id": "String",
  "name": "String",
  "description": "String",
  "thumbnailUrl": "String",
  "coverImageUrl": "String",
  "rules": "String",
  "shortDescription": "String",
  "tags": [
    "String"
  ],
  "version": "String",
  "achievements": [
    {
      "id": "String",
      "name": "String",
      "iconUrl": "String",
      "instructions": "String"
    }
  ],
  "priceAmount": "BigDecimal"
}
```

- **Possible error codes:** `401`, `404`, `500`


#### GET `/api/game-libraries/me` - get my library

Get my game library
- **Auth:** JWT required
- **Request body:** none
- **Response:** 200
- **Response body:**

```json
[
		{
			game:
				{
				  "id": "String",
				  "name": "String",
				  "description": "String",
				  "thumbnailUrl": "String",
				  "coverImageUrl": "String",
				  "rules": "String",
				  "shortDescription": "String",
				  "tags": ["String"],
				  "version": "String",
				  "achievements": [
					  {
						  id: String,
						  name:String,
						  iconUrl:String,
						  instructions: String,
						  achievementsObtained:boolean
					  }
				  ]
				},
			favourite: boolean
		}
]
```

- **Possible error codes:** `401`, `403`, `500`



#### PATCH `/api/game-libraries/me/games` - add game to library

Add a new game to library
- **Auth:** JWT required
- **Request body:**
```json
{
	gameId: String
}
```
- **Response:** 204
- **Response body:** none
- **Possible error codes:** `401`, `403`, `500`


#### PATCH `/api/game-libraries/me/games/{id}` - add/remove game to/from favourite

Add a game to favourite
- **Auth:** JWT required
- **Request body:**

```json
{
  "action": String
}
```
- **Response:** 204
- **Response body:** none
- **Possible error codes:** `401`, `403`, `500`
- **Possible actions:** `MARK_AS_FAVOURITE`, `REMOVE_FROM_FAVOURITE`

#### POST `/api/games/{id}/purchase-session` - create purchase session

Create purchase session
- **Auth:** JWT required
- **Request body:** none
- **Response:** 200
- **Response body:**
```json
{
	paymentUrl: String
}
```
- **Possible error codes:** `401`, `403`, `500`


#### PATCH `/api/lobbies/{key}` - join a lobby
Join a lobby
- **Auth:** JWT required
- **Request body:** none
- **Response:** 200
- **Response body:** none
- **Possible error codes:** `401`, `403`, `500`



#### GET `/api/game-sessions/{id}` - get a specific finished game info
- **Auth:** JWT required
- **Request body:** none
- **Response:** 200
- **Response body:**
```json
{
	date: String ("hh:mm dd:MM:yyyy"),
	result: String ("win/lose/draw")
}
```
- **Possible error codes:** `401`, `403`, `500`




#### GET `/api/game-sessions` - get a list of finished games info
- **Auth:** JWT required
- **Request body:** none
- **Response:** 200
- **Response body:**
```json
{
	[
		{
			date: String ("hh:mm dd:MM:yyyy"),
			result: String ("win/lose/draw")
		}
	]
}
```
- **Possible error codes:** `401`, `403`, `500`
# Social BC

Get all friends
#### GET `/api/friend-lists/me` - get a friendlist for current user
- **Auth:** JWT required
- **Request body:** none
- **Response:** 200/204
- **Response body:**
```json
[
	{
		id: String,
		email: String,
		username: String
	}
]
```

#### DELETE `/api/friend-lists/me/friends/{playerId}` - remove a friend from current user's friendlist
- **Auth:** JWT required
- **Request body:** none
- **Response:** 204
- **Response body:** none

invite friend to lobby
#### POST `/api/lobby-invitations` - create a lobby invite
- **Auth:** JWT required
- **Request body:**
```json
{
	lobby: String,
	receiver: String
}
```
- **Response:** 201
- **Response body:**
```json
{
	id:String
}
```

accept a lobby invite
#### PATCH `/api/lobby-invitations/{id}/accepted` - accept lobby invite
- **Auth:** JWT required
- **Request body:** none
- **Response:** 204
- **Response body:** none


#### GET `/api/lobby-invitations/me` - show all my lobby invites
- **Auth:** JWT required
- **Request body:** none
- **Response:** 200/204
- **Response body:**
```json
[
	{
		id: String,
		sender: {
			username:String,
			email:String,
			id: String
		},
		receiver: {
			username:String,
			email:String,
			id: String
		},
		lobbyId: String,
		issuedAt: LocalDateTime,
	}
]
```
POST a friend
#### POST `/api/friend-requests` - add a friend
- **Auth:** JWT required
- **Request body:** `userId` - id of the user who should receive it
```json
{
	userId: String
}
```
- **Response:** 201
- **Response body:** `id` - invite id
```json
{
	id: String
}
```
accept friendrequest
#### PATCH `/api/friend-requests/{id}/accepted` - accept friend request
- **Auth:** JWT required
- **Request body:** none
- **Response:** 204
- **Response body:** none


#### GET `/api/friend-requests/me` - get all friend requests
- **Auth:** JWT required
- **Request body:** none
- **Response:** 200/204
- **Response body:**
```json
[
	{
		id: String,
		sender: {
			username:String,
			email:String,
			id: String
		},
		receiver: {
			username:String,
			email:String,
			id: String
		},
		issuedAt: LocalDateTime,
	}
]
```
