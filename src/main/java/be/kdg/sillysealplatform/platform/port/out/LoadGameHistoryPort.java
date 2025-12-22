package be.kdg.sillysealplatform.platform.port.out;

import be.kdg.sillysealplatform.platform.domain.GameHistory;
import be.kdg.sillysealplatform.platform.domain.value.GameHistoryId;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.domain.value.GameSessionId;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;

public interface LoadGameHistoryPort {
    GameHistory loadByGameSessionId(GameSessionId gameSessionId);
    GameHistory loadByGameId(GameId gameId, PlayerId playerId);
    GameHistory loadById(GameHistoryId gameHistoryId);
}
