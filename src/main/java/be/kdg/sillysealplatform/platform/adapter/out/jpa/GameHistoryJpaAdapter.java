package be.kdg.sillysealplatform.platform.adapter.out.jpa;

import be.kdg.sillysealplatform.platform.adapter.out.entity.mappers.GameHistoryJpaMapper;
import be.kdg.sillysealplatform.platform.adapter.out.repository.GameHistoryJpaRepository;
import be.kdg.sillysealplatform.platform.domain.GameHistory;
import be.kdg.sillysealplatform.platform.domain.value.GameHistoryId;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.domain.value.GameSessionId;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;
import be.kdg.sillysealplatform.platform.port.out.LoadGameHistoryPort;
import be.kdg.sillysealplatform.platform.port.out.SaveGameHistoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(1)
@Component
@RequiredArgsConstructor
public class GameHistoryJpaAdapter implements SaveGameHistoryPort, LoadGameHistoryPort {

    private final GameHistoryJpaRepository gameHistoryJpaRepository;
    private final GameLibraryJpaAdapter gameLibraryJpaAdapter;

    @Override
    public GameHistory save(GameHistory gameHistory) {
        var saved = gameHistoryJpaRepository.save(GameHistoryJpaMapper.toJpa(gameHistory));
        return GameHistoryJpaMapper.fromJpa(saved);
    }

    @Override
    public GameHistory loadById(GameHistoryId gameHistoryId) {
        return gameHistoryJpaRepository.findWithSessionsById(gameHistoryId.id())
                .map(GameHistoryJpaMapper::fromJpa)
                .orElseThrow();
    }

    @Override
    public GameHistory loadByGameId(GameId gameId, PlayerId playerId) {
        var loadedGameLibrary = gameLibraryJpaAdapter.loadByOwner(playerId);
        var loadedOwnedGame = loadedGameLibrary.findOwnedGameByGameId(gameId);
        return gameHistoryJpaRepository.findWithSessionsById(loadedOwnedGame.gameHistoryId().id())
                .map(GameHistoryJpaMapper::fromJpa)
                .orElseThrow();
    }

    @Override
    public GameHistory loadByGameSessionId(GameSessionId gameSessionId) {
        return gameHistoryJpaRepository.findBySessionId(gameSessionId.id())
                .map(GameHistoryJpaMapper::fromJpa)
                .orElseThrow();
    }
}
