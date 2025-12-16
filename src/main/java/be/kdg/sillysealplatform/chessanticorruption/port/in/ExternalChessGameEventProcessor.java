package be.kdg.sillysealplatform.chessanticorruption.port.in;

import be.kdg.sillysealplatform.chessanticorruption.domain.messages.GameCreatedMessage;
import be.kdg.sillysealplatform.chessanticorruption.domain.messages.GameUpdatedMessage;

public interface ExternalChessGameEventProcessor {

    void processGameCreated(GameCreatedMessage message);
    void processGameUpdated(GameUpdatedMessage message);
    void processGameEnded(String sessionId, String winner, String blackId, String whiteId);
}
