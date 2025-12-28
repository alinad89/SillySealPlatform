package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.GameSession;
import be.kdg.sillysealplatform.platform.port.in.query.FetchGameSessionForSpecificGamePort;
import be.kdg.sillysealplatform.platform.port.in.dto.querydto.FetchGameSessionQuery;
import be.kdg.sillysealplatform.platform.port.out.LoadGameHistoryPort;
import be.kdg.sillysealplatform.platform.port.out.LoadGameLibraryPort;
import be.kdg.sillysealplatform.platform.port.out.LoadPlayerPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FetchGameSessionForSpecificGamePortImpl implements FetchGameSessionForSpecificGamePort {

    private final LoadGameHistoryPort loadGameHistoryPort;
    private final LoadPlayerPort loadPlayerPort;
    private final LoadGameLibraryPort loadGameLibraryPort;

    @Override
    public GameSession handle(FetchGameSessionQuery query) {
        var loadedPlayer = loadPlayerPort.loadPlayerBySub(query.externalReference());
        var loadedGameLibrary = loadGameLibraryPort.loadByOwner(loadedPlayer.getId());
        var ownedGame = loadedGameLibrary.findOwnedGameByGameId(query.gameId());
        var foundGameSession = loadGameHistoryPort.loadById(ownedGame.gameHistoryId())
                .getGameSessionById(query.gameSessionId());
        return foundGameSession;
    }
}
