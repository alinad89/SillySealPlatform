# Message content 

## INCOMING MESSAGES

#### GameCreatedMessage
```json
{
  "gameId": "uuid",
  "whitePlayer": "Player white",
  "blackPlayer": "Player black", 
  "currentFen": "starting position",
  "status": "ACTIVE",
  "messageType": "GAME_CREATED",
  "timestamp": "2023-..."
}
```

#### GameUpdatedMessage
```json
{
  "gameId": "uuid",
  "whitePlayer": "Updated white",
  "blackPlayer": "Updated black",
  "currentFen": "current position",
  "status": "ACTIVE",
  "updateType": "PLAYERS",
  "messageType": "GAME_UPDATED",
  "timestamp": "2023-..."
}
```

#### GameEndedMessage
```json
{
  "gameId": "uuid",
  "whitePlayer": "Player white",
  "blackPlayer": "Player black",
  "finalFen": "final position", 
  "endReason": "CHECKMATE|DRAW",
  "winner": "WHITE|BLACK|DRAW",
  "totalMoves": 42,
  "messageType": "GAME_ENDED",
  "timestamp": "2023-..."
}
```

#### MoveMadeMessage
```json
{
  "gameId": "uuid",
  "fromSquare": "e2",
  "toSquare": "e4",
  "sanNotation": "e4",
  "fenAfterMove": "position after move",
  "player": "WHITE|BLACK",
  "moveNumber": 1,
  "whitePlayer": "Player white",
  "blackPlayer": "Player black",
  "moveTime": "2023-...",
  "messageType": "MOVE_MADE",
  "timestamp": "2023-..."
}
```

#### GameRegisteredMessage
```json
{
  "registrationId": "uuid",
  "frontendUrl": "http://localhost:3333/game/abc123",
  "pictureUrl": "https://images.pexels.com/photos/163427/chess-figure-game-play-163427.jpeg",
  "availableAchievements": [
    {
      "code": "FIRST_BLOOD",
      "description": "Capture your opponent's first piece"
    },
    {
      "code": "PAWN_POWER", 
      "description": "Promoted a pawn"
    },
    {
      "code": "SPEEDY_VICTORY",
      "description": "Win in under 20 moves"
    },
    {
      "code": "SPEED_DEMON",
      "description": "Make a move in under 5 second"
    },
    {
      "code": "WINNER_WINNER_CHICKEN_DINNER",
      "description": "Winner winner chicken dinner"
    },
    {
      "code": "CASTLE_TIME",
      "description": "Castle kingside or queenside"
    },
    {
      "code": "ROOKIE_MOVE",
      "description": "Move your rook for the first time"
    },
    {
      "code": "PAWN_STORM",
      "description": "Make 3 pawn moves in a row"
    }
  ],
  "messageType": "GAME_REGISTERED",
  "timestamp": "2023-..."
}
```

#### AchievementAcquiredMessage
```json
{
  "gameId": "uuid",
  "playerId": "uuid", 
  "playerName": "Player Name",
  "achievementType": "FIRST_BLOOD",
  "achievementDescription": "Capture your opponent's first piece",
  "messageType": "ACHIEVEMENT_ACQUIRED",
  "timestamp": "2023-..."
}
```

## TRANSLATED MESSAGES

#### GameRegisteredMessage
```json
{
  "registrationId": "uuid",
  "name": "Chess", 
  "description": "The best chess game to exist",
  "rules": "If you play well - you get to survive, otherwise...",
  "version": "1.0",
  "tags": [
    "BRAIN_TEASER"
  ],
  "frontendUrl": "http://localhost:3333/game/abc123",
  "thumbnailUrl": "https://images.pexels.com/photos/163427/chess-figure-game-play-163427.jpeg", 
  "coverImageUrl": "https://images.pexels.com/photos/163427/chess-figure-game-play-163427.jpeg",
  "availableAchievements": [
    {
      "code": "FIRST_BLOOD",
      "description": "Capture your opponent's first piece"
    },
    {
      "code": "PAWN_POWER",
      "description": "Promoted a pawn"
    },
    {
      "code": "SPEEDY_VICTORY",
      "description": "Win in under 20 moves"
    },
    {
      "code": "SPEED_DEMON",
      "description": "Make a move in under 5 second"
    },
    {
      "code": "WINNER_WINNER_CHICKEN_DINNER",
      "description": "Winner winner chicken dinner"
    },
    {
      "code": "CASTLE_TIME",
      "description": "Castle kingside or queenside"
    },
    {
      "code": "ROOKIE_MOVE",
      "description": "Move your rook for the first time"
    },
    {
      "code": "PAWN_STORM",
      "description": "Make 3 pawn moves in a row"
    }
  ],
  "eventPit": "2023-10-01T12:34:56"
}
```
##### FIELD MAPPING SUMMARY
1. Fields copied directly from the incoming message
   These come untouched from the “dirty” GameRegisteredMessage:
   registrationId → registrationId
   frontendUrl → frontendUrl
   pictureUrl → thumbnailUrl
   pictureUrl → coverImageUrl
   availableAchievements[].code → availableAchievements[].code
   availableAchievements[].description → availableAchievements[].description
2. Fields derived from the incoming message
   timestamp → eventPit
   (Converted to a LocalDateTime using
   LocalDateTime.ofInstant(message.occurredAt(), ZoneOffset.UTC))
3. Fields hardcoded inside the ACL translation (GameRegisteredPolicy)
   These values do not arrive from chess.
   They are inserted to normalize the external data into our internal event schema:
   name = "Chess"
   description = "The best chess game to exist"
   rules = "If you play well - you get to survive, otherwise..."
   version = "1.0"
   tags = ["BRAIN_TEASER"]
   Also, the same pictureUrl is used for both thumbnailUrl and coverImageUrl

# Sources
A kotlin project with the hexagonal architecture and acl
https://github.com/dustinsand/hex-arch-kotlin-spring-boot/blob/master/adapter-output/rpc/eligibility/src/main/java/com/hexarchbootdemo/adapter/output/rpc/eligibility/internal/VoterEligibilityRepository.kt

