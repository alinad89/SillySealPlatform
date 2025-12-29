package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.GameSession;
import be.kdg.sillysealplatform.platform.port.in.query.FetchGameSessionsForSpecificGamePort;
import be.kdg.sillysealplatform.platform.port.in.dto.querydto.FetchGameSessionsQuery;
import be.kdg.sillysealplatform.platform.port.out.LoadGameHistoryPort;
import be.kdg.sillysealplatform.platform.port.out.LoadGameLibraryPort;
import be.kdg.sillysealplatform.platform.port.out.LoadPlayerPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FetchGameSessionsForSpecificGamePortImpl implements FetchGameSessionsForSpecificGamePort {

    private final LoadGameHistoryPort loadGameHistoryPort;
    private final LoadPlayerPort loadPlayerPort;
    private final LoadGameLibraryPort loadGameLibraryPort;

    @Override
    public List<GameSession> handle(FetchGameSessionsQuery query) {
        var loadedPlayer = loadPlayerPort.loadPlayerBySub(query.externalReference());
        var loadedGameLibrary = loadGameLibraryPort.loadByOwner(loadedPlayer.getId());
        var ownedGame = loadedGameLibrary.findOwnedGameByGameId(query.gameId());
        return loadGameHistoryPort.loadById(ownedGame.gameHistoryId()).getSessions();
    }
}
