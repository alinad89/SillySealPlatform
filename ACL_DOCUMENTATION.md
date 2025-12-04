

# Message content 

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

